import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class CilentHandle implements Runnable {
    private Socket socket;

    public CilentHandle(Socket socket){
        this.socket = socket;
    }

    public void run(){
        try {
            BufferedReader  reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            
            writer.println("Welcome to the auction system, please typing your price: ");

            String line;

            while((line = reader.readLine()) != null){
                System.out.println("Customer "  +  socket.getPort() + " biding: " + line);
                writer.println("System has record the aution price: " + line);
            }

            socket.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
