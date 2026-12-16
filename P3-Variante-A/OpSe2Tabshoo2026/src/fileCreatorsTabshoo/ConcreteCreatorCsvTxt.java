package fileCreatorsTabshoo;

import java.io.IOException;

public class ConcreteCreatorCsvTxt extends ReaderCreatorTabshoo {

	@Override
	public ReaderProductTabshoo factoryMethod(String typ) throws IOException {

		if ("csv".equals(typ)) {
			return new ConcreteProductCsv();
		}
		if ("txt".equals(typ)) {
			return new ConcreteProductTxt();
		}

		throw new IllegalArgumentException("Unbekannter Dateityp");
	}

}
