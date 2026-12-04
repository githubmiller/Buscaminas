package modelo;

public class Casilla implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private boolean tieneMina;
	private boolean descubierta;
	private int minasAdyacentes;
	private boolean marcada;

	public Casilla() {
		tieneMina = false;
		descubierta = false;
		minasAdyacentes = 0;
		marcada = false;
	}

	public boolean isTieneMina() {
		return tieneMina;
	}

	public void setTieneMina(boolean tieneMina) {
		this.tieneMina = tieneMina;
	}

	public boolean isDescubierta() {
		return descubierta;
	}

	public void setDescubierta(boolean descubierta) {
		this.descubierta = descubierta;
	}

	public int getMinasAdyacentes() {
		return minasAdyacentes;
	}

	public void setMinasAdyacentes(int minasAdyacentes) {
		this.minasAdyacentes = minasAdyacentes;
	}

	public boolean isMarcada() {
		return marcada;
	}

	public void setMarcada(boolean marcada) {
		this.marcada = marcada;
	}

}
