import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the server IP :");
        String serverIP = sc.next();
        System.out.println("Enter the port no. :");
        int port = sc.nextInt();
        try {
                Socket socket =new Socket(serverIP, port);
                System.out.println("Connected to chat server!");
                BufferedReader serverInput =new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter serverOutput = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader keyboardInput =new BufferedReader(new InputStreamReader(System.in));
                Thread receiveThread =new Thread(() -> {
                try{
                        String message;
                        while ((message =serverInput.readLine())!= null) {
                                System.out.println("\n" + message);
                        }
                } 
                catch(IOException e) {
                        System.out.println("Disconnected from server." );     
                }});
                Thread sendThread =new Thread(() -> {
                        try{
                                String message;
                                while ( (message =keyboardInput.readLine())!= null){
                                   serverOutput.println(message);
                                   if (message.equalsIgnoreCase("exit")){
                                    break;
                                }
                            }
                        } 
                        catch (IOException e) {

                            e.printStackTrace();
                        }

                });
            receiveThread.start();
            sendThread.start();
            sendThread.join();
            socket.close();
        } catch (Exception e) {
            System.out.println("Connection Error: "+ e.getMessage());
        }
    }
}