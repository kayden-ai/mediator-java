package chat;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChatRoom implements ChatMediator {
    private final Map<String, ClientController> clients = new LinkedHashMap<>();

    @Override
    public void registerClient(ClientController controller) {
        clients.put(controller.getUsername(), controller);
        broadcast("[" + controller.getUsername() + " joined the chat]", null);
        updateAllUserLists();
    }

    @Override
    public void sendMessage(String fromUsername, String toUsername, String message) {
        if (toUsername.equals("Everyone")) {
            broadcast(message, fromUsername);
        } else {
            ClientController recipient = clients.get(toUsername);
            ClientController sender = clients.get(fromUsername);
            if (recipient != null) {
                recipient.receiveMessage(fromUsername, message);
            }
            if (sender != null) {
                sender.receiveMessage("You → " + toUsername, message);
            }
        }
    }

    private void broadcast(String message, String fromUsername) {
        for (ClientController c : clients.values()) {
            if (fromUsername == null) {
                c.receiveSystemMessage(message);
            } else if (!c.getUsername().equals(fromUsername)) {
                c.receiveMessage(fromUsername + " → Everyone", message);
            } else {
                c.receiveMessage("You → Everyone", message);
            }
        }
    }

    private void updateAllUserLists() {
        String[] usernames = getOnlineUsers();
        for (ClientController c : clients.values()) {
            c.updateUserList(usernames);
        }
    }

    @Override
    public String[] getOnlineUsers() {
        List<String> names = new ArrayList<>();
        names.add("Everyone");
        names.addAll(clients.keySet());
        return names.toArray(new String[0]);
    }
}
