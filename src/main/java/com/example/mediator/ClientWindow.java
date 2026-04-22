package chat;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClientWindow implements ChatView {
    private final ClientController controller;
    private final TextArea messageArea;
    private final TextField inputField;
    private final ComboBox<String> recipientBox;
    private final Stage stage;

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    private static final String[] USER_COLORS = {
        "#e74c3c", "#3498db", "#2ecc71", "#9b59b6", "#f39c12", "#1abc9c"
    };
    private static int colorIndex = 0;
    private final String accentColor;

    public ClientWindow(ClientController controller, Stage stage, double x, double y) {
        this.controller = controller;
        this.stage = stage;
        this.accentColor = USER_COLORS[colorIndex % USER_COLORS.length];
        colorIndex++;

        stage.setTitle("💬 " + controller.getUsername());
        stage.setX(x);
        stage.setY(y);

        messageArea = new TextArea();
        messageArea.setEditable(false);
        messageArea.setWrapText(true);
        messageArea.setPrefHeight(380);
        messageArea.setStyle(
            "-fx-control-inner-background: #1a1a2e;" +
            "-fx-text-fill: #e0e0e0;" +
            "-fx-font-family: 'Consolas', 'Courier New', monospace;" +
            "-fx-font-size: 13;" +
            "-fx-border-color: transparent;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;"
        );

        recipientBox = new ComboBox<>();
        recipientBox.setPrefWidth(140);
        recipientBox.setStyle(
            "-fx-background-color: #16213e;" +
            "-fx-text-fill: #e0e0e0;" +
            "-fx-border-color: " + accentColor + ";" +
            "-fx-border-radius: 4;" +
            "-fx-background-radius: 4;" +
            "-fx-font-size: 13;"
        );

        inputField = new TextField();
        inputField.setPromptText("Type a message...");
        inputField.setStyle(
            "-fx-background-color: #16213e;" +
            "-fx-text-fill: #e0e0e0;" +
            "-fx-prompt-text-fill: #555577;" +
            "-fx-border-color: #333355;" +
            "-fx-border-radius: 4;" +
            "-fx-background-radius: 4;" +
            "-fx-font-size: 13;" +
            "-fx-padding: 8 12;"
        );
        inputField.setOnAction(e -> handleSend());

        Button sendBtn = new Button("Send");
        sendBtn.setStyle(
            "-fx-background-color: " + accentColor + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13;" +
            "-fx-border-radius: 4;" +
            "-fx-background-radius: 4;" +
            "-fx-padding: 8 18;" +
            "-fx-cursor: hand;"
        );
        sendBtn.setOnAction(e -> handleSend());
        sendBtn.setOnMouseEntered(e -> sendBtn.setStyle(sendBtn.getStyle() + "-fx-opacity: 0.85;"));
        sendBtn.setOnMouseExited(e -> sendBtn.setStyle(sendBtn.getStyle().replace("-fx-opacity: 0.85;", "")));

        Label toLabel = new Label("To:");
        toLabel.setStyle("-fx-text-fill: #888899; -fx-font-size: 13;");

        HBox inputRow = new HBox(8, toLabel, recipientBox, inputField, sendBtn);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(inputField, Priority.ALWAYS);
        inputRow.setPadding(new Insets(10, 12, 10, 12));
        inputRow.setStyle("-fx-background-color: #0f0f23; -fx-border-color: #222244; -fx-border-width: 1 0 0 0;");

        Label header = new Label("  " + controller.getUsername());
        header.setStyle(
            "-fx-text-fill: " + accentColor + ";" +
            "-fx-font-size: 15;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 12;"
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label statusDot = new Label("● ONLINE");
        statusDot.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 11; -fx-padding: 10 12;");
        HBox headerBar = new HBox(header, spacer, statusDot);
        headerBar.setAlignment(Pos.CENTER_LEFT);
        headerBar.setStyle("-fx-background-color: #0a0a1a; -fx-border-color: " + accentColor + "; -fx-border-width: 0 0 2 0;");

        StackPane msgPane = new StackPane(messageArea);
        msgPane.setStyle("-fx-background-color: #1a1a2e;");
        VBox.setVgrow(msgPane, Priority.ALWAYS);

        VBox root = new VBox(headerBar, msgPane, inputRow);
        root.setStyle("-fx-background-color: #1a1a2e;");

        Scene scene = new Scene(root, 500, 480);
        scene.setFill(Color.web("#1a1a2e"));
        stage.setScene(scene);
        stage.setMinWidth(420);
        stage.setMinHeight(380);
    }

    private void handleSend() {
        String text = inputField.getText().trim();
        String recipient = recipientBox.getValue();
        if (text.isEmpty() || recipient == null) return;
        controller.sendMessage(recipient, text);
        inputField.clear();
    }

    @Override
    public void appendMessage(String context, String text) {
        String time = LocalTime.now().format(TIME_FMT);
        messageArea.appendText("[" + time + "] " + context + ": " + text + "\n");
    }

    @Override
    public void appendSystemMessage(String text) {
        String time = LocalTime.now().format(TIME_FMT);
        messageArea.appendText("[" + time + "] " + text + "\n");
    }

    @Override
    public void refreshUserList(String[] users, String selfUsername) {
        String current = recipientBox.getValue();
        recipientBox.getItems().clear();
        for (String u : users) {
            if (!u.equals(selfUsername)) {
                recipientBox.getItems().add(u);
            }
        }
        if (current != null && recipientBox.getItems().contains(current)) {
            recipientBox.setValue(current);
        } else if (!recipientBox.getItems().isEmpty()) {
            recipientBox.setValue(recipientBox.getItems().get(0));
        }
    }

    public void show() {
        stage.show();
    }
}
