package guiFreizeitangebote;

import java.io.IOException;

import business.Sportverein;
import business.SportvereinModel;
import javafx.stage.Stage;

public class SportvereinControl {

    private FreizeitangeboteView sportvereinView;
    private SportvereinModel sportvereinModel;

    public SportvereinControl(Stage stage) {
        super();
        this.sportvereinModel = SportvereinModel.getInstance();
        this.sportvereinView = new FreizeitangeboteView(stage, this, sportvereinModel);
    }

    void nehmeSportvereinAuf() {

        try {
            this.sportvereinModel.addSportverein(
                new Sportverein(
                    sportvereinView.getTxtName().getText(),
                    sportvereinView.getTxtOrt().getText(),
                    Integer.parseInt(sportvereinView.getTxtAnzahlMitglieder().getText()),
                    Integer.parseInt(sportvereinView.getTxtAnzahlEhemaligerMitglieder().getText()),
                    sportvereinView.getTxtSportarten().getText().split(";")
                )
            );

        } catch (Exception exc) {
            sportvereinView.zeigeFehlermeldungsfensterAn(exc.getMessage());
        }
    }

    void leseAusDatei(String typ) {

        try {
            if ("csv".equals(typ) || "txt".equals(typ)) {
                sportvereinModel.leseAusDatei(typ);
                sportvereinView.zeigeInformationsfensterAn("Der Sportverein wurde gelesen!");
            } else {
                sportvereinView.zeigeInformationsfensterAn("Noch nicht implementiert!");
            }

        } catch (IOException exc) {
            exc.printStackTrace();
            sportvereinView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");

        } catch (Exception exc) {
            exc.printStackTrace();
            sportvereinView.zeigeFehlermeldungsfensterAn(exc.toString());
        }
    }

    void schreibeSportvereineInCsvDatei() {

        try {
            sportvereinModel.schreibeSportvereineInCsvDatei();
            sportvereinView.zeigeInformationsfensterAn("Die Sportvereine wurden gespeichert!");

        } catch (IOException exc) {
            sportvereinView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");

        } catch (Exception exc) {
            sportvereinView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
        }
    }

    void schreibeSportvereineInTxtDatei() {

        try {
            sportvereinModel.schreibeSportvereineInTxtDatei();
            sportvereinView.zeigeInformationsfensterAn("Die Sportvereine wurden als TXT gespeichert!");

        } catch (IOException exc) {
            sportvereinView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");

        } catch (Exception exc) {
            sportvereinView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
        }
    }
}