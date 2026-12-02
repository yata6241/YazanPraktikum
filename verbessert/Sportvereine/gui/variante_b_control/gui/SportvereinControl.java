package gui;

import java.io.IOException;

import business.Sportverein;
import business.SportvereinModel;
import javafx.stage.Stage;
import ownUtil.Observer;

// ConcreteObserver
public class SportvereinControl implements Observer {
	private SportvereinModel atModel;
	private SportvereinView atView;

	public SportvereinControl(Stage primaryStage) {
		super();
		this.atModel = new SportvereinModel();
		this.atView = new SportvereinView(this, primaryStage, atModel);
		this.atModel.addObserver(this);
	}

	@Override
	public void update() {
		Sportverein s = this.atModel.getSportverein();
		if (s != null) {
			this.atView.txtAnzeige.setText(s.gibSportvereinZurueck(' '));
		}
	}

	public void nehmeSportvereinAuf(String name, String ort, int anzahlMitglieder,
			int anzahlEhemaligerMitglieder, String[] sportarten) {
		try {
			this.atModel.setSportverein(
					new Sportverein(name, ort, anzahlMitglieder, anzahlEhemaligerMitglieder, sportarten));
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void schreibeSportvereineInCsvDatei() {
		try {
			atModel.schreibeSportvereineInCsvDatei();
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	public void schreibeSportvereineInTxtDatei() {
		try {
			atModel.schreibeSportvereineInTxtDatei();
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	public void leseAusDatei(String typ) {
		try {
			atModel.leseAusDatei(typ);
		} catch (IOException exc) {
			atView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			atView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}
}
