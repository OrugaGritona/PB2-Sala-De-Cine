package ar.edu.unlam.dominioCandyBar;

import java.util.Comparator;

public class BebidasOrdenadasPorPrecio implements Comparator<Bebida>{

	@Override
	public int compare(Bebida o1, Bebida o2) {
		return o1.getPrecio().compareTo(o2.getPrecio()) ;
	}

}
