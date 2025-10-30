package ar.edu.unlam.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import ar.edu.unlam.dominioSalaCine.*;

public class PeliculaTest {

	Pelicula peliNueva;

	@Before
	public void setup() {
		this.peliNueva = new PeliculaComedia("El cocodrilo desdentado", 90, 13);
	}

	@Test
	public void crearUnPeliculaConDatosCorrectos() {

		String tituloEsperado = "El cocodrilo desdentado";
		String tituloObtenido = peliNueva.getTitulo();
		int edadEsperada = 13;
		int edadObtenida = peliNueva.getEdadMinima();
		int duracionEsperada = 90;
		int duracionObtenida = peliNueva.getDuracion();

		assertEquals(tituloEsperado, tituloObtenido);
		assertEquals(edadEsperada, edadObtenida);
		assertEquals(duracionEsperada, duracionObtenida);
	}

	@Test
	public void CrearDosPeliculasConDatosIdenticosSonConsideradasIguales() {

		Pelicula peli2 = new PeliculaComedia("El cocodrilo desdentado", 90, 13);

		boolean esperado = true;
		boolean obtenido = peliNueva.equals(peli2);

		assertEquals(esperado, obtenido);
		assertEquals(peliNueva.hashCode(), peli2.hashCode());

	}

	@Test
	public void crearDosPeliculasConDiferentesDatosNoSonConsideradasIguales() {

		Pelicula otraPeli = new PeliculaComedia("La venganza de Angueto", 80, 7);

		assertFalse(peliNueva.equals(otraPeli));

	}
@Test
public void crearUnaPeliculaDeDramaExitosamente() {
	
	Pelicula nuevoDrama =new PeliculaDrama("El viaje", 125, 13);
	
	String tituloEsperado = "El viaje";
	String tituloObtenido = nuevoDrama.getTitulo();
	int duracionEsperada = 125;
	int duracionObtenida = nuevoDrama.getDuracion();
	int edadMinimaEsperada = 13;
	int edadMinimaObtenida = nuevoDrama.getEdadMinima();
	
	assertEquals(tituloEsperado, tituloObtenido);
	assertEquals(duracionEsperada, duracionObtenida);
	assertEquals(edadMinimaEsperada, edadMinimaObtenida);
	
}
@Test
public void crearUnaPeliculaInfantilExitosamente() {
	
	Pelicula peliInfantil =new PeliculaInfantil("Turbo", 88, 6);
	
	String tituloEsperado = "Turbo";
	String tituloObtenido = peliInfantil.getTitulo();
	int duracionEsperada = 88;
	int duracionObtenida = peliInfantil.getDuracion();
	int edadMinimaEsperada = 6;
	int edadMinimaObtenida = peliInfantil.getEdadMinima();
	
	assertEquals(tituloEsperado, tituloObtenido);
	assertEquals(duracionEsperada, duracionObtenida);
	assertEquals(edadMinimaEsperada, edadMinimaObtenida);
	
}
@Test
public void crearUnaPeliculaDeTerrorExitosamente() {
	
	Pelicula nuevoTerror =new PeliculaTerror("Asphix", 95, 16);
	
	String tituloEsperado = "Asphix";
	String tituloObtenido = nuevoTerror.getTitulo();
	int duracionEsperada = 95;
	int duracionObtenida = nuevoTerror.getDuracion();
	int edadMinimaEsperada = 16;
	int edadMinimaObtenida = nuevoTerror.getEdadMinima();
	
	assertEquals(tituloEsperado, tituloObtenido);
	assertEquals(duracionEsperada, duracionObtenida);
	assertEquals(edadMinimaEsperada, edadMinimaObtenida);
}

@Test
public void verificarQueDosPeliculasDeDistintoGeneroNoSonIguales() {
	
	Pelicula nuevoTerror =new PeliculaTerror(" Asphix", 95, 16);
Pelicula nuevoDrama = new PeliculaDrama("Asphix", 95, 16);

assertFalse(nuevoTerror.equals(nuevoDrama));
	
}
@Test
public void queToStringDeLasPeliculasNoSeaNull() {
    assertNotNull(new PeliculaDrama("Drama", 120, 13).toString());
    assertNotNull(new PeliculaInfantil("Infantil", 90, 0).toString());
    assertNotNull(new PeliculaTerror("Terror", 100, 18).toString());
    assertNotNull(new PeliculaAccion("Acción", 110, 16).toString());
    assertNotNull(new PeliculaComedia("Comedia", 95, 13).toString());
}
@Test
public void mostrarSinopsisDeUnaPeliculaInfantilExitosamente() {
	Pelicula peliInfantil =new PeliculaInfantil("Turbo", 88, 6);

    

    String esperado =
            "Sinopsis de pelicula  Infantil\n" +
            "Titulo: Turbo\n" +
            "Duración en minutos: 88\n" +
            "Edad Minima: 6\n" +
            "Las peliculas infantiles muestran historias con personajes que intentan transmitir valores a los más pequeños";

    String obtenido = peliInfantil.mostrarSinopsis();
    
    assertEquals(esperado, obtenido);
}

@Test
public void mostrarSinopsisDeUnaPeliculaDramaExitosamente() {
	
	Pelicula nuevoDrama =new PeliculaDrama("El viaje", 125, 13);

	String esperado =
            "Sinopsis de pelicula de Drama\n" +
            "Titulo: El viaje\n" +
            "Duración en minutos: 125\n" +
            "Edad Minima: 13\n" +
    		"Las peliculas de drama se caracterizan por desarrollar historias complejas, existenciales y   problematicas que afectan al ser humano.";
	
	String obtenido = nuevoDrama.mostrarSinopsis();

    assertEquals(esperado, obtenido);

}

@Test
public void mostrarSinopsisDeUnaPeliculaAccionExitosamente() {
    
	PeliculaAccion accion = new PeliculaAccion("Mad Max", 120, 16);

	String esperado =
            "Sinopsis de pelicula de Accion\n" +
            "Titulo: Mad Max\n" +
            "Duracion en minutos: 120\n" +
            "Edad Minima: 16\n" +
    		"Las peliculas de accion se caracterizan por tener un alto grado de violencia, explosivos impresionantes y heroes que salvan al mundo.";
	
	String obtenido = accion.mostrarSinopsis();

    assertEquals(esperado, obtenido);

}

@Test
public void mostrarSinopsisDeUnaPeliculaComediaExitosamente() {
	
	Pelicula comedia = new PeliculaComedia("La venganza de Angueto", 80, 7);

	 String esperado =
	            "Sinopsis de pelicula de Comedia\n" +
	            "Titulo: La venganza de Angueto\n" +
	            "Duración en minutos: 80\n" +
	            "Edad Minima: 7\n" +
	        	"Las peliculas de comedia se caracterizan por tener situaciones de humor  y diálogos graciosos.";
	
	String obtenido = comedia.mostrarSinopsis();

    assertEquals(esperado, obtenido);

}

@Test
public void mostrarSinopsisDeUnaPeliculaTerrorExitosamente() {
	
	Pelicula nuevoTerror =new PeliculaTerror(" Asphix", 95, 16);

  
	 String esperado =
	            "Sinopsis de pelicula de Terror\n" +
	            "Titulo:  Asphix\n" +
	            "Duración en minutos: 95\n" +
	            "Edad Minima: 16\n" +
	            "Genero que busca provocar miedo físico o psicológico en sus espectadores.  Las películas de terror suelen explorar temas oscuros ";
	
	String obtenido = nuevoTerror.mostrarSinopsis();

    
    assertEquals(esperado, obtenido);

}


}
