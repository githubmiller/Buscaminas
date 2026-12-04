package modelo;

/**
 * Clase abstracta que representa un elemento general del juego. Define
 * características y comportamientos comunes que pueden ser heredados por otras
 * clases.
 */
public abstract class ElementoJuego implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	protected String nombre;

	public ElementoJuego(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	/** Muestra la información específica del elemento del juego. */
	public abstract void mostrarInformacion();
}