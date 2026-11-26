package Tabshoo_fabrik;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import business.Sportverein;

public class ConcreteProductCsv extends ProductTabshoo{
	private BufferedWriter aus;
	
	public ConcreteProductCsv() throws IOException {
		super();
		this.aus = new BufferedWriter(new FileWriter("Sportverein.csv", true));
	}

	public void fuegeInDateiHinZu(Object object) throws IOException {
		Sportverein sportverein = (Sportverein) object;
		this.aus.write(sportverein.gibSportvereinZurueck(';'));
	}

	@Override
	public void schliesseAus() throws IOException {
		this.aus.close();
		
	}

}
