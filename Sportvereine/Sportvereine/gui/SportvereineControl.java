package gui;

import java.io.IOException;

import business.Sportverein;
import business.SportvereineModel;
import javafx.stage.Stage;

public class SportvereineControl {

    private SportvereineModel atModel;
    private SportvereineView atView;

    public SportvereineControl(Stage primaryStage) {
        this.atModel = new SportvereineModel();
        this.atView = new SportvereineView(this, primaryStage);
    }

    // Die View reicht die Rohtexte der Textfelder durch, Parsen passiert hier.
    public void nehmeSportvereinAuf(String name, String ort, String anzahlMitglieder,
            String anzahlEhemaligerMitglieder, String sportarten) {
        try {
            this.atModel.setSportverein(new Sportverein(
                    name,
                    ort,
                    Integer.parseInt(anzahlMitglieder.trim()),
                    Integer.parseInt(anzahlEhemaligerMitglieder.trim()),
                    sportarten.split(";")));
            atView.zeigeInformationsfensterAn("Der Sportverein wurde aufgenommen!");
        } catch (NumberFormatException exc) {
            atView.zeigeFehlermeldungsfensterAn(
                    "Die Anzahlen muessen ganze Zahlen sein!");
        } catch (Exception exc) {
            atView.zeigeFehlermeldungsfensterAn(exc.getMessage());
        }
    }

    public void zeigeSportvereineAn() {
        if (this.atModel.getSportverein() != null) {
            atView.zeigeSportvereineAn(this.atModel.getSportverein().gibSportvereinZurueck(' '));
        } else {
            atView.zeigeInformationsfensterAn("Bisher wurde kein Sportverein aufgenommen!");
        }
    }

    public void leseAusDatei(String typ) {
        try {
            if ("csv".equals(typ)) {
                this.atModel.leseSportvereinAusCsvDatei();
            } else if ("txt".equals(typ)) {
                this.atModel.leseSportvereinAusTxtDatei();
            } else {
                atView.zeigeFehlermeldungsfensterAn("Unbekannter Dateityp: " + typ);
                return;
            }
            atView.zeigeInformationsfensterAn("Der Sportverein wurde gelesen!");
        } catch (IOException exc) {
            exc.printStackTrace();

            atView.zeigeFehlermeldungsfensterAn(
                "Fehler beim Import: " + exc.getMessage()
            );
        
        }  catch (NumberFormatException exc) {
            atView.zeigeFehlermeldungsfensterAn(
                    "Anzahlen in der Datei muessen ganze Zahlen sein: " + exc.getMessage());
            } catch (Exception exc) {
                exc.printStackTrace();
                atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen: " + exc);
            }
    }

    public void schreibeSportvereineInCsvDatei() {
        if (this.atModel.getSportverein() == null) {
            atView.zeigeInformationsfensterAn("Bisher wurde kein Sportverein aufgenommen!");
            return;
        }
        try {
            this.atModel.schreibeSportvereineInCsvDatei();
            atView.zeigeInformationsfensterAn("Die Sportvereine wurden gespeichert!");
        } catch (IOException exc) {
            atView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
        } catch (Exception exc) {
            atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
        }
    }
}
