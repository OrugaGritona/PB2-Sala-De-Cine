package ar.edu.unlam.dominioCandyBar;

import java.util.Comparator;

public class SnacksOrdenadosPorNombre implements Comparator<Snack> {

	@Override
	public int compare(Snack o1, Snack o2) {
		int resultado = o1.getNombre().compareToIgnoreCase(o2.getNombre());

		if (resultado == 0) {
			return Double.compare(o1.getPrecio(), o2.getPrecio());
		}
		return resultado;

	}

}
