package multithreaded;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;


public class Server {

    public Consumer<Socket> getConsumer = (clientSocket) -> {
        try {
            PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
            toClient.println("hello from server");
            toClient.close();
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    };

   public void run(){
    try {
    int port = 8010;
    ServerSocket serversocket = new ServerSocket(port);
    serversocket.setSoTimeout(10000);
    System.out.println("Server is listening on port "+ port);
    while (true){
        Socket acceptedSocket = serversocket.accept();
        Thread thread = new Thread(()->getConsumer.accept(acceptedSocket));
        thread.start();
    }
    } catch (Exception e) {
        e.printStackTrace();
    }

   }

   public static void main(String[] args) {
    Server server = new Server();
    try {
        server.run();
    } catch (Exception e) {
        e.printStackTrace();
    }

   }
}
