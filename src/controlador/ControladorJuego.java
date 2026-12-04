
package controlador;

import excepciones.CasillaYaDescubiertaException;
import modelo.Tablero;
import vista.VistaConsola;
import java.util.Scanner;
import persistencia.GestorPartida;
import java.io.IOException;

public class ControladorJuego {
	private Scanner teclado = new Scanner(System.in);
	private Tablero tablero;
	private VistaConsola vista;
	private boolean jugando;

	public ControladorJuego() {

		tablero = new Tablero();
		vista = new VistaConsola();

	}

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
		if (!coordenada.matches("[A-Ja-j](10|[1-9])")) {
			System.out.println("Coordenada incorrecta. Intente nuevamente.");
			return;
		}
		int fila = coordenada.toUpperCase().charAt(0) - 'A';
		int columna = Integer.parseInt(coordenada.substring(1)) - 1;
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
			if (tablero.obtenerCasilla(fila, columna).getMinasAdyacentes() == 0) {

				tablero.descubrirCasillasVacias(fila, columna);

			}

		} catch (CasillaYaDescubiertaException e) {

			System.out.println(e.getMessage());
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
