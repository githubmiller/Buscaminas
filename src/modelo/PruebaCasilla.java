
package modelo;

import excepciones.CasillaYaDescubiertaException;
import vista.VistaConsola;

/**
 * Clase utilizada para realizar pruebas manuales del funcionamiento del tablero
 * y sus casillas.
 */
public class PruebaCasilla {
	/**
	 * Ejecuta una prueba manual de creación del tablero, colocación de minas y
	 * descubrimiento de casillas.
	 *
	 * @param args argumentos recibidos desde la línea de comandos.
	 * @throws CasillaYaDescubiertaException si se intenta descubrir una casilla que
	 *                                       ya fue descubierta.
	 */
	public static void main(String[] args) throws CasillaYaDescubiertaException {
		ElementoJuego elemento = new Casilla();

		System.out.println("PRUEBA DE HERENCIA Y POLIMORFISMO");
		elemento.mostrarInformacion();
		// 1. Crear el tablero
		Tablero tablero = new Tablero();

		// 2. Colocar las 10 minas aleatoriamente
		tablero.colocarMinas();

		// 3. Calcular las minas adyacentes
		tablero.calcularMinasAdyacentes();

		// 4. Descubrir una casilla de prueba
		tablero.descubrirCasilla(0, 0);

		tablero.descubrirCasilla(4, 4);
		tablero.descubrirCasilla(7, 2);
		tablero.descubrirCasilla(9, 9);

		// 5. Comprobar si la casilla fue descubierta
		Casilla casillaPrueba = tablero.obtenerCasilla(0, 0);

		System.out.println("CASILLA DE PRUEBA");
		System.out.println("------------------------");
		System.out.println("¿Tiene mina?: " + casillaPrueba.isTieneMina());
		System.out.println("¿Esta descubierta?: " + casillaPrueba.isDescubierta());
		System.out.println("Minas adyacentes: " + casillaPrueba.getMinasAdyacentes());

		// 6. Contar las minas colocadas
		int contador = 0;

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				if (tablero.obtenerCasilla(fila, columna).isTieneMina()) {
					contador++;
				}

			}
		}

		System.out.println();
		System.out.println("Minas colocadas: " + contador);

		// 7. Mostrar la distribución del tablero
		System.out.println();
		System.out.println("DISTRIBUCION DEL TABLERO");
		System.out.println("------------------------");

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				Casilla casillaActual = tablero.obtenerCasilla(fila, columna);

				if (casillaActual.isTieneMina()) {
					System.out.print("X ");
				} else {
					System.out.print(casillaActual.getMinasAdyacentes() + " ");
				}

			}

			System.out.println();
		}

		// Crear la vista
		VistaConsola vista = new VistaConsola();

		// Mostrar el tablero
		System.out.println();
		System.out.println("TABLERO DE BUSCAMINAS");
		vista.mostrarTablero(tablero);

	}
}
