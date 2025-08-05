package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new Label("Hello, JavaFX 21!"), 320, 200));
        stage.setTitle("Hello World");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}