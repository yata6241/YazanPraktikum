package Tabshoo_fabrik;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import business.Sportverein;

public class ConcreateProductB extends ProductTabshoo{
	private BufferedWriter aus;
	
	
	public ConcreateProductB() throws IOException {
		super();
		this.aus = new BufferedWriter(new FileWriter("Sportverein.txt", true));
	}

	@Override
	public void fuegeInDateiHinZu(Object object) throws IOException {
		Sportverein s = (Sportverein) object;
		this.aus.write("Name" + s.getName() + "\n");
		this.aus.write("Ort" +  s.getOrt() + "\n");
		this.aus.write("AnzahlMitgeleider" + s.getAnzahlMitglieder()+ "\n");
		this.aus.write("Anzahlaltemitgeleider " + s.getAnzahlEhemaligerMitglieder() + "\n");
		this.aus.write("Sportarten" + s.getSportarten() + "\n");
		this.aus.write("\n");
	}

	@Override
	public void schliesseAus() throws IOException {
		this.aus.close();
		
	}

}
