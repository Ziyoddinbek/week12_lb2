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

public class RegistrationWindow {

    private final Stage stage;

    public RegistrationWindow(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Register");

        // Title
        Label titleLabel = new Label("Create Account");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.web("#2c3e50"));

        Label subtitleLabel = new Label("Fill in your details to get started");
        subtitleLabel.setFont(Font.font("System", 14));
        subtitleLabel.setTextFill(Color.web("#7f8c8d"));

        // Fields
        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        TextField usernameField = new TextField();
        usernameField.setPromptText("Choose a username");
        styleField(usernameField);

        Label emailLabel = new Label("Email");
        emailLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        styleField(emailField);

        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create a password");
        styleField(passwordField);

        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Repeat your password");
        styleField(confirmField);

        // Message label (errors + success)
        Label messageLabel = new Label();
        messageLabel.setFont(Font.font("System", 12));
        messageLabel.setWrapText(true);
        messageLabel.setVisible(false);

        // Register button
        Button registerButton = new Button("Create Account");
        registerButton.setPrefWidth(Double.MAX_VALUE);
        registerButton.setPrefHeight(40);
        registerButton.setFont(Font.font("System", FontWeight.BOLD, 14));
        styleButton(registerButton, "#2ecc71", "#27ae60");

        // Back to login link
        Hyperlink backLink = new Hyperlink("← Back to Login");
        backLink.setStyle("-fx-text-fill: #337523; -fx-border-color: transparent;");

        // Register action
        registerButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText();
            String confirm = confirmField.getText();

            // Validation
            if (username.isEmpty() || email.isEmpty()
                    || password.isEmpty() || confirm.isEmpty()) {
                showError(messageLabel, "All fields are required.");
                return;
            }
            if (!email.contains("@") || !email.contains(".")) {
                showError(messageLabel, "Please enter a valid email address.");
                return;
            }
            if (!password.equals(confirm)) {
                showError(messageLabel, "Passwords do not match.");
                confirmField.clear();
                return;
            }
            if (password.length() < 4) {
                showError(messageLabel, "Password must be at least 4 characters.");
                return;
            }

            String result = UserStorage.saveUser(username, password, email);
            if (result != null) {
                showError(messageLabel, result);
            } else {
                showSuccess(messageLabel, "Account created! Taking you to login...");
                registerButton.setDisable(true);

                // Return to login after a short delay
                new Thread(() -> {
                    try { Thread.sleep(1500); } catch (InterruptedException ex) { /* ignore */ }
                    javafx.application.Platform.runLater(() -> {
                        LoginWindow loginWindow = new LoginWindow(stage);
                        loginWindow.show();
                    });
                }).start();
            }
        });

        // Back link action
        backLink.setOnAction(e -> {
            LoginWindow loginWindow = new LoginWindow(stage);
            loginWindow.show();
        });

        // Layout
        VBox form = new VBox(8,
                usernameLabel, usernameField,
                emailLabel, emailField,
                passwordLabel, passwordField,
                confirmLabel, confirmField,
                messageLabel,
                registerButton,
                backLink
        );
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; "
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 20, 0, 0, 4);");
        form.setMaxWidth(360);

        VBox header = new VBox(4, titleLabel, subtitleLabel);
        header.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, header, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(root, 480, 580);
        stage.setScene(scene);
        stage.setResizable(false);
    }

    private void styleField(Control field) {
        field.setPrefHeight(38);
        field.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; "
                + "-fx-border-color: #ffffff; -fx-border-width: 1.5; -fx-padding: 0 10;");
    }

    private void styleButton(Button btn, String normal, String hover) {
        String base = "-fx-background-color: " + normal + "; -fx-text-fill: #ffffff; "
                + "-fx-background-radius: 6; -fx-cursor: hand;";
        String hoverStyle = "-fx-background-color: " + hover + "; -fx-text-fill: #ffffff; "
                + "-fx-background-radius: 6; -fx-cursor: hand;";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hoverStyle));
        btn.setOnMouseExited(e -> btn.setStyle(base));
    }

    private void showError(Label label, String message) {
        label.setText(message);
        label.setTextFill(Color.web("#e74c3c"));
        label.setVisible(true);
    }

    private void showSuccess(Label label, String message) {
        label.setText(message);
        label.setTextFill(Color.web("#27ae60"));
        label.setVisible(true);
    }
}