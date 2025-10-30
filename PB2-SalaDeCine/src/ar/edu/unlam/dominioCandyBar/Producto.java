package ar.edu.unlam.dominioCandyBar;

import java.util.Objects;

public abstract class Producto implements Comparable<Producto> {

	private String nombre;
	private Double precio;
	private Integer stock;

	public Producto(String nombre, Double precio, Integer stock) {
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public String getNombre() {
		return nombre;
	}

	public Double getPrecio() {
		return precio;
	}

	public Integer getStock() {
		return stock;
	}

	public abstract Double calcularPrecioFinal();

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto otro = (Producto) obj;
		//return Objects.equals(nombre, other.nombre);
return this.nombre.equalsIgnoreCase(otro.nombre);
	}

	@Override
	public int compareTo(Producto otro) {
		int resultado = Integer.compare(this.stock, otro.stock);
		if(resultado==0) {
		return this.nombre.compareToIgnoreCase(otro.nombre);
	}

	return resultado;


	}

}
