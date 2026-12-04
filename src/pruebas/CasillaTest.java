package pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import modelo.Casilla;

/**
 * Pruebas unitarias de la clase Casilla. Verifica su estado inicial y el
 * funcionamiento de las banderas.
 */
public class CasillaTest {

	@Test
	public void casillaSeCreaSinMina() {

		Casilla casilla = new Casilla();

		assertFalse(casilla.isTieneMina());
		assertFalse(casilla.isDescubierta());
		assertFalse(casilla.isMarcada());
		assertEquals(0, casilla.getMinasAdyacentes());
	}

	@Test
	public void casillaPuedeMarcarse() {

		Casilla casilla = new Casilla();

		casilla.setMarcada(true);

		assertTrue(casilla.isMarcada());
	}
}