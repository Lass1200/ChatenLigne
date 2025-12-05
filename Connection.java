package clientserver.chatenligne;

import java.io.*;
import java.net.Socket;

public class Connection extends Thread {


private Socket client;
private ClientRoom room;
private DataOutputStream outchan;

public Connection(Socket c, ClientRoom room) {
    this.client = c;
    this.room = room;
}

@Override
public void interrupt() {
    super.interrupt();
    try {
        client.close(); 
    } catch (IOException e) {}
}

public void send(String msg) {
    try {
        outchan.writeBytes(msg + "\n");
        outchan.flush();
    } catch (IOException e) {
        System.err.println("Impossible d'envoyer le message.");
    }
}

@Override
public void run() {
    try {
        outchan = new DataOutputStream(client.getOutputStream());
        BufferedReader inchan = new BufferedReader(new InputStreamReader(client.getInputStream()));

        room.register(this);

        String command;
        while ((command = inchan.readLine()) != null) {
            if (command.equals("")) break;

            System.out.println("Message reçu : " + command);

            room.broadcast_msg(command);
        }

    } catch (IOException e) {
        // socket fermé
    } finally {
        room.unregister(this);
        try { client.close(); } catch (IOException e) {}
        System.out.println("Client déconnecté.");
    }
}


}
