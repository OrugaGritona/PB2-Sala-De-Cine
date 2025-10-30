package ar.edu.unlam.dominioSalaCine;

public class Asiento {
	private String fila;
	private Integer columna;
	private String nombreComprador;
	private boolean ocupado;
		
	public Asiento() {
		this.liberar();
	}
	
	public Asiento( String fila, Integer columna) {
		this.fila= fila;
		this.columna =columna;
		this.nombreComprador = "";
		this.ocupado = false;
	}
	
	public String getNombreComprador() {
		return nombreComprador;
	}
	
	public void ocupar(String nombreComprador) {
		this.nombreComprador = nombreComprador;
		this.ocupado = true;
	}
	
	public void liberar() {
		this.nombreComprador = "";
		this.ocupado = false;
	}
	
	public boolean estaOcupado() {
		return ocupado;
	}

	@Override
	public int hashCode() {
		return (fila.toUpperCase()+columna).hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		
		if(this ==obj) return true;
		if(!(obj instanceof Asiento))return false;
		Asiento otro = (Asiento) obj;
		return this.fila.equalsIgnoreCase(otro.fila) && this.columna ==otro.columna;
	}

	@Override
	public String toString() {
		return this.fila.toUpperCase() + this.columna +(ocupado ? " (Ocupada)" : " (Libre)");
	}	
	
}
