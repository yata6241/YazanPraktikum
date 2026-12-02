package fabrik;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// liest den Sportverein aus einer csv-Datei (eine Zeile, Trenner ";")
public class ConcreteProductA extends Product {

    private BufferedReader ein;

    public ConcreteProductA() throws IOException {
        this.ein = new BufferedReader(new FileReader("Sportverein.csv"));
    }

    @Override
    public String[] leseAusDatei() throws IOException {
        String zeile = this.ein.readLine();
        if (zeile == null) {
            throw new IOException("Die Datei Sportverein.csv ist leer.");
        }
        return zeile.split(";");
    }

    @Override
    public void schliesseDatei() throws IOException {
        this.ein.close();
    }
}
