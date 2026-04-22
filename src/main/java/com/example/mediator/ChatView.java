package chat;

public interface ChatView {
    void appendMessage(String context, String text);
    void appendSystemMessage(String text);
    void refreshUserList(String[] users, String selfUsername);
}
