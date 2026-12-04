package modelo;

/**
 * Representa una casilla individual del tablero de Buscaminas. Almacena su
 * estado, si contiene una mina y la cantidad de minas adyacentes.
 *
 * Hereda de ElementoJuego e implementa Serializable para permitir guardar y
 * recuperar partidas.
 */
public class Casilla extends ElementoJuego implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private boolean tieneMina;
	private boolean descubierta;
	private int minasAdyacentes;
	private boolean marcada;

	public Casilla() {
		super("Casilla");
		tieneMina = false;
		descubierta = false;
		minasAdyacentes = 0;
		marcada = false;
	}

	/** Indica si la casilla contiene una mina. */
	public boolean isTieneMina() {
		return tieneMina;
	}

	public void setTieneMina(boolean tieneMina) {
		this.tieneMina = tieneMina;
	}

	/** Indica si la casilla ya fue descubierta. */
	public boolean isDescubierta() {
		return descubierta;
	}

	public void setDescubierta(boolean descubierta) {
		this.descubierta = descubierta;
	}

	/** Devuelve la cantidad de minas adyacentes. */
	public int getMinasAdyacentes() {
		return minasAdyacentes;
	}

	public void setMinasAdyacentes(int minasAdyacentes) {
		this.minasAdyacentes = minasAdyacentes;
	}

	/** Indica si la casilla está marcada con una bandera. */
	public boolean isMarcada() {
		return marcada;
	}

	public void setMarcada(boolean marcada) {
		this.marcada = marcada;
	}

	@Override
	public void mostrarInformacion() {
		System.out.println("Elemento: " + nombre);
		System.out.println("Tiene mina: " + tieneMina);
		System.out.println("Descubierta: " + descubierta);
	}

}
