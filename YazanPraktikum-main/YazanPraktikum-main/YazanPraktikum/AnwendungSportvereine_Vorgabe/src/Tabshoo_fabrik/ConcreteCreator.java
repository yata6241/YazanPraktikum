package Tabshoo_fabrik;

import java.io.IOException;

public class ConcreteCreator extends CreatorTabshoo{

	@Override
	public ProductTabshoo factorymethod() throws IOException {
		// TODO Auto-generated method stub
		return new ConcreteProductCsv();
	}

}
