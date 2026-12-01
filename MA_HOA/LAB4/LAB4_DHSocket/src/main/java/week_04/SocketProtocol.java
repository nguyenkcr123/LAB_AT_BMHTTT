package week_04;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.PublicKey;
import java.util.Arrays;

public final class SocketProtocol {
    public static final int DEFAULT_PORT = 12345;
    private static final int MAX_MESSAGE_BYTES = 16_000;
    private static final int HANDSHAKE_TIMEOUT_MS = 15_000;

    private SocketProtocol() {}

    static int parsePort(String value) {
        try {
            int port = Integer.parseInt(value.strip());
            if (port >= 1 && port <= 65535) {
                return port;
            }
        } catch (NumberFormatException ex) {
            // Report the same validation error for all invalid ports.
        }
        throw new IllegalArgumentException("Cổng phải nằm trong khoảng 1–65535.");
    }

    public static Channel connect(String host, int port) throws Exception {
        if (host.isBlank()) {
            throw new IllegalArgumentException("Nhập địa chỉ máy chủ.");
        }
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(host, port), 5000);
            return handshake(socket, false);
        } catch (Exception ex) {
            try {
                socket.close();
            } catch (IOException closeError) {
                ex.addSuppressed(closeError);
            }
            throw ex;
        }
    }

    static Channel server(Socket socket) throws Exception {
        return handshake(socket, true);
    }

    private static Channel handshake(Socket socket, boolean server) throws Exception {
        socket.setSoTimeout(HANDSHAKE_TIMEOUT_MS);
        DataInputStream input = new DataInputStream(socket.getInputStream());
        DataOutputStream output = new DataOutputStream(socket.getOutputStream());
        PublicKey peer = server ? null : CryptoUtil.importPublicKey(input.readUTF());
        KeyPair pair = CryptoUtil.generateDhKeyPair();
        output.writeUTF(CryptoUtil.exportPublicKey(pair.getPublic()));
        output.flush();
        if (server) {
            peer = CryptoUtil.importPublicKey(input.readUTF());
        }
        byte[] secret = CryptoUtil.sharedSecret(pair.getPrivate(), peer);
        try {
            socket.setSoTimeout(0);
            return new Channel(socket, input, output, CryptoUtil.deriveAesKey(secret));
        } finally {
            Arrays.fill(secret, (byte) 0);
        }
    }

    public record Message(String ciphertext, String plaintext) {}

    public static final class Channel implements AutoCloseable {
        private final Socket socket;
        private final DataInputStream input;
        private final DataOutputStream output;
        private final byte[] key;

        private Channel(Socket socket, DataInputStream input, DataOutputStream output, byte[] key) {
            this.socket = socket;
            this.input = input;
            this.output = output;
            this.key = key;
        }

        public String fingerprint() throws Exception {
            return CryptoUtil.fingerprint(key);
        }

        public synchronized String send(String plaintext) throws Exception {
            if (plaintext.getBytes(StandardCharsets.UTF_8).length > MAX_MESSAGE_BYTES) {
                throw new IllegalArgumentException("Thông điệp dài tối đa 16.000 byte UTF-8.");
            }
            String ciphertext = CryptoUtil.encryptAesGcm(plaintext, key);
            output.writeUTF(ciphertext);
            output.flush();
            return ciphertext;
        }

        public Message receive() throws Exception {
            String ciphertext = input.readUTF();
            return new Message(ciphertext, CryptoUtil.decryptAesGcm(ciphertext, key));
        }

        @Override
        public void close() throws IOException {
            socket.close();
        }
    }
}
