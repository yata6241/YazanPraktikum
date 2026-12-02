package business;

import java.io.BufferedWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import fabrik.ConcreteCreatorA;
import fabrik.ConcreteCreatorB;
import fabrik.Creator;
import fabrik.Product;
import ownUtil.Observer;

public class SportvereineModel {

    private Sportverein sportverein;
    private ArrayList<Observer> observers = new ArrayList<Observer>();

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
		this.notifyObservers();
	}

	public void addObserver(Observer obs) {
		this.observers.add(obs);
	}

	public void removeObserver(Observer obs) {
		this.observers.remove(obs);
	}

	public void notifyObservers() {
		for (Observer obs : this.observers) {
			obs.update();
		}
	}

    public void schreibeSportvereineInCsvDatei() throws IOException {
        try (BufferedWriter aus = new BufferedWriter(
                new FileWriter("SportvereineAusgabe.csv", true))) {
            aus.write(this.sportverein.gibSportvereinZurueck(';'));
        }
    }

    public void leseSportvereinAusCsvDatei() throws IOException {
        // Creator-Objekt, Variable vom Typ der abstrakten Creator-Klasse
        Creator creator = new ConcreteCreatorA();
        // Product-Objekt ueber die Factory-Methode
        Product reader = creator.factoryMethod();
        try {
            this.sportverein = erzeugeSportverein(reader.leseAusDatei());
        } finally {
            reader.schliesseDatei();
        }
    }

    public void leseSportvereinAusTxtDatei() throws IOException {
        Creator creator = new ConcreteCreatorB();
        Product reader = creator.factoryMethod();
        try {
            this.sportverein = erzeugeSportverein(reader.leseAusDatei());
        } finally {
            reader.schliesseDatei();
        }
    }

    private Sportverein erzeugeSportverein(String[] zeile) {
        return new Sportverein(
                zeile[0].trim(),
                zeile[1].trim(),
                Integer.parseInt(zeile[2].trim()),
                Integer.parseInt(zeile[3].trim()),
                zeile[4].split("_"));
    }
}
