package ar.edu.unlam.dominioSalaCine;

public class PeliculaTerror extends Pelicula{

	public PeliculaTerror(String titulo, int duracion, int edadMinima) {
		super(titulo, duracion, edadMinima);
	}

	@Override
	public String mostrarSinopsis() {
		String sinopsis = "Sinopsis de pelicula de Terror"+ '\n';
		sinopsis += "Titulo: " + super.getTitulo() + '\n';
		sinopsis += "Duración en minutos: " + super.getDuracion() + '\n';
		sinopsis += "Edad Minima: " + super.getEdadMinima()  + '\n';
sinopsis +="Genero que busca provocar miedo físico o psicológico en sus espectadores.  Las películas de terror suelen explorar temas oscuros ";
		return sinopsis;
	}

}
