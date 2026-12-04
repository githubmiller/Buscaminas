
package controlador;

import java.util.InputMismatchException;
import excepciones.CasillaYaDescubiertaException;
import modelo.Tablero;
import vista.VistaConsola;
import java.util.Scanner;
import persistencia.GestorPartida;
import java.io.IOException;

/**
 * Controla el flujo del juego y la interacción con el usuario. Coordina el
 * modelo Tablero y la vista VistaConsola, aplicando el patrón
 * Modelo-Vista-Controlador (MVC).
 */
public class ControladorJuego {
	private Scanner teclado = new Scanner(System.in);
	private Tablero tablero;
	private VistaConsola vista;
	private boolean jugando;

	public ControladorJuego() {

		tablero = new Tablero();
		vista = new VistaConsola();

	}

	/** Inicializa el tablero y ejecuta el ciclo principal del juego. */
	public void iniciarJuego() {

		tablero.colocarMinas();
		tablero.calcularMinasAdyacentes();
		jugando = true;
		while (jugando) {

			vista.mostrarTablero(tablero);

			leerCoordenada();

		}
		System.out.println("Partida finalizada.");
	}

	/**
	 * Lee y valida las coordenadas ingresadas por el usuario. Gestiona el
	 * descubrimiento de casillas, las banderas, las excepciones y las operaciones
	 * de guardar y cargar partidas.
	 */
	public void leerCoordenada() {

		System.out.print("Ingrese una coordenada (ejemplo E5): ");

		String coordenada = teclado.nextLine();
		if (coordenada.equalsIgnoreCase("GUARDAR")) {
			try {
				GestorPartida.guardar(tablero, "partida.dat");
				System.out.println("Partida guardada correctamente.");
			} catch (IOException e) {
				System.out.println("Error al guardar la partida: " + e.getMessage());
			}
			return;
		}

		if (coordenada.equalsIgnoreCase("CARGAR")) {
			try {
				tablero = GestorPartida.cargar("partida.dat");
				System.out.println("Partida recuperada correctamente.");
			} catch (IOException | ClassNotFoundException e) {
				System.out.println("Error al recuperar la partida: " + e.getMessage());
			}
			return;
		}
		boolean marcar = false;

		if (coordenada.toUpperCase().startsWith("M")) {
			marcar = true;
			coordenada = coordenada.substring(1);
		}
		int fila;
		int columna;

		try {
			if (coordenada.length() < 2 || !coordenada.substring(0, 1).matches("[A-Ja-j]")) {

				System.out.println("Coordenada incorrecta. Intente nuevamente.");
				return;
			}

			fila = coordenada.toUpperCase().charAt(0) - 'A';

			Scanner lectorColumna = new Scanner(coordenada.substring(1));

			int numeroColumna = lectorColumna.nextInt();

			if (lectorColumna.hasNext() || numeroColumna < 1 || numeroColumna > 10) {
				System.out.println("Coordenada incorrecta. Intente nuevamente.");
				lectorColumna.close();
				return;
			}

			columna = numeroColumna - 1;
			lectorColumna.close();

		} catch (InputMismatchException e) {
			System.out.println("La columna debe ser un número. Intente nuevamente.");
			return;
		}
		if (marcar) {
			tablero.alternarBandera(fila, columna);
			System.out.println("Bandera actualizada.");
			return;
		}
		if (tablero.obtenerCasilla(fila, columna).isMarcada()) {
			System.out.println("Retire la bandera antes de descubrir esta casilla.");
			return;
		}
		try {

			tablero.descubrirCasilla(fila, columna);
			if (!tablero.obtenerCasilla(fila, columna).isTieneMina()
					&& tablero.obtenerCasilla(fila, columna).getMinasAdyacentes() == 0) {

				tablero.descubrirCasillasVacias(fila, columna);

			}

		} catch (CasillaYaDescubiertaException e) {

			System.out.println(e.getMessage());
			return;

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Coordenada fuera de los límites del tablero.");
			return;
		}
		if (tablero.obtenerCasilla(fila, columna).isTieneMina()) {

			System.out.println("¡BOOM! Has encontrado una mina.");
			System.out.println("FIN DEL JUEGO");

			jugando = false;

		} else {

			System.out.println("¡Casilla segura! Puedes continuar.");
			if (tablero.hayVictoria()) {
				System.out.println("¡FELICIDADES! HAS GANADO.");
				jugando = false;
			}
		}
		System.out.println("Coordenada ingresada: " + coordenada);
		System.out.println("Fila: " + fila);
		System.out.println("Columna: " + columna);
	}

}
