package Tabshoo_fabrik;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import business.Sportverein;

public class ConcreteProductB extends Product {
	private BufferedWriter aus;

	public ConcreteProductB() throws IOException {
		super();
		this.aus = new BufferedWriter(new FileWriter("Sportverein.txt", true));
	}

	@Override
	public void fuegeInDateiHinzu(Object object) throws IOException {
		Sportverein s = (Sportverein) object;
		this.aus.write("Daten des Sportvereins\n");
		this.aus.write(String.format("%-37s%s%n", "Name des Sportvereins:", s.getName()));
		this.aus.write(String.format("%-37s%s%n", "Ort des Sportvereins:", s.getOrt()));
		this.aus.write(String.format("%-37s%d%n", "Anzahl Mitglieder:", s.getAnzahlMitglieder()));
		this.aus.write(String.format("%-37s%d%n", "Anzahl ehemaliger Mitglieder:",
				s.getAnzahlEhemaligerMitglieder()));
		this.aus.write(String.format("%-37s%s%n", "Sportarten:", s.getSportartenAlsString(',')));
		this.aus.write("\n");
	}

	@Override
	public void schliesseDatei() throws IOException {
		this.aus.close();
	}
}