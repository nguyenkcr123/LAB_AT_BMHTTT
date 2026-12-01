package week_04;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.KeyPair;
import java.security.PublicKey;
import java.util.Arrays;

final class LocalExchange {
    private static final Path DIR = Path.of("data_lab4");

    private final String own;
    private final String other;
    private KeyPair pair;
    private PublicKey peer;
    private byte[] secret;

    LocalExchange(boolean alice) {
        own = alice ? "A" : "B";
        other = alice ? "B" : "A";
    }

    String generate() throws Exception {
        if ("B".equals(own)) {
            CryptoUtil.importPublicKey(read("A.pub"));
        }
        KeyPair next = CryptoUtil.generateDhKeyPair();
        String encoded = CryptoUtil.exportPublicKey(next.getPublic());
        Files.deleteIfExists(DIR.resolve("A.txt"));
        Files.deleteIfExists(DIR.resolve("B.txt"));
        write(own + ".pub", encoded);
        clearSecret();
        pair = next;
        peer = null;
        return encoded;
    }

    String displayPeer() throws Exception {
        clearSecret();
        peer = null;
        String encoded = read(other + ".pub");
        peer = CryptoUtil.importPublicKey(encoded);
        return encoded;
    }

    SecretResult makeSecret() throws Exception {
        clearSecret();
        if (pair == null || peer == null) {
            throw new IllegalStateException("Hãy Generate rồi Display khóa công khai bên kia.");
        }
        checkCurrentKeys();
        secret = CryptoUtil.sharedSecret(pair.getPrivate(), peer);
        return new SecretResult(CryptoUtil.toHex(secret), CryptoUtil.fingerprint(secret));
    }

    String saveDesKey() throws Exception {
        if (secret == null) {
            throw new IllegalStateException("Hãy bấm Make Secret Key trước.");
        }
        checkCurrentKeys();
        String hex = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
        write(own + ".txt", hex);
        return hex;
    }

    private void checkCurrentKeys() throws IOException {
        if (!read(own + ".pub").equals(CryptoUtil.exportPublicKey(pair.getPublic()))
                || !read(other + ".pub").equals(CryptoUtil.exportPublicKey(peer))) {
            clearSecret();
            throw new IllegalStateException("Khóa công khai đã thay đổi. Hãy làm lại Generate và Display.");
        }
    }

    void clearSecret() {
        if (secret != null) {
            Arrays.fill(secret, (byte) 0);
            secret = null;
        }
    }

    static String loadDesKey(boolean alice) throws IOException {
        return read(alice ? "A.txt" : "B.txt");
    }

    private static String read(String name) throws IOException {
        try {
            return Files.readString(DIR.resolve(name)).strip();
        } catch (NoSuchFileException ex) {
            throw new IOException("Chưa có data_lab4/" + name + ". Hãy thực hiện bước tạo khóa tương ứng.", ex);
        }
    }

    private static void write(String name, String content) throws IOException {
        Files.createDirectories(DIR);
        Path temporary = Files.createTempFile(DIR, ".lab4-", ".tmp");
        Path destination = DIR.resolve(name);
        try {
            Files.writeString(temporary, content);
            try {
                Files.move(temporary, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    record SecretResult(String hex, String fingerprint) {}
}
