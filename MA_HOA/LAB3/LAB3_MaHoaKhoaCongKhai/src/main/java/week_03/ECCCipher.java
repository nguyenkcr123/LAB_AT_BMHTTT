package week_03;

import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

public final class ECCCipher {
    private static final ECGenParameterSpec CURVE = new ECGenParameterSpec("secp256r1");
    private static final byte[] INFO = CryptoSupport.utf8("LAB3 ECIES P-256 HKDF-SHA256 AES-256-GCM v1");
    private static final int SALT_BYTES = 16;

    public static KeyPair generateKeys() throws GeneralSecurityException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(CURVE);
        return generator.generateKeyPair();
    }

    static void requireP256(ECKey key) throws GeneralSecurityException {
        AlgorithmParameters parameters = AlgorithmParameters.getInstance("EC");
        parameters.init(CURVE);
        ECParameterSpec expected = parameters.getParameterSpec(ECParameterSpec.class);
        ECParameterSpec actual = key.getParams();
        if (actual == null || !expected.getCurve().equals(actual.getCurve())
                || !expected.getGenerator().equals(actual.getGenerator())
                || !expected.getOrder().equals(actual.getOrder())
                || expected.getCofactor() != actual.getCofactor()) {
            throw new GeneralSecurityException("Chỉ hỗ trợ khóa EC trên đường cong secp256r1.");
        }
    }

    // Format: two-byte SPKI length, ephemeral SPKI, salt, nonce, ciphertext and GCM tag.
    public static String encrypt(KeyPair recipient, String plaintext) throws GeneralSecurityException {
        KeyPair ephemeral = generateKeys();
        byte[] publicBytes = ephemeral.getPublic().getEncoded();
        byte[] salt = CryptoSupport.randomBytes(SALT_BYTES);
        byte[] nonce = CryptoSupport.randomBytes(CryptoSupport.NONCE_BYTES);
        byte[] header = CryptoSupport.join(ByteBuffer.allocate(2).putShort((short) publicBytes.length).array(),
                publicBytes, salt, nonce);
        byte[] aes = derive(ephemeral.getPrivate(), recipient.getPublic(), salt);
        try {
            return CryptoSupport.b64(CryptoSupport.join(header,
                    CryptoSupport.gcm(Cipher.ENCRYPT_MODE, aes, nonce, CryptoSupport.utf8(plaintext), header)));
        } finally {
            Arrays.fill(aes, (byte) 0);
        }
    }

    public static String decrypt(KeyPair recipient, String ciphertext) throws GeneralSecurityException {
        byte[] packet = CryptoSupport.unb64(ciphertext);
        if (packet.length < 2 + SALT_BYTES + CryptoSupport.NONCE_BYTES + CryptoSupport.TAG_BYTES) {
            throw new IllegalArgumentException("Bản mã ECC quá ngắn.");
        }
        ByteBuffer input = ByteBuffer.wrap(packet);
        int publicLength = Short.toUnsignedInt(input.getShort());
        if (publicLength == 0 || publicLength > input.remaining() - SALT_BYTES
                - CryptoSupport.NONCE_BYTES - CryptoSupport.TAG_BYTES) {
            throw new IllegalArgumentException("Độ dài khóa tạm trong bản mã ECC không hợp lệ.");
        }
        byte[] publicBytes = new byte[publicLength];
        byte[] salt = new byte[SALT_BYTES];
        byte[] nonce = new byte[CryptoSupport.NONCE_BYTES];
        input.get(publicBytes).get(salt).get(nonce);
        byte[] header = Arrays.copyOf(packet, input.position());
        byte[] encrypted = new byte[input.remaining()];
        input.get(encrypted);
        PublicKey ephemeral = KeyFiles.readPublic("EC", publicBytes);
        byte[] aes = derive(recipient.getPrivate(), ephemeral, salt);
        try {
            return CryptoSupport.text(CryptoSupport.gcm(Cipher.DECRYPT_MODE, aes, nonce, encrypted, header));
        } finally {
            Arrays.fill(aes, (byte) 0);
        }
    }

    private static byte[] derive(PrivateKey privateKey, PublicKey publicKey, byte[] salt)
            throws GeneralSecurityException {
        requireP256((ECKey) publicKey);
        KeyAgreement agreement = KeyAgreement.getInstance("ECDH");
        agreement.init(privateKey);
        agreement.doPhase(publicKey, true);
        byte[] secret = agreement.generateSecret();
        try {
            return CryptoSupport.hkdf(secret, salt, INFO);
        } finally {
            Arrays.fill(secret, (byte) 0);
        }
    }
}
