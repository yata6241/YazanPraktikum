package main;

import guiFreizeitangebote.SportvereinControl;
import guiStaedtischeEinrichtungen.FreizeitangeboteControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public void start(Stage primaryStage) {

        new SportvereinControl(primaryStage);

        Stage fensterSportstaetten = new Stage();

        new FreizeitangeboteControl(fensterSportstaetten);
    }

    public static void main(String[] args) {
        launch(args);
    }
}