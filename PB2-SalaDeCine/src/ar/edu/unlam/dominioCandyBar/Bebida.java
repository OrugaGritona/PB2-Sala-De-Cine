package ar.edu.unlam.dominioCandyBar;

import ar.edu.unlam.enums.Contenedor;

public class Bebida extends Producto {
	private Contenedor envase;

	public Bebida(String nombre, Double precio, Contenedor envase, Integer stock) {
		super(nombre, precio, stock);
		this.envase = envase;
	}


	public Contenedor getEnvase() {
		return envase;
	}

	@Override
	public Double calcularPrecioFinal() {
		Double precioFinal = 0.0;
		Double porcentaje = 1.1;

		precioFinal = this.getEnvase().equals(Contenedor.BOTELLA) ? this.getPrecio() * porcentaje   : this.getPrecio() ;

		return precioFinal;
	}



}
