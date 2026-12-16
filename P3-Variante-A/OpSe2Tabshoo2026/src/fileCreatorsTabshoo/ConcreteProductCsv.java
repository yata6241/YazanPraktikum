package fileCreatorsTabshoo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import business.Sportverein;

public class ConcreteProductCsv extends ReaderProductTabshoo {

	private BufferedReader ein;
	private BufferedWriter aus;

	@Override
	public String[] leseAusDatei() throws IOException {

		ein = new BufferedReader(new FileReader("Sportverein.csv"));

		String zeile = ein.readLine();

		if (zeile == null) {
			return null;
		}

		return zeile.split(";");
	}

	@SuppressWarnings("unchecked")
	@Override
	
	public void fuegeInDateiHinzu(Object object) throws IOException {

	    ArrayList<Sportverein> sportvereine =
	            (ArrayList<Sportverein>) object;

	    aus = new BufferedWriter(
	            new FileWriter("SportvereineAusgabe.csv", true));

	    for (Sportverein sportverein : sportvereine) {

	        aus.write(sportverein.gibSportvereinZurueck(';'));

	        aus.newLine();
	    }
	}

	@Override
	public void schliesseDatei() throws IOException {

		if (ein != null) {
			ein.close();
		}

		if (aus != null) {
			aus.close();
		}
	}
}
