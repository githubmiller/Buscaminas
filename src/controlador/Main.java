package controlador;

/**
 * Punto de entrada de la aplicación Buscaminas. Crea el controlador e inicia el
 * juego.
 */
public class Main {
	/**
	 * Método principal que ejecuta la aplicación.
	 *
	 * @param args argumentos recibidos desde la línea de comandos.
	 */
	public static void main(String[] args) {

		ControladorJuego juego = new ControladorJuego();

		juego.iniciarJuego();

	}
}