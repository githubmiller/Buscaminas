
package vista;

import modelo.Tablero;
import modelo.Casilla;

/**
 * Se encarga de mostrar el tablero de Buscaminas y su estado actual en la
 * consola. No contiene la lógica del juego.
 */
public class VistaConsola {
	/**
	 * Representa visualmente el tablero, mostrando las casillas descubiertas, las
	 * banderas y las casillas ocultas.
	 * @param tablero El objeto Tablero que contiene el estado del juego.
	 */
	public void mostrarTablero(Tablero tablero) {

		// Encabezado de las columnas
		System.out.print("    ");

		for (int columna = 1; columna <= 10; columna++) {
			System.out.printf("%3d", columna);
		}

		System.out.println();

		// Letras de las filas
		String letras = "ABCDEFGHIJ";

		for (int fila = 0; fila < 10; fila++) {

			System.out.print(letras.charAt(fila) + "   ");

			for (int columna = 0; columna < 10; columna++) {

				Casilla casilla = tablero.obtenerCasilla(fila, columna);

				if (casilla.isDescubierta()) {

					if (casilla.isTieneMina()) {
						System.out.print(" X ");
					} else {
						System.out.printf("%2d ", casilla.getMinasAdyacentes());
					}

				} else if (casilla.isMarcada()) {

					System.out.print(" F ");

				} else {

					System.out.print(" - ");

				}
			}

			System.out.println();
		}
	}
}
