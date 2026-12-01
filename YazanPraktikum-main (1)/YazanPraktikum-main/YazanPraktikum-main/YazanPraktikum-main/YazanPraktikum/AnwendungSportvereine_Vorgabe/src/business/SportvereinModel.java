package business;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import Tabshoo_fabrik.ConcreteCreatorA;
import Tabshoo_fabrik.ConcreteCreatorB;
import Tabshoo_fabrik.Creator;
import Tabshoo_fabrik.Product;

public class SportvereinModel {
	private Sportverein sportverein;

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
	}

	public void leseAusDatei(String typ) throws IOException {
		if ("csv".equals(typ)) {
			Sportverein gelesen = null;
			try (BufferedReader ein = new BufferedReader(new FileReader("Sportverein.csv"))) {
				String zeileText;
				while ((zeileText = ein.readLine()) != null) {
					// -1: leere Felder am Ende nicht abschneiden
					String[] zeile = zeileText.split(";", -1);
					if (zeile.length != 5) {
						continue; // ungültige oder alte Zeile überspringen
					}
					try {
						gelesen = new Sportverein(zeile[0],
								zeile[1],
								Integer.parseInt(zeile[2].trim()),
								Integer.parseInt(zeile[3].trim()),
								zeile[4].split("_"));
					} catch (NumberFormatException exc) {
						// Zeile überspringen
					}
				}
			}
			if (gelesen == null) {
				throw new IOException("Keine gültige Zeile in Sportverein.csv gefunden.");
			}
			this.sportverein = gelesen;
		} else {
			throw new UnsupportedOperationException("Noch nicht implementiert!");
		}
	}

	public void schreibeSportvereineInCsvDatei() throws IOException {
		// Creator-Objekt, gespeichert als abstrakter Typ
		Creator creator = new ConcreteCreatorA();
		// Product-Objekt über die Fabrik-Methode, gespeichert als abstrakter Typ
		Product writer = creator.factoryMethod();
		try {
			writer.fuegeInDateiHinzu(this.sportverein);
		} finally {
			writer.schliesseDatei();
		}
	}

	public void schreibeSportvereineInTxtDatei() throws IOException {
		Creator creator = new ConcreteCreatorB();
		Product writer = creator.factoryMethod();
		try {
			writer.fuegeInDateiHinzu(this.sportverein);
		} finally {
			writer.schliesseDatei();
		}
	}
}