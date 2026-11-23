package week_03;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.util.Arrays;
import javax.crypto.Cipher;

public final class RSA_AES_Cipher {
    public static String encrypt(KeyPair keys, String plaintext) throws GeneralSecurityException {
        byte[] aes = CryptoSupport.randomBytes(CryptoSupport.AES_BYTES);
        byte[] nonce = CryptoSupport.randomBytes(CryptoSupport.NONCE_BYTES);
        try {
            byte[] wrapped = RSACipher.oaep(Cipher.ENCRYPT_MODE, keys.getPublic(), aes);
            byte[] header = CryptoSupport.join(wrapped, nonce);
            byte[] encrypted = CryptoSupport.gcm(Cipher.ENCRYPT_MODE, aes, nonce, CryptoSupport.utf8(plaintext), header);
            return CryptoSupport.b64(CryptoSupport.join(header, encrypted));
        } finally {
            Arrays.fill(aes, (byte) 0);
        }
    }

    public static String decrypt(KeyPair keys, String ciphertext) throws GeneralSecurityException {
        byte[] packet = CryptoSupport.unb64(ciphertext);
        int wrappedLength = RSACipher.modulusBytes(keys.getPrivate());
        int headerLength = wrappedLength + CryptoSupport.NONCE_BYTES;
        if (packet.length < headerLength + CryptoSupport.TAG_BYTES) {
            throw new IllegalArgumentException("Bản mã RSA + AES quá ngắn.");
        }
        byte[] aes = RSACipher.oaep(Cipher.DECRYPT_MODE, keys.getPrivate(), Arrays.copyOf(packet, wrappedLength));
        try {
            byte[] nonce = Arrays.copyOfRange(packet, wrappedLength, headerLength);
            byte[] encrypted = Arrays.copyOfRange(packet, headerLength, packet.length);
            return CryptoSupport.text(CryptoSupport.gcm(Cipher.DECRYPT_MODE, aes, nonce, encrypted,
                    Arrays.copyOf(packet, headerLength)));
        } finally {
            Arrays.fill(aes, (byte) 0);
        }
    }

    static String tamper(String ciphertext) {
        byte[] packet = CryptoSupport.unb64(ciphertext);
        if (packet.length == 0) {
            throw new IllegalArgumentException("Chưa có bản mã để sửa.");
        }
        // Change one binary bit in the GCM tag, keeping the Base64 well-formed.
        packet[packet.length - 1] ^= 1;
        return CryptoSupport.b64(packet);
    }
}
