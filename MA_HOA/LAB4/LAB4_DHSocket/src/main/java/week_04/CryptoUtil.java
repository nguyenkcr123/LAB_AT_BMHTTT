package week_04;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class CryptoUtil {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final HexFormat HEX = HexFormat.of().withUpperCase();
    private static final DHParameterSpec PARAMETERS = parameters();

    private CryptoUtil() {}

    private static DHParameterSpec parameters() {
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("DH");
            generator.initialize(2048);
            return ((DHPublicKey) generator.generateKeyPair().getPublic()).getParams();
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("Không thể khởi tạo Diffie–Hellman 2048 bit.", ex);
        }
    }

    public static KeyPair generateDhKeyPair() throws GeneralSecurityException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("DH");
        generator.initialize(PARAMETERS, RANDOM);
        return generator.generateKeyPair();
    }

    public static String exportPublicKey(PublicKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    public static PublicKey importPublicKey(String encoded) throws GeneralSecurityException {
        PublicKey publicKey = KeyFactory.getInstance("DH")
                .generatePublic(new X509EncodedKeySpec(decode(encoded)));
        DHPublicKey key = (DHPublicKey) publicKey;
        DHParameterSpec params = key.getParams();
        if (!PARAMETERS.getP().equals(params.getP()) || !PARAMETERS.getG().equals(params.getG())) {
            throw new GeneralSecurityException("Khóa công khai dùng bộ tham số DH khác.");
        }
        return key;
    }

    public static byte[] sharedSecret(PrivateKey mine, PublicKey peer) throws GeneralSecurityException {
        KeyAgreement agreement = KeyAgreement.getInstance("DH");
        agreement.init(mine);
        agreement.doPhase(peer, true);
        return agreement.generateSecret();
    }

    public static String toHex(byte[] value) {
        return HEX.formatHex(value);
    }

    public static String fingerprint(byte[] secret) throws GeneralSecurityException {
        return toHex(MessageDigest.getInstance("SHA-256").digest(secret)).substring(0, 16);
    }

    public static byte[] deriveDesKey(byte[] secret) throws GeneralSecurityException {
        return deriveKey("LAB4-DES", secret, 8);
    }

    public static byte[] deriveAesKey(byte[] secret) throws GeneralSecurityException {
        return deriveKey("LAB4-AES", secret, 16);
    }

    private static byte[] deriveKey(String label, byte[] secret, int length) throws GeneralSecurityException {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        sha.update(label.getBytes(StandardCharsets.US_ASCII));
        return Arrays.copyOf(sha.digest(secret), length);
    }

    public static String encryptDes(String text, String keyHex) throws GeneralSecurityException {
        byte[] iv = new byte[8];
        RANDOM.nextBytes(iv);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, desKey(keyHex), new IvParameterSpec(iv));
        return encode(iv, cipher.doFinal(text.getBytes(StandardCharsets.UTF_8)));
    }

    public static String decryptDes(String text, String keyHex) throws GeneralSecurityException {
        byte[] data = decode(text);
        if (data.length < 16 || data.length % 8 != 0) {
            throw new IllegalArgumentException("Độ dài bản mã DES không hợp lệ.");
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, desKey(keyHex), new IvParameterSpec(data, 0, 8));
        return new String(cipher.doFinal(data, 8, data.length - 8), StandardCharsets.UTF_8);
    }

    private static SecretKeySpec desKey(String keyHex) {
        String normalized = keyHex.strip();
        if (!normalized.matches("[0-9A-Fa-f]{16}")) {
            throw new IllegalArgumentException("Khóa DES phải có đúng 16 ký tự HEX.");
        }
        return new SecretKeySpec(HEX.parseHex(normalized), "DES");
    }

    public static String encryptAesGcm(String text, byte[] key) throws GeneralSecurityException {
        byte[] iv = new byte[12];
        RANDOM.nextBytes(iv);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
        return encode(iv, cipher.doFinal(text.getBytes(StandardCharsets.UTF_8)));
    }

    public static String decryptAesGcm(String text, byte[] key) throws GeneralSecurityException {
        byte[] data = decode(text);
        if (data.length < 28) {
            throw new IllegalArgumentException("Bản mã AES-GCM quá ngắn.");
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, data, 0, 12));
        return new String(cipher.doFinal(data, 12, data.length - 12), StandardCharsets.UTF_8);
    }

    private static byte[] decode(String text) {
        try {
            return Base64.getDecoder().decode(text.strip());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Dữ liệu Base64 không hợp lệ.", ex);
        }
    }

    private static String encode(byte[] iv, byte[] encrypted) {
        byte[] data = Arrays.copyOf(iv, iv.length + encrypted.length);
        System.arraycopy(encrypted, 0, data, iv.length, encrypted.length);
        return Base64.getEncoder().encodeToString(data);
    }
}
