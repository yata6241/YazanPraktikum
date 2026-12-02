package fabrik;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// liest den Sportverein aus einer txt-Datei (jedes Attribut in einer eigenen Zeile)
public class ConcreteProductB extends Product {

    private BufferedReader ein;

    public ConcreteProductB() throws IOException {
        this.ein = new BufferedReader(new FileReader("Sportverein.txt"));
    }
    @Override
    public String[] leseAusDatei() throws IOException {
        String[] ergebnisZeile = new String[5];
        int i = 0;
        String zeile;
        while (i < ergebnisZeile.length && (zeile = this.ein.readLine()) != null) {
            int index = zeile.indexOf(':');
            if (index < 0) {
                continue; // Überschrift oder Leerzeile überspringen
            }
            ergebnisZeile[i] = zeile.substring(index + 1).trim();
            i++;
        }
        if (i < ergebnisZeile.length) {
            throw new IOException("Die Datei Sportverein.txt enthält weniger als 5 Werte.");
        }
        return ergebnisZeile;
    }

    @Override
    public void schliesseDatei() throws IOException {
        this.ein.close();
    }
}
