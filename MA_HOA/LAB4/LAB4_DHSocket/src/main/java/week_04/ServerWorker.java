package week_04;

import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

final class ServerWorker implements AutoCloseable {
    private final ServerSocket server;
    private Socket current;

    ServerWorker(int port) throws IOException {
        server = new ServerSocket();
        try {
            server.setReuseAddress(true);
            server.bind(new InetSocketAddress(port));
        } catch (IOException ex) {
            server.close();
            throw ex;
        }
    }

    void serve(Consumer<String> log) {
        log.accept("Server đang nghe cổng TCP " + server.getLocalPort() + ".");
        while (!server.isClosed()) {
            Socket accepted;
            try {
                accepted = server.accept();
            } catch (IOException ex) {
                if (!server.isClosed()) {
                    log.accept("Lỗi chờ kết nối. " + ex.getMessage());
                }
                return;
            }
            try (Socket socket = accepted) {
                synchronized (this) {
                    if (server.isClosed()) {
                        return;
                    }
                    current = socket;
                }
                try (SocketProtocol.Channel channel = SocketProtocol.server(socket)) {
                    log.accept("Client " + socket.getRemoteSocketAddress()
                            + " | Vân tay AES " + channel.fingerprint()
                            + HistoryDao.record("Server", "ACCEPT", true));
                    while (!server.isClosed()) {
                        SocketProtocol.Message message = channel.receive();
                        log.accept("Ciphertext  " + message.ciphertext() + "\nPlaintext  "
                                + message.plaintext());
                        String warning = HistoryDao.record("Server", "RECEIVE", true);
                        if (!warning.isEmpty()) {
                            log.accept(warning.strip());
                        }
                    }
                }
            } catch (EOFException ex) {
                if (!server.isClosed()) {
                    log.accept("Client đã ngắt. Đang chờ client mới."
                            + HistoryDao.record("Server", "CLIENT_DISCONNECT", true));
                }
            } catch (Exception ex) {
                if (!server.isClosed()) {
                    log.accept("Lỗi phiên. " + LabUi.error(ex) + HistoryDao.record("Server", "SESSION", false));
                }
            } finally {
                synchronized (this) {
                    current = null;
                }
            }
        }
    }

    @Override
    public synchronized void close() throws IOException {
        try {
            server.close();
        } finally {
            if (current != null) {
                current.close();
            }
        }
    }
}
