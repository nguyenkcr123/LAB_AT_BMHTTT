package week_03;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.util.Scanner;

public final class RSADemo {
    public static void main(String[] args) throws Exception {
        System.out.println("===== BAI 3.1 - RSA (OAEP, SHA-256) =====");
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            if (args.length > 2) {
                throw new IllegalArgumentException("Cach dung: RSADemo [2048|3072] [ban ro]");
            }
            String size = args.length > 0 ? args[0] : read(input, "Nhap kich thuoc khoa (2048 hoac 3072): ");
            String plaintext = args.length > 1 ? args[1] : read(input, "Nhap ban ro: ");
            int bits = Integer.parseInt(size.trim());
            long start = System.nanoTime();
            KeyPair keys = RSACipher.generateKeys(bits);
            double millis = (System.nanoTime() - start) / 1_000_000.0;
            String publicKey = CryptoSupport.b64(keys.getPublic().getEncoded());
            System.out.printf(java.util.Locale.ROOT, "Da tao cap khoa RSA-%d trong %.2f ms%n", bits, millis);
            System.out.printf("Khoa cong khai (Base64, %d ky tu): %s...%n", publicKey.length(), publicKey.substring(0, 36));
            System.out.println("Gioi han ban ro: " + RSACipher.maxPlaintextBytes(keys.getPublic()) + " byte");
            System.out.println("Ban ro: " + plaintext + " (" + CryptoSupport.utf8(plaintext).length + " byte)");
            String ciphertext = RSACipher.encrypt(keys, plaintext);
            System.out.printf("Ban ma: %d byte, %d ky tu Base64%n",
                    CryptoSupport.unb64(ciphertext).length, ciphertext.length());
            System.out.println(ciphertext);
            String restored = RSACipher.decrypt(keys, ciphertext);
            System.out.println("Giai ma: " + restored);
            System.out.println("Khoi phuc dung: " + plaintext.equals(restored));
        } catch (IllegalArgumentException ex) {
            System.err.println("Loi: " + ex.getMessage());
            System.exit(1);
        }
    }

    private static String read(Scanner input, String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {
            throw new IllegalArgumentException("Thieu du lieu dau vao.");
        }
        return input.nextLine();
    }
}
