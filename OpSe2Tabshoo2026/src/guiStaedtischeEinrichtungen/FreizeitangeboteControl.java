package guiStaedtischeEinrichtungen;

import javafx.stage.Stage;
import business.SportvereinModel;

public class FreizeitangeboteControl {

    private FreizeitangeboteView view;
    private SportvereinModel model;

    public FreizeitangeboteControl(Stage primaryStage) {

        this.model = SportvereinModel.getInstance();
        this.view = new FreizeitangeboteView(primaryStage);
    }
}