package week_04;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public final class socket_Client {
    public static void main(String[] args) throws Exception {
        String host = args.length == 0 ? "127.0.0.1" : args[0];
        int port = args.length < 2 ? SocketProtocol.DEFAULT_PORT : SocketProtocol.parsePort(args[1]);
        PrintStream output = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        try (SocketProtocol.Channel channel = SocketProtocol.connect(host, port);
                Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            output.println("Client đã kết nối " + host + ":" + port + " | Vân tay AES " + channel.fingerprint());
            while (true) {
                output.print("Nhập thông điệp (exit để thoát) > ");
                if (!input.hasNextLine()) {
                    break;
                }
                String text = input.nextLine();
                if (text.equalsIgnoreCase("exit")) {
                    break;
                }
                try {
                    output.println("Đã gửi ciphertext  " + channel.send(text));
                } catch (IllegalArgumentException ex) {
                    output.println(ex.getMessage());
                }
            }
        }
        output.println("Client đã ngắt kết nối.");
    }
}
