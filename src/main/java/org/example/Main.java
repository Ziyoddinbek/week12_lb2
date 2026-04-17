package org.example;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        LoginWindow loginWindow = new LoginWindow(primaryStage);
        loginWindow.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}