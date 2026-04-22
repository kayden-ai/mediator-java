package chat;

public interface ChatMediator {
    void registerClient(ClientController controller);
    void sendMessage(String fromUsername, String toUsername, String message);
    String[] getOnlineUsers();
}
