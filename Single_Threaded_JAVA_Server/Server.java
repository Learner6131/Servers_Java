import java.net.ServerSocket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(20000); // 10 sec

        while(true){
            System.out.println("server is listening on port " + port);
            Socket acceptedConnection = socket.accept();
            System.out.println("client connected :" + acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            toClient.println("hello client form server");

            toClient.close();
            fromClient.close();
            acceptedConnection.close();

        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try { server.run(); } catch (Exception ex) { ex.printStackTrace(); }
    }

}