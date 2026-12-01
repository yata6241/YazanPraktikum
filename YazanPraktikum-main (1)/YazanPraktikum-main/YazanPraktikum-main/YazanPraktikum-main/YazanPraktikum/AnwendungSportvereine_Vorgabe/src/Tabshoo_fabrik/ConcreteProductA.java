package Tabshoo_fabrik;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import business.Sportverein;

public class ConcreteProductA extends Product {
	private BufferedWriter aus;

	public ConcreteProductA() throws IOException {
		super();
		this.aus = new BufferedWriter(new FileWriter("Sportverein.csv", true));
	}

	public void fuegeInDateiHinzu(Object object) throws IOException {
		Sportverein s = (Sportverein) object;
		// eine Zeile, Sportarten mit "_" getrennt -> passt zu leseAusDatei
		this.aus.write(s.getName() + ";"
				+ s.getOrt() + ";"
				+ s.getAnzahlMitglieder() + ";"
				+ s.getAnzahlEhemaligerMitglieder() + ";"
				+ s.getSportartenAlsString('_') + "\n");
	}

	@Override
	public void schliesseDatei() throws IOException {
		this.aus.close();
	}
}