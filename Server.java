import java.net.Socket;
import java.net.ServerSocket;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket server =  new ServerSocket(5000);
            System.out.println("Auction room opened at port 5000");

            while(true){
                Socket client = server.accept();
                System.out.println("New customer joined: " + client.getInetAddress());

                CilentHandle handle = new CilentHandle(client);
                Thread thread = new Thread(handle);

                thread.start();
            }

        }   
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
