package fileCreatorsTabshoo;

import java.io.IOException;

public abstract class ReaderProductTabshoo {

	public abstract String[] leseAusDatei() throws IOException;

	public abstract void fuegeInDateiHinzu(Object object) throws IOException;

	public abstract void schliesseDatei() throws IOException;
	

}
