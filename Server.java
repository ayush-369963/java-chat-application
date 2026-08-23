import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 5000;
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getLocalHost();
            System.out.println("Starting Server.........");
            System.out.println("CHAT SERVER ONLINE");
            System.out.println("---------------------------");
            System.out.println("IP Address: " + address.getHostAddress());
            System.out.println("Port: " + PORT);
            System.out.println("Waiting for 2 clients...");
            ServerSocket serverSocket = new ServerSocket(PORT);
            Socket client1 = serverSocket.accept();
            System.out.println("Client 1 connected: "+ client1.getInetAddress().getHostAddress());
            Socket client2 = serverSocket.accept();
            System.out.println("Client 2 connected: " + client2.getInetAddress().getHostAddress());
            System.out.println("Both clients connected.");
            System.out.println("Chat can begin!");
            ClientHandler handler1 =new ClientHandler(client1,client2,"Client 1");
            ClientHandler handler2 =new ClientHandler(client2,client1,"Client 2");
            Thread thread1 = new Thread(handler1);
            Thread thread2 = new Thread(handler2);
            thread1.start();
            thread2.start();
        } catch (IOException e) {
            System.out.println("Server Error: ");
            e.printStackTrace();
        }
    }
}