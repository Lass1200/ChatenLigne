package clientserver.chatenligne;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {


public static void main(String[] args) {
    int port = 1255;

    ClientRoom room = new ClientRoom();

    try (ServerSocket serv = new ServerSocket(port)) {
        System.out.println("Serveur de chat démarré sur le port " + port);

        while (true) {
            Socket socket = serv.accept();
            System.out.println("Nouveau client connecté.");

            Connection c = new Connection(socket, room);
            c.start();
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


}
