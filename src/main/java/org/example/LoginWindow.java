package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginWindow {

    private final Stage stage;

    public LoginWindow(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Login");

        // Title
        Label titleLabel = new Label("Welcome Back");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.web("#2c3e50"));

        Label subtitleLabel = new Label("Sign in to your account");
        subtitleLabel.setFont(Font.font("System", 14));
        subtitleLabel.setTextFill(Color.web("#7f8c8d"));

        // Username field
        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");
        usernameField.setPrefHeight(38);
        usernameField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; "
                + "-fx-border-color: #799ccd; -fx-border-width: 1.5; -fx-padding: 0 10;");

        // Password field
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefHeight(38);
        passwordField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; "
                + "-fx-border-color: #799ccd; -fx-border-width: 1.5; -fx-padding: 0 10;");

        // Error message label
        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.web("#e74c3c"));
        errorLabel.setFont(Font.font("System", 12));
        errorLabel.setVisible(false);

        // Log In button
        Button loginButton = new Button("Log In");
        loginButton.setPrefWidth(Double.MAX_VALUE);
        loginButton.setPrefHeight(40);
        loginButton.setFont(Font.font("System", FontWeight.BOLD, 14));
        loginButton.setStyle("-fx-background-color: #337523; -fx-text-fill: #ffffff; "
                + "-fx-background-radius: 6; -fx-cursor: hand;");
        loginButton.setOnMouseEntered(e -> loginButton.setStyle(
                "-fx-background-color: #337523; -fx-text-fill: #ffffff; "
                        + "-fx-background-radius: 6; -fx-cursor: hand;"));
        loginButton.setOnMouseExited(e -> loginButton.setStyle(
                "-fx-background-color: #337523; -fx-text-fill: #ffffff; "
                        + "-fx-background-radius: 6; -fx-cursor: hand;"));

        // Register link
        Label noAccountLabel = new Label("Don't have an account?");
        noAccountLabel.setTextFill(Color.web("#7f8c8d"));
        Hyperlink registerLink = new Hyperlink("Register here");
        registerLink.setStyle("-fx-text-fill: #337523; -fx-border-color: transparent;");
        HBox registerBox = new HBox(4, noAccountLabel, registerLink);
        registerBox.setAlignment(Pos.CENTER);

        // Login action
        Runnable doLogin = () -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Please fill in all fields.");
                errorLabel.setVisible(true);
                return;
            }

            String loggedInUser = UserStorage.validateLogin(username, password);
            if (loggedInUser != null) {
                errorLabel.setVisible(false);
                WelcomeScreen welcome = new WelcomeScreen(stage, loggedInUser);
                welcome.show();
            } else {
                errorLabel.setText("Incorrect username or password.");
                errorLabel.setVisible(true);
                passwordField.clear();
            }
        };

        loginButton.setOnAction(e -> doLogin.run());
        passwordField.setOnAction(e -> doLogin.run());

        // Register action
        registerLink.setOnAction(e -> {
            errorLabel.setVisible(false);
            RegistrationWindow regWindow = new RegistrationWindow(stage);
            regWindow.show();
        });

        // Layout
        VBox form = new VBox(8,
                usernameLabel, usernameField,
                passwordLabel, passwordField,
                errorLabel,
                loginButton,
                registerBox
        );
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; "
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 20, 0, 0, 4);");
        form.setMaxWidth(360);

        VBox header = new VBox(4, titleLabel, subtitleLabel);
        header.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, header, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(root, 480, 480);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}