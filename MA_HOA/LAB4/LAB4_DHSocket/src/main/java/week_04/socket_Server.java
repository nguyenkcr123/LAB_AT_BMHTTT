package week_04;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class socket_Server {
    public static void main(String[] args) throws Exception {
        int port = args.length == 0 ? SocketProtocol.DEFAULT_PORT : SocketProtocol.parsePort(args[0]);
        PrintStream output = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        try (ServerWorker server = new ServerWorker(port)) {
            server.serve(output::println);
        }
    }
}
