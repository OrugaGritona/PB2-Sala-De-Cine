package ar.edu.unlam.test;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import ar.edu.unlam.dominioSalaCine.*;
import ar.edu.unlam.excepcionesSalaCine.*;

public class SalaCineTest {

    private Pelicula[] peliculas = new Pelicula[4];
    private SalaCine sala1;

    @Before
    public void setup() {
        peliculas[0] = new PeliculaAccion("Piratas del Caribe 1", 200, 14);
        peliculas[1] = new PeliculaAccion("Mision Imposible", 150, 13);
        peliculas[2] = new PeliculaAccion("John Wick 4", 169, 16);
        peliculas[3] = new PeliculaAccion("Top Gun: Maverick", 130, 13);
        sala1 = new SalaCine(2, 3);
    }

    @Test
    public void crearSalaOk() {
        sala1.cambiarPelicula(peliculas[0]);
        assertEquals(6, sala1.getTotalAsientos());
        assertEquals(peliculas[0], sala1.getPeliculaActual());
    }

    @Test
    public void venderBoletoExitoso() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        boolean venta1 = sala1.venderBoleto("A", 1, 14, "Carmelo Spadone");
        boolean venta2 = sala1.venderBoleto("A", 2, 16, "Socrates Perez");
        assertTrue(venta1);
        assertTrue(venta2);
    }

    @Test
    public void venderBoletoYaVendidoObtengoResultadoNegativo() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        boolean venta1 = sala1.venderBoleto("A", 1, 18, "Carmelo Spadone");
        boolean venta2 = sala1.venderBoleto("A", 1, 18, "Socrates Perez");
        assertTrue(venta1);
        assertFalse(venta2);
    }

    @Test
    public void venderBoletoParaButacaNoValidaGeneraResultadoNegativo() throws Exception {
        sala1.cambiarPelicula(peliculas[2]);
        boolean venta1 = sala1.venderBoleto("F", 1, 18, "Carmelo Spadone");
        boolean venta2 = sala1.venderBoleto("B", -1, 18, "Socrates Perez");
        assertFalse(venta1);
        assertFalse(venta2);
    }

    @Test
    public void venderBoletoNoExitosoPorqueEdadMinimaNoCumplida() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        boolean venta1 = sala1.venderBoleto("A", 1, 12, "Carmelo Spadone");
        boolean venta2 = sala1.venderBoleto("A", 1, -5, "Socrates Perez");
        assertFalse(venta1);
        assertFalse(venta2);
    }

    @Test
    public void obtenerTotalAsientosTest() {
        assertEquals(6, sala1.getTotalAsientos());
    }

    @Test
    public void contarAsientosOcupadosTest() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        sala1.venderBoleto("A", 1, 18, "Carmelo Spadone");
        sala1.venderBoleto("A", 2, 18, "Socrates Perez");
        sala1.venderBoleto("B", 2, 18, "Nuria Chimino");
        assertEquals(3, sala1.contarAsientosOcupados());
    }

    @Test
    public void liberarAsientoVendido() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        sala1.venderBoleto("A", 1, 18, "Carmelo Spadone");
        sala1.venderBoleto("A", 2, 18, "Socrates Perez");
        sala1.venderBoleto("B", 2, 18, "Nuria Chimino");
        assertEquals(3, sala1.contarAsientosOcupados());
        assertTrue(sala1.liberarAsiento("A", 1));
        assertEquals(2, sala1.contarAsientosOcupados());
        sala1.venderBoleto("A", 1, 18, "Osvaldo Marmolino");
        assertEquals(3, sala1.contarAsientosOcupados());
    }

    @Test
    public void liberarAsientoVendidoFueraDeRangoTest() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        sala1.venderBoleto("A", 1, 18, "Carmelo Spadone");
        assertFalse(sala1.liberarAsiento("F", 10));
        assertFalse(sala1.liberarAsiento("Z", -1));
    }
@Test
    public void hayEspacioParaTresPersonas() {
        // Ocupar solo una butaca aislada, dejando 3 libres contiguas en la fila A
        sala1.ocuparButaca("B", 2, "Dionisio Bombolo");

        //  A0, A1 y B0 están libres => hay 3 seguidas (A0, A1, B0 o toda fila B)
        assertTrue(sala1.hayEspacioPara(3));
    }

@Test
public void hayEspacioParaTresPersonasDaResultadoNegativo() {
    // Ocupamos toda la fila A y parte de la B
    sala1.ocuparButaca("A", 0, "Carmelo Spadone");
    sala1.ocuparButaca("A", 1, "Dionisio Bombolo");
    sala1.ocuparButaca("A", 2, "Heradio Kirikocho");
    sala1.ocuparButaca("B", 1, "Nuria Chimino");

    boolean hayEspacio = sala1.hayEspacioPara(3);

    assertFalse( hayEspacio);
}



    @Test
    public void noHayEspacioParaTresPersonas() {
        sala1.ocuparButaca("A", 0, "Carmelo Spadone");
        sala1.ocuparButaca("A", 1, "Dionisio Bombolo");
        sala1.ocuparButaca("A", 2, "Heradio Kirikocho");
        sala1.ocuparButaca("B", 1, "Nuria Chimino");
        assertFalse(sala1.hayEspacioPara(3));
    }

    @Test
    public void intentarOcuparButacaFueraDeRangoGeneraResultadoNegativo() {
        assertFalse(sala1.ocuparButaca("Z", 0, "Nino Spizzicuzzi"));
    }

    @Test
    public void intentarOcuparButacaYaOcupadaGeneraResultadoNegativo() {
        sala1.ocuparButaca("A", 1, "Sabina Sury");
        assertFalse(sala1.ocuparButaca("A", 1, "Carmelo Spadone"));
    }

    @Test
    public void buscarEspacioParaCeroPersonasGeneraResultadoNegativo() {
        assertFalse(sala1.hayEspacioPara(0));
    }

    @Test
    public void buscarButacasContiguasNegativasGeneraResultadoNegativo() {
        assertFalse(sala1.hayEspacioPara(-2));
    }

    @Test
    public void obtenerElTituloDeLaPeliculaExitosamente() {
        sala1.cambiarPelicula(peliculas[3]);
        assertEquals("Top Gun: Maverick", sala1.getTitulo());
    }

    @Test
    public void venderBoletoSinPeliculaAsignadaGeneraResultadoNegativo() throws Exception {
        assertFalse(sala1.venderBoleto("A", 1, 18, "Dionisio Bombolo"));
    }

    @Test
    public void venderBoletoConNombreCompradorVacioGeneraResultadoNegativo() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        assertFalse(sala1.venderBoleto("A", 1, 18, ""));
    }

    @Test
    public void verificarEstadoDeButacaNoValidaGeneraResultadoNegativo() {
        assertFalse(sala1.estaOcupada("Z", 2));
    }

    @Test
    public void liberarTodosLosAsientosDeLaSala() throws Exception {
        sala1.cambiarPelicula(peliculas[0]);
        sala1.venderBoleto("A", 1, 18, "Carmelo Spadone");
        sala1.venderBoleto("A", 2, 18, "Socrates Perez");
        sala1.venderBoleto("B", 2, 18, "Nuria Chimino");
        assertEquals(3, sala1.contarAsientosOcupados());
        sala1.liberarTodosLosAsientos();
        assertEquals(0, sala1.contarAsientosOcupados());
    }
}
