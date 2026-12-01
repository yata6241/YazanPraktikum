package gui;

import java.io.FileNotFoundException;
import java.io.IOException;

import business.Sportverein;
import business.SportvereinModel;
import javafx.stage.Stage;

public class SportvereinControl {
	private SportvereinModel atModel;
	private SportvereinView atView;

	public SportvereinControl(Stage primaryStage) {
		super();
		this.atModel = new SportvereinModel();
		this.atView = new SportvereinView(this, primaryStage, atModel);
	}

	public void nehmeSportvereinAuf(String name, String ort, int anzahlMitglieder,
			int anzahlEhemaligerMitglieder, String[] sportarten) {
		try {
			this.atModel.setSportverein(
					new Sportverein(name, ort, anzahlMitglieder, anzahlEhemaligerMitglieder, sportarten));
			atView.zeigeInformationsfensterAn("Der Sportverein wurde aufgenommen!");
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void zeigeSportvereineAn() {
		if (this.atModel.getSportverein() != null) {
			this.atView.txtAnzeige.setText(
					this.atModel.getSportverein().gibSportvereinZurueck(' '));
		} else {
			atView.zeigeInformationsfensterAn("Bisher wurde kein Sportverein aufgenommen!");
		}
	}

	public void schreibeSportvereineInCsvDatei() {
		if (this.atModel.getSportverein() == null) {
			atView.zeigeInformationsfensterAn("Bisher wurde kein Sportverein aufgenommen!");
			return;
		}
		try {
			atModel.schreibeSportvereineInCsvDatei();
			atView.zeigeInformationsfensterAn("Der Sportverein wurde in die csv-Datei gespeichert!");
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Speichern: " + exc.getMessage());
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern: " + exc);
		}
	}

	public void schreibeSportvereineInTxtDatei() {
		if (this.atModel.getSportverein() == null) {
			atView.zeigeInformationsfensterAn("Bisher wurde kein Sportverein aufgenommen!");
			return;
		}
		try {
			atModel.schreibeSportvereineInTxtDatei();
			atView.zeigeInformationsfensterAn("Der Sportverein wurde in die txt-Datei gespeichert!");
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Speichern: " + exc.getMessage());
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern: " + exc);
		}
	}

	public void leseAusDatei(String typ) {
		try {
			atModel.leseAusDatei(typ);
			atView.zeigeInformationsfensterAn("Der Sportverein wurde gelesen!");
		} catch (UnsupportedOperationException exc) {
			atView.zeigeInformationsfensterAn(exc.getMessage());
		} catch (FileNotFoundException exc) {
			atView.zeigeFehlermeldungsfensterAn("Sportverein.csv nicht gefunden. Erst csv-Export ausführen!");
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Lesen: " + exc.getMessage());
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen: " + exc);
		}
	}
}