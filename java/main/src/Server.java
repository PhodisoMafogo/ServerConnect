import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket; 
import java.net.Socket;
import java.sql.Date;

public class Server {
    private static final int Port = 9090;

    public static void main(String[] args) throws IOException{
        ServerSocket listener = new ServerSocket(Port);

        System.out.println(" [SERVER]  Waiting for client connection");

        Socket client = listener.accept();
        System.out.println("[SERVER] Conected to client");

        PrintWriter out = new PrintWriter(client.getOutputStream());
        out.println( (new Date()).toString() );

        System.out.println("[SERVER] Sent date. Closing");
        client.close();
        listener.close();
    }
    
}
