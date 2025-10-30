package ar.edu.unlam.dominioSalaCine;

public class PeliculaInfantil extends Pelicula{

	public PeliculaInfantil(String titulo, int duracion, int edadMinima) {
		super(titulo, duracion, edadMinima);
	}

	@Override
	public String mostrarSinopsis() {
		String sinopsis = "Sinopsis de pelicula  Infantil"+ '\n';
		sinopsis += "Titulo: " + super.getTitulo() + '\n';
		sinopsis += "Duración en minutos: " + super.getDuracion() + '\n';
		sinopsis += "Edad Minima: " + super.getEdadMinima()  + '\n';
		sinopsis += "Las peliculas infantiles muestran historias con personajes que intentan transmitir valores a los más pequeños";
		return sinopsis;
		
	}

}
