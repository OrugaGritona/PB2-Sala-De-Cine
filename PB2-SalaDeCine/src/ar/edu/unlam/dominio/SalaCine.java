package ar.edu.unlam.dominio;

public class SalaCine {
	private Asiento[][] butacas;
	private Pelicula pelicula;

	public SalaCine(int fila, int columna) {
		this.pelicula = null;
		this.butacas = new Asiento[fila][columna];

		for (int i = 0; i < fila; i++) {
			for (int j = 0; j < columna; j++) {
				this.butacas[i][j] = new Asiento();
			}
		}
	}

	public Asiento[][] getButacas() {
		return butacas;
	}

	public boolean estaOcupada(int fila, int columna) {
		if (!butacaValida(fila, columna)) {
			return false;
		}
		return butacas[fila][columna].estaOcupado();
	}

	public boolean ocuparButaca(int fila, int columna, String nombreComprador) {
		if (!butacaValida(fila, columna)) {
			return false;

		}
		if (butacas[fila][columna].estaOcupado()) {
			return false; // No se puede ocupar porque ya está ocupada
		}
		// Ocupamos la butaca y se actualiza contador
		butacas[fila][columna].ocupar(nombreComprador);
		return true;

	}

	public boolean hayEspacioPara(int cantidadDePersonas) {
		if (cantidadDePersonas <= 0 || cantidadDePersonas > butacas[0].length) {
			return false;
		}

		// Recorremos fila por fila buscando espacios
		int butacasConsecutivasLibres = 0;
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				if (!this.butacas[i][j].estaOcupado()) {
					butacasConsecutivasLibres++;
					if (butacasConsecutivasLibres >= cantidadDePersonas) {
						return true; // se encontró bloque contiguo libre
					}
				} else {
					butacasConsecutivasLibres = 0;
				}

			}
		}
		return false;
	}

	public int contarAsientosOcupados() {
		int contador = 0;
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				if (this.butacas[i][j].estaOcupado())
				contador++;

			}
		}
		return contador;
	}

	public int getTotalAsientos() {
		return butacas.length * butacas[0].length;
	}

	public Pelicula getPeliculaActual() {
		return pelicula;
	}

	public String getTitulo() {
		return (pelicula != null) ? pelicula.getTitulo() : "Sin pelicula asignada";
	}

	public void cambiarPelicula(Pelicula pelicula) {
		this.pelicula = pelicula;
	}

	public boolean venderBoleto(int fila, int columna, int edad, String nombreComprador) {
		if(pelicula == null) {
			return false;
		}
		
		if (!butacaValida(fila, columna)) {
			return false;
		}
		if(butacas[fila][columna].estaOcupado()) {
			return false;
		}
		if (edad < this.pelicula.getEdadMinima()) {
			return false;
		}
		if (nombreComprador == null || nombreComprador.isEmpty()) {
			return false;
		}
		butacas[fila][columna].ocupar(nombreComprador);
		return true;
	}

	public boolean liberarAsiento(int fila, int columna) {
		if (!butacaValida(fila, columna)) {
			return false;
		}
		
			butacas[fila][columna].liberar();
			return true;
		}
		

	public boolean butacaValida(int fila, int columna) {
		// verifico que fila esté dentro del rango
		if (fila < 0 || fila >= butacas.length) {
			return false;
		}

		// verifico que columna esté dentro del rango
		if (columna < 0 || columna >= butacas[fila].length) {
			return false;
		}

		return true;
	}

	public void liberarTodosLosAsientos() {
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				butacas[i][j].liberar();
			}
		}
	}

}

