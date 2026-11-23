package week_03;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAKey;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

public final class RSACipher {
    private static final OAEPParameterSpec OAEP =
            new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

    public static KeyPair generateKeys(int bits) throws GeneralSecurityException {
        if (bits != 2048 && bits != 3072) {
            throw new IllegalArgumentException("Chọn RSA 2048 hoặc 3072 bit.");
        }
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(bits);
        return generator.generateKeyPair();
    }

    static int modulusBytes(Key key) {
        return (((RSAKey) key).getModulus().bitLength() + 7) / 8;
    }

    public static int maxPlaintextBytes(Key key) {
        return modulusBytes(key) - 2 * 32 - 2;
    }

    public static String encrypt(KeyPair keys, String plaintext) throws GeneralSecurityException {
        return CryptoSupport.b64(oaep(Cipher.ENCRYPT_MODE, keys.getPublic(), CryptoSupport.utf8(plaintext)));
    }

    public static String decrypt(KeyPair keys, String ciphertext) throws GeneralSecurityException {
        return CryptoSupport.text(oaep(Cipher.DECRYPT_MODE, keys.getPrivate(), CryptoSupport.unb64(ciphertext)));
    }

    static byte[] oaep(int mode, Key key, byte[] input) throws GeneralSecurityException {
        if (mode == Cipher.ENCRYPT_MODE && input.length > maxPlaintextBytes(key)) {
            throw new IllegalArgumentException("Bản rõ " + input.length + " byte vượt giới hạn "
                    + maxPlaintextBytes(key) + " byte của RSA-OAEP.");
        }
        if (mode == Cipher.DECRYPT_MODE && input.length != modulusBytes(key)) {
            throw new IllegalArgumentException("Độ dài bản mã RSA không khớp kích thước khóa.");
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(mode, key, OAEP);
        return cipher.doFinal(input);
    }
}
