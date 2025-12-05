package clientserver.chatenligne;

import java.io.*;
import java.net.Socket;

public class ChatClient {
public static void main(String[] args) {
try {
Socket sock = new Socket("127.0.0.1", 1255);


        BufferedReader serverIn = new BufferedReader(new InputStreamReader(sock.getInputStream()));
        DataOutputStream serverOut = new DataOutputStream(sock.getOutputStream());
        BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));

        // Thread qui écoute les messages du serveur
        Thread listener = new Thread(() -> {
            try {
                String msg;
                while ((msg = serverIn.readLine()) != null) {
                    System.out.println("\n>> " + msg);
                    System.out.print("Message : ");
                }
            } catch (IOException e) {
                System.out.println("Déconnecté du serveur.");
            }
        });

        listener.start();

        // Thread principal → envoi des messages
        while (true) {
            System.out.print("Message : ");
            String message = clavier.readLine();
            if (message == null || message.equals("")) break;

            serverOut.writeBytes(message + "\n");
            serverOut.flush();
        }

        sock.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
}


}
