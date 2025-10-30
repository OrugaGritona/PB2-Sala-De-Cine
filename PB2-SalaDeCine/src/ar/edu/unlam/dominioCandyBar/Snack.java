package ar.edu.unlam.dominioCandyBar;

import ar.edu.unlam.enums.Tamanio;

public class Snack extends Producto{

	private Tamanio tamanio;
	public Snack(String nombre, Double precio, Tamanio tamanio, Integer stock) {
		super(nombre, precio, stock);
	this.tamanio=tamanio;
	}


	public Tamanio getTamanio() {
		return tamanio;
	}

	@Override
	public Double calcularPrecioFinal() {
		Double precioFinal = 0.0;
		Double recargo =1.2;
		Double descuento=0.85;
		
		if(this.getTamanio().equals(Tamanio.GRANDE)) {
			precioFinal=this.getPrecio() * recargo;
		}else if(this.getTamanio().equals(Tamanio.PEQUENIO)) {
precioFinal = this.getPrecio() *descuento ;
		}else {
			precioFinal = this.getPrecio() ;
		}
		return precioFinal;
	}


	

}
