package com.example.demomvc;

import java.io.IOException;

import com.example.demomvc.view.sudokuWelcomeStage;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {launch(args); }

    @Override
    public void start(Stage primaryStage) throws IOException {
        sudokuWelcomeStage.getInstance();

    }
}
