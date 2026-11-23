package week_03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.ECKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class KeyFiles {
    enum Purpose {
        ECC("EC"), RSA_AES("RSA"), ECDSA("EC");

        final String algorithm;

        Purpose(String algorithm) {
            this.algorithm = algorithm;
        }
    }

    private static final int ITERATIONS = 600_000;
    private static final int SALT_BYTES = 16;
    private static final int MAX_FILE_BYTES = 24_576;

    private KeyFiles() {
    }

    static void save(Path path, Purpose purpose, KeyPair keys, boolean includePrivate, char[] password)
            throws IOException, GeneralSecurityException {
        String header = "LAB3-KEY-V1 " + purpose.name() + "\nPUBLIC="
                + CryptoSupport.b64(keys.getPublic().getEncoded()) + "\n";
        if (!includePrivate) {
            Files.writeString(path, header, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            return;
        }
        if (keys.getPrivate() == null || password == null || password.length < 12) {
            throw new IllegalArgumentException("Cần khóa riêng và mật khẩu có ít nhất 12 ký tự.");
        }
        byte[] salt = CryptoSupport.randomBytes(SALT_BYTES);
        byte[] nonce = CryptoSupport.randomBytes(CryptoSupport.NONCE_BYTES);
        byte[] encodedPrivateKey = keys.getPrivate().getEncoded();
        byte[] key = null;
        try {
            key = derivePasswordKey(password, salt);
            String metadata = header + "SALT=" + CryptoSupport.b64(salt)
                    + "\nNONCE=" + CryptoSupport.b64(nonce) + "\n";
            byte[] encrypted = CryptoSupport.gcm(Cipher.ENCRYPT_MODE, key, nonce,
                    encodedPrivateKey, CryptoSupport.utf8(metadata));
            Files.writeString(path, metadata + "PRIVATE_ENCRYPTED=" + CryptoSupport.b64(encrypted) + "\n",
                    StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        } finally {
            Arrays.fill(encodedPrivateKey, (byte) 0);
            if (key != null) {
                Arrays.fill(key, (byte) 0);
            }
        }
    }

    static String[] inspect(Path path, Purpose purpose) throws IOException {
        if (Files.size(path) > MAX_FILE_BYTES) {
            throw new IllegalArgumentException("Tệp khóa vượt giới hạn kích thước.");
        }
        String[] lines = Files.readString(path).lines().toArray(String[]::new);
        if ((lines.length != 2 && lines.length != 5) || !lines[0].equals("LAB3-KEY-V1 " + purpose.name())
                || !lines[1].startsWith("PUBLIC=")
                || (lines.length == 5 && (!lines[2].startsWith("SALT=") || !lines[3].startsWith("NONCE=")
                || !lines[4].startsWith("PRIVATE_ENCRYPTED=")))) {
            throw new IllegalArgumentException("Tệp khóa không đúng định dạng hoặc mục đích sử dụng.");
        }
        return lines;
    }

    static KeyPair load(String[] lines, Purpose purpose, char[] password) throws GeneralSecurityException {
        PublicKey publicKey = readPublic(purpose.algorithm, CryptoSupport.unb64(lines[1].substring(7)));
        if (lines.length == 2) {
            return new KeyPair(publicKey, null);
        }
        byte[] salt = CryptoSupport.unb64(lines[2].substring(5));
        byte[] nonce = CryptoSupport.unb64(lines[3].substring(6));
        byte[] encrypted = CryptoSupport.unb64(lines[4].substring("PRIVATE_ENCRYPTED=".length()));
        if (password == null || salt.length != SALT_BYTES || nonce.length != CryptoSupport.NONCE_BYTES
                || encrypted.length < CryptoSupport.TAG_BYTES) {
            throw new IllegalArgumentException("Tệp khóa riêng thiếu tham số hợp lệ.");
        }
        String metadata = String.join("\n", Arrays.copyOf(lines, 4)) + "\n";
        byte[] key = derivePasswordKey(password, salt);
        byte[] decoded = null;
        try {
            decoded = CryptoSupport.gcm(Cipher.DECRYPT_MODE, key, nonce, encrypted, CryptoSupport.utf8(metadata));
            PrivateKey privateKey = KeyFactory.getInstance(purpose.algorithm).generatePrivate(new PKCS8EncodedKeySpec(decoded));
            validatePair(publicKey, privateKey, purpose);
            return new KeyPair(publicKey, privateKey);
        } finally {
            Arrays.fill(key, (byte) 0);
            if (decoded != null) {
                Arrays.fill(decoded, (byte) 0);
            }
        }
    }

    static PublicKey readPublic(String algorithm, byte[] encoded) throws GeneralSecurityException {
        PublicKey key = KeyFactory.getInstance(algorithm).generatePublic(new X509EncodedKeySpec(encoded));
        if (key instanceof ECKey ecKey) {
            ECCCipher.requireP256(ecKey);
        } else {
            int bits = ((java.security.interfaces.RSAKey) key).getModulus().bitLength();
            if (bits != 2048 && bits != 3072) {
                throw new GeneralSecurityException("Tệp chỉ hỗ trợ khóa RSA 2048 hoặc 3072 bit.");
            }
        }
        return key;
    }

    private static void validatePair(PublicKey publicKey, PrivateKey privateKey, Purpose purpose)
            throws GeneralSecurityException {
        if (privateKey instanceof ECKey ecKey) {
            ECCCipher.requireP256(ecKey);
        }
        Signature signature = Signature.getInstance(purpose.algorithm.equals("EC") ? "SHA256withECDSA" : "SHA256withRSA");
        byte[] challenge = CryptoSupport.randomBytes(32);
        signature.initSign(privateKey);
        signature.update(challenge);
        byte[] signed = signature.sign();
        signature.initVerify(publicKey);
        signature.update(challenge);
        if (!signature.verify(signed)) {
            throw new GeneralSecurityException("Hai khóa trong tệp không thuộc cùng một cặp.");
        }
    }

    private static byte[] derivePasswordKey(char[] password, byte[] salt) throws GeneralSecurityException {
        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, CryptoSupport.AES_BYTES * 8);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword();
        }
    }
}
