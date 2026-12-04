package pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import modelo.Tablero;
import excepciones.CasillaYaDescubiertaException;

/**
 * Pruebas unitarias de la clase Tablero. Verifica la colocación de minas y el
 * manejo de casillas que ya fueron descubiertas.
 */
public class TableroTest {

	@Test
	public void tableroColocaDiezMinas() {

		Tablero tablero = new Tablero();

		tablero.colocarMinas();

		int contador = 0;

		for (int fila = 0; fila < 10; fila++) {
			for (int columna = 0; columna < 10; columna++) {

				if (tablero.obtenerCasilla(fila, columna).isTieneMina()) {
					contador++;
				}
			}
		}

		assertEquals(10, contador);
	}

	@Test
	public void descubrirCasillaDosVecesLanzaExcepcion() {

		Tablero tablero = new Tablero();

		assertDoesNotThrow(() -> tablero.descubrirCasilla(0, 0));

		assertThrows(CasillaYaDescubiertaException.class, () -> tablero.descubrirCasilla(0, 0));
	}

	@Test
	public void casillaMarcadaNoPuedeDescubrirse() throws CasillaYaDescubiertaException {

		Tablero tablero = new Tablero();

		tablero.alternarBandera(0, 0);

		tablero.descubrirCasilla(0, 0);

		assertFalse(tablero.obtenerCasilla(0, 0).isDescubierta());
	}

	@Test
	public void colocarMinasDosVecesMantieneDiezMinas() {

		Tablero tablero = new Tablero();

		tablero.colocarMinas();
		tablero.colocarMinas();

		int contador = 0;

		for (int fila = 0; fila < 10; fila++) {
			for (int columna = 0; columna < 10; columna++) {

				if (tablero.obtenerCasilla(fila, columna).isTieneMina()) {
					contador++;
				}
			}
		}

		assertEquals(10, contador);
	}
}