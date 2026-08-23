import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private Socket clientSocket;
    private Socket otherClientSocket;
    private String clientName;
    public ClientHandler(Socket clientSocket,Socket otherClientSocket,String clientName){
        this.clientSocket = clientSocket;
        this.otherClientSocket = otherClientSocket;
        this.clientName = clientName;
    }
    @Override
    public void run(){
        try{
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter output =new PrintWriter(otherClientSocket.getOutputStream(),true);
            String message;
            while ((message = input.readLine()) != null){
                System.out.println(clientName + ": " + message);
                output.println(clientName + ": " + message);
            }
        } 
        catch(IOException e){
            System.out.println(clientName + " disconnected.");
        } 
        finally{
            try{
                clientSocket.close();
            } 
            catch(IOException e){
                e.printStackTrace();
            }
        }
    }
}