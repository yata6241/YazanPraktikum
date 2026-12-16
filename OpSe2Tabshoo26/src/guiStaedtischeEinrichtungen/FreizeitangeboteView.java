package guiStaedtischeEinrichtungen;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import business.Sportverein;
import business.SportvereinModel;
import ownUtil.Observer;

public class FreizeitangeboteView implements Observer {

    private SportvereinModel model = SportvereinModel.getInstance();

    private Pane pane = new Pane();
    private Label lblAnzeige = new Label("Anzeige Sportvereine");
    private TextArea txtAnzeige = new TextArea();
    private Button btnAnzeige = new Button("Anzeige");

    public FreizeitangeboteView(Stage primaryStage) {

        Scene scene = new Scene(pane, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Anzeige von Sportst�tten");

        lblAnzeige.setLayoutX(200);
        lblAnzeige.setLayoutY(30);

        txtAnzeige.setLayoutX(200);
        txtAnzeige.setLayoutY(70);
        txtAnzeige.setPrefSize(250, 250);

        btnAnzeige.setLayoutX(200);
        btnAnzeige.setLayoutY(340);

        pane.getChildren().addAll(lblAnzeige, txtAnzeige, btnAnzeige);

        btnAnzeige.setOnAction(e -> {
            zeigeSportvereineAn();
        });

        this.model.addObserver(this);

        primaryStage.show();
    }


public void zeigeSportvereineAn() {
    String text = "";
    for (Sportverein sportverein : model.getSportvereine()) {
        text = text + sportverein.gibSportvereinZurueck(' ') + "\n";
    }
    txtAnzeige.setText(text);
}

    @Override
    public void update() {
        zeigeSportvereineAn();
    }
}