package fileCreatorsTabshoo;

import java.io.IOException;

public abstract class ReaderCreatorTabshoo {

	public abstract ReaderProductTabshoo factoryMethod(String typ) throws IOException;

}
