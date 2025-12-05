package clientserver.chatenligne;

import java.util.ArrayList;

class ClientRoom {

    private ArrayList<Connection> connections = new ArrayList<>();

    public void register(Connection c) {
        connections.add(c);
    }

    public void unregister(Connection c) { 
        connections.remove(c);
    }

    public void broadcast_msg(String msg) {
        for (Connection c : connections) {
            c.send(msg);
        }
    }
}
