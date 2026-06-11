import java.io.*;
import java.net.*;

public class TCPChatDemo {

    public static void main(String[] args) {

        new Thread(() -> {
            try {
                ServerSocket server = new ServerSocket(5000);
                Socket socket = server.accept();

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                System.out.println("Server received: " + in.readLine());

                out.println("Hello Client");

                socket.close();
                server.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        try {
            Thread.sleep(1000);

            Socket client = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));

            PrintWriter out = new PrintWriter(
                    client.getOutputStream(), true);

            out.println("Hello Server");

            System.out.println("Client received: " + in.readLine());

            client.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}