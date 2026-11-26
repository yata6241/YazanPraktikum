package business;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import Tabshoo_fabrik.ConcreteCreator;
import Tabshoo_fabrik.ConcreteCreatorB;
import Tabshoo_fabrik.CreatorTabshoo;
import Tabshoo_fabrik.ProductTabshoo;

public class SportvereinModel {
	private Sportverein sportverein;

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
	}
	public void leseAusDatei(String typ) throws IOException{
    	
      			BufferedReader ein = new BufferedReader(new FileReader("Sportverein.csv"));
      			String[] zeile = ein.readLine().split(";");
      			this.sportverein = new Sportverein(zeile[0], 
      				zeile[1], 
      				Integer.parseInt(zeile[2]), 
      				Integer.parseInt(zeile[3]), 
      				zeile[4].split("_"));
      				ein.close();
      		}
	public void schreibeSportvereineInCsvDatei() throws IOException {
		CreatorTabshoo creator = new ConcreteCreator();
		ProductTabshoo writer = creator.factorymethod();
		writer.fuegeInDateiHinZu(this.sportverein);
		writer.schliesseAus();
		
	}
	public void schreibeSportvereineInTxtDatei() throws IOException {
		CreatorTabshoo creator = new ConcreteCreatorB();
		ProductTabshoo writer = creator.factorymethod();
		writer.fuegeInDateiHinZu(this.sportverein);
		writer.schliesseAus();
		
	}
}
