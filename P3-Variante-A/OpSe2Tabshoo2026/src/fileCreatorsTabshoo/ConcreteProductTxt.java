package fileCreatorsTabshoo;

import java.io.BufferedReader;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.Sportverein;

public class ConcreteProductTxt extends ReaderProductTabshoo {

	private BufferedReader ein;
	private BufferedWriter aus;

	@Override
	public String[] leseAusDatei() throws IOException {

		ein = new BufferedReader(new FileReader("Sportverein.txt"));

		String[] zeile = new String[5];

		for (int i = 0; i < 5; i++) {
			zeile[i] = ein.readLine();
		}

		return zeile;
	}

	@Override
	public void fuegeInDateiHinzu(Object object) throws IOException {

		Sportverein sportverein = (Sportverein) object;

		aus = new BufferedWriter(new FileWriter("SportvereineAusgabe.txt", true));

		aus.write(sportverein.gibSportvereinZurueck(' '));
		aus.newLine();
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
