package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WelcomeScreen {

    private final Stage stage;
    private final String username;

    public WelcomeScreen(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public void show() {
        stage.setTitle("Welcome");

        // Avatar circle (emoji placeholder)
        Label avatarLabel = new Label("👤");
        avatarLabel.setFont(Font.font("System", 52));

        // Welcome message
        Label welcomeLabel = new Label("Welcome, " + username + "!");
        welcomeLabel.setFont(Font.font("System", FontWeight.BOLD, 28));
        welcomeLabel.setTextFill(Color.web("#2c3e50"));

        Label subtitleLabel = new Label("You have successfully logged in.");
        subtitleLabel.setFont(Font.font("System", 15));
        subtitleLabel.setTextFill(Color.web("#7f8c8d"));

        // Log Out button
        Button logoutButton = new Button("Log Out");
        logoutButton.setPrefWidth(160);
        logoutButton.setPrefHeight(42);
        logoutButton.setFont(Font.font("System", FontWeight.BOLD, 14));
        String base = "-fx-background-color: #ff1d00; -fx-text-fill: rgb(255 255 255 / 0.92); "
                + "-fx-background-radius: 8; -fx-cursor: hand;";
        String hover = "-fx-background-color: #c0392b; -fx-text-fill: white; "
                + "-fx-background-radius: 8; -fx-cursor: hand;";
        logoutButton.setStyle(base);
        logoutButton.setOnMouseEntered(e -> logoutButton.setStyle(hover));
        logoutButton.setOnMouseExited(e -> logoutButton.setStyle(base));

        logoutButton.setOnAction(e -> {
            LoginWindow loginWindow = new LoginWindow(stage);
            loginWindow.show();
        });

        // Card
        VBox card = new VBox(14, avatarLabel, welcomeLabel, subtitleLabel, logoutButton);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(50, 40, 50, 40));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 14; "
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 24, 0, 0, 6);");
        card.setMaxWidth(400);

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(60));
        root.setStyle("-fx-background-color: #f0f4f8;");

        Scene scene = new Scene(root, 480, 380);
        stage.setScene(scene);
        stage.setResizable(false);
    }
}