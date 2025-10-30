package ar.edu.unlam.test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import ar.edu.unlam.dominioSalaCine.*;

public class AsientoTest {
	SalaCine sala1;
	Asiento asiento;

	@Before

	public void setup() {
		this.sala1 = new SalaCine(2, 3);
		asiento = new Asiento();
	}

	@Test
	public void ObtenerEstadoLibrePorDefectoAlCrearUnAsiento() {

		boolean esperado = false;
		boolean obtenido = asiento.estaOcupado();
		String nombreCompradorEsperado = "";
		String nombreCompradorObtenido = asiento.getNombreComprador();
		assertEquals(esperado, obtenido);
		assertEquals(nombreCompradorEsperado, nombreCompradorObtenido);

	}

	@Test
	public void lograrOcuparUnAsientoConExito() {

		asiento.ocupar("Osvaldo Marmolino");

		boolean resultadoEsperado = true;
		boolean resultadoObtenido = asiento.estaOcupado();

		assertEquals(resultadoEsperado, resultadoObtenido);

		String compradorEsperado = "Osvaldo Marmolino";
		String compradorObtenido = asiento.getNombreComprador();

		assertEquals(compradorEsperado, compradorObtenido);

	}

}
