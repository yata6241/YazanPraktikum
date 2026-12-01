package Tabshoo_fabrik;

import java.io.IOException;

public abstract class Product {
	public abstract void fuegeInDateiHinzu(Object object) throws IOException;

	public abstract void schliesseDatei() throws IOException;
}