package com.example.demomvc.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.image.Image;


public class sudokuWelcomeStage extends Stage{

    private sudokuWelcomeStage() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/demomvc/sudoku_welcome_view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        setScene(scene);

        setTitle("Sudoku");
        setResizable(false);
        getIcons().add(
                new Image(String.valueOf(getClass().getResource("/com/example/demomvc/sudoku.png")))
        );
        show();
    }

    private static class Holder{
        private static sudokuWelcomeStage INSTANCE = null;
    }

    public static sudokuWelcomeStage getInstance() throws IOException {
        Holder.INSTANCE = Holder.INSTANCE != null ?
                Holder.INSTANCE : new sudokuWelcomeStage();
        return Holder.INSTANCE;

    }

    public static void deleteInstance() {
        Holder.INSTANCE.close();
    }
}

