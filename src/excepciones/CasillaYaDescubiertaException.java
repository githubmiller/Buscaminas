package excepciones;

/**
 * Excepción personalizada que se produce cuando se intenta descubrir una
 * casilla que ya fue descubierta.
 */
public class CasillaYaDescubiertaException extends Exception {
	private static final long serialVersionUID = 1L;

	public CasillaYaDescubiertaException(String mensaje) {
		super(mensaje);
	}

}