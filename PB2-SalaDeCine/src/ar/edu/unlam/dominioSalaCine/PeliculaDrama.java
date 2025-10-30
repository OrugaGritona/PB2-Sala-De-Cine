package ar.edu.unlam.dominioSalaCine;

public class PeliculaDrama extends Pelicula {

	public PeliculaDrama(String titulo, int duracion, int edadMinima) {
		super(titulo, duracion, edadMinima);
	}

	@Override
	public String mostrarSinopsis() {
	
		String sinopsis = "Sinopsis de pelicula de Drama"+ '\n';
		sinopsis += "Titulo: " + super.getTitulo() + '\n';
		sinopsis += "Duración en minutos: " + super.getDuracion() + '\n';
		sinopsis += "Edad Minima: " + super.getEdadMinima()  + '\n';
		sinopsis += "Las peliculas de drama se caracterizan por desarrollar historias complejas, existenciales y   problematicas que afectan al ser humano.";
		return sinopsis;
		
	}

}
