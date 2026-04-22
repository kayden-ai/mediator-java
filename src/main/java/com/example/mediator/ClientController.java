package chat;

public class ClientController {
    private final String username;
    private final ChatMediator mediator;
    private ChatView view;

    public ClientController(String username, ChatMediator mediator) {
        this.username = username;
        this.mediator = mediator;
    }

    public void setView(ChatView view) {
        this.view = view;
    }

    public void connect() {
        mediator.registerClient(this);
    }

    public void sendMessage(String toUsername, String text) {
        if (text == null || text.isBlank()) return;
        mediator.sendMessage(username, toUsername, text);
    }

    public void receiveMessage(String context, String text) {
        if (view != null) {
            view.appendMessage(context, text);
        }
    }

    public void receiveSystemMessage(String text) {
        if (view != null) {
            view.appendSystemMessage(text);
        }
    }

    public void updateUserList(String[] users) {
        if (view != null) {
            view.refreshUserList(users, username);
        }
    }

    public String getUsername() {
        return username;
    }
}
