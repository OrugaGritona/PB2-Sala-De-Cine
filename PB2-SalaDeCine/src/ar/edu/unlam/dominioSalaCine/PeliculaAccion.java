package ar.edu.unlam.dominioSalaCine;

public class PeliculaAccion extends Pelicula {

	public PeliculaAccion(String titulo, int duracion, int edadMinima) {
		super(titulo, duracion, edadMinima);
	}

	@Override
	public String mostrarSinopsis() {

		String sinopsis ="Sinopsis de pelicula de Accion"+'\n';
		sinopsis +="Titulo: "+super.getTitulo()+"\n";
		sinopsis +="Duracion en minutos: "+super.getDuracion() +"\n";
		sinopsis +="Edad Minima: " +super.getEdadMinima() +"\n";
		sinopsis +="Las peliculas de accion se caracterizan por tener un alto grado de violencia, explosivos impresionantes y heroes que salvan al mundo.";
					
		return sinopsis;
	}

}
