package chat;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        ChatMediator mediator = new ChatRoom();

        String[] usernames = {"Alice", "Bob", "Charlie", "Diana"};
        double[][] positions = {{60, 80}, {600, 80}, {60, 560}, {600, 560}};

        for (int i = 0; i < usernames.length; i++) {
            ClientController controller = new ClientController(usernames[i], mediator);
            Stage stage = (i == 0) ? primaryStage : new Stage();
            ClientWindow window = new ClientWindow(controller, stage, positions[i][0], positions[i][1]);
            controller.setView(window);
            controller.connect();
            window.show();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
