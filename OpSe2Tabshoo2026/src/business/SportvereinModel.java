package business;

import java.io.IOException;


import java.util.ArrayList;

import fileCreatorsTabshoo.*;
import ownUtil.Observer;
import ownUtil.Observable;

public class SportvereinModel implements Observable {

    private static SportvereinModel instance;

    private SportvereinModel() {
    }

    public static SportvereinModel getInstance() {
        if (instance == null) {
            instance = new SportvereinModel();
        }
        return instance;
    }
    private Sportverein sportverein;

    private ArrayList<Sportverein> sportvereine = new ArrayList<>();

    private ArrayList<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    @Override
    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update();
        }
    }

    public void leseAusDatei(String typ) throws IOException {

        ReaderCreatorTabshoo creator = new ConcreteCreatorCsvTxt();

        ReaderProductTabshoo reader = creator.factoryMethod(typ);

        try {
            String[] zeile = reader.leseAusDatei();

            if (zeile == null) {
                throw new IOException("Die Datei ist leer!");
            }

            this.sportverein = new Sportverein(zeile[0], zeile[1],
                    Integer.parseInt(zeile[2]),
                    Integer.parseInt(zeile[3]), zeile[4].split("_"));
            this.sportvereine.add(this.sportverein);
        } finally {
            reader.schliesseDatei();
        }

        notifyObservers();
    }

    public void schreibeSportvereineInCsvDatei() throws IOException {

        ReaderCreatorTabshoo creator = new ConcreteCreatorCsvTxt();

        ReaderProductTabshoo writer = creator.factoryMethod("csv");

        try {
            writer.fuegeInDateiHinzu(this.sportvereine);
        } finally {
            writer.schliesseDatei();
        }
    }

    public void schreibeSportvereineInTxtDatei() throws IOException {

        ReaderCreatorTabshoo creator = new ConcreteCreatorCsvTxt();

        ReaderProductTabshoo writer = creator.factoryMethod("txt");

        try {
            writer.fuegeInDateiHinzu(this.sportverein);
        } finally {
            writer.schliesseDatei();
        }
    }

    public Sportverein getSportverein() {
        return sportverein;
    }

    public void setSportverein(Sportverein sportverein) {
        this.sportverein = sportverein;
        this.sportvereine = sportvereine;
        notifyObservers();
    }

	public ArrayList<Sportverein> getSportvereine() {
		return sportvereine;
	}
}