package ar.edu.unlam.dominioSalaCine;

import java.util.Map;

import ar.edu.unlam.excepcionesSalaCine.AsientoInexistenteException;
import ar.edu.unlam.excepcionesSalaCine.AsientoOcupadoException;
import ar.edu.unlam.excepcionesSalaCine.EdadNoPermitidaException;

import java.util.*;
import java.util.HashMap;
import java.util.List;

public class SalaCine {
	private String nombre;
	private Map<String, Asiento> butacas;
	private Pelicula pelicula;

	public SalaCine() {
		this.nombre = nombre;
		this.butacas = new LinkedHashMap<>();
		this.pelicula = null;

	}

	public SalaCine(int filas, int columnas) {
		this.pelicula = null;
		this.butacas = new LinkedHashMap<>();

		for (int i = 0; i < filas; i++) {
			char fila = (char) ('A' + i);

			for (int j = 0; j < columnas; j++) {
				String clave = fila + String.valueOf(j);
				this.butacas.put(clave, new Asiento());

			}
		}
	}

	public List<Asiento> getButacas() {
		return new ArrayList<>(butacas.values());
	}

	public Map<String, Asiento> getButacasEnMap() {
	    return this.butacas;
	}

	public boolean estaOcupada(String fila, int columna) {
		Asiento asiento = butacas.get(fila.toUpperCase() + columna);
		if (!yaExisteButaca(fila, columna)) {
			return false;
		}
		return asiento.estaOcupado();
	}

	public boolean ocuparButaca(String fila, int columna, String nombreComprador) {
		String clave = fila.toUpperCase() + columna;
		Asiento asiento = butacas.get(clave);

		if (!yaExisteButaca(fila, columna) || asiento.estaOcupado()) {
			return false;
		}
		// Ocupamos la butaca
		asiento.ocupar(nombreComprador);
		return true;
	}

	public boolean hayEspacioPara(int cantidadDePersonas) {
		if (cantidadDePersonas <= 0) {
			return false;
		}
		char filaActual = ' ';
		int butacasConsecutivasLibres = 0;
		// Recorremos fila por fila buscando espacios
		for (String clave : butacas.keySet()) {
			char fila = clave.charAt(0);
			if (fila != filaActual) {
				butacasConsecutivasLibres = 0;
				filaActual = fila;
			}
			Asiento a = butacas.get(clave);
			if (a != null && !a.estaOcupado()) {
				butacasConsecutivasLibres++;
				if (butacasConsecutivasLibres >= cantidadDePersonas) {
					return true;
					// se encontró bloque contiguo libre
				}
			} else {
				butacasConsecutivasLibres = 0;
			}
		}
		return false;
	}

	public int contarAsientosOcupados() {
		int ocupadas = 0;

		for (Asiento asiento : butacas.values()) {
			if (asiento.estaOcupado()) {
				ocupadas++;
			}
		}
		return ocupadas;
	}

	public int getTotalAsientos() {
		return this.butacas.size();
	}

	public Pelicula getPeliculaActual() {
		return this.pelicula;
	}

	public String getTitulo() {
		return (pelicula != null) ? pelicula.getTitulo() : "Sin pelicula asignada";
	}

	public void cambiarPelicula(Pelicula pelicula) {
		this.pelicula = pelicula;
	}

	public boolean venderBoleto(String fila, int columna, int edad, String nombreComprador)
	        throws AsientoOcupadoException, AsientoInexistenteException, EdadNoPermitidaException {

        String clave = fila.toUpperCase() + columna;

        try {
            if (pelicula == null) {
                return false;
            }

            if (!yaExisteButaca(fila, columna)) {
                throw new AsientoInexistenteException("La butaca " + clave + " no existe.");
            }

            Asiento asiento = butacas.get(clave);

            if (asiento.estaOcupado()) {
                throw new AsientoOcupadoException("La butaca " + clave + " ya está ocupada.");
            }

            if (edad < this.pelicula.getEdadMinima()) {
                throw new EdadNoPermitidaException("Edad no permitida para esta película.");
            }

            if (nombreComprador == null || nombreComprador.isEmpty()) {
                return false;
            }

            asiento.ocupar(nombreComprador);
            return true;

        } catch (AsientoInexistenteException e) {
            return false;
        } catch (AsientoOcupadoException e) {
            return false;
        } catch (EdadNoPermitidaException e) {
            return false;
        }
    }

	public boolean liberarAsiento(String fila, int columna) {
		String clave = fila.toUpperCase() + columna;
		Asiento asiento = butacas.get(clave);

		if (asiento == null) {
			return false;
		}
		asiento.liberar();
		return true;
	}

	public boolean agregarAsiento(String fila, int columna) {
		String clave = fila.toUpperCase() + columna;
		if (yaExisteButaca(fila, columna)) {
			return false;
		}
		butacas.put(clave, new Asiento(fila, columna));
		return true;

	}

	public boolean yaExisteButaca(String fila, int columna) {
		String clave = fila.toUpperCase() + columna;
		return butacas.containsKey(clave);
	}

	public void liberarTodosLosAsientos() {
		for (Asiento a : butacas.values()) {
			a.liberar();
		}

	}

}
