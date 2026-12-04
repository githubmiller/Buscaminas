package modelo;

import excepciones.CasillaYaDescubiertaException;
import java.util.Random;

public class Tablero implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Random random = new Random();
	private Casilla[][] casillas;
	private static final int TOTAL_MINAS = 10;

	public Tablero() {

		casillas = new Casilla[10][10];

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				casillas[fila][columna] = new Casilla();

			}

		}
	}

	public void descubrirCasillasVacias(int fila, int columna) {

		for (int f = fila - 1; f <= fila + 1; f++) {

			for (int c = columna - 1; c <= columna + 1; c++) {

				if (f >= 0 && f < 10 && c >= 0 && c < 10) {

					Casilla casilla = casillas[f][c];

					if (!casilla.isDescubierta() && !casilla.isTieneMina() && !casilla.isMarcada()) {

						casilla.setDescubierta(true);

						if (casilla.getMinasAdyacentes() == 0) {
							descubrirCasillasVacias(f, c);
						}
					}
				}
			}
		}
	}

	public Casilla obtenerCasilla(int fila, int columna) {
		return casillas[fila][columna];
	}

	public void colocarMinas() {

		int minasColocadas = 0;

		while (minasColocadas < TOTAL_MINAS) {

			int fila = random.nextInt(10);
			int columna = random.nextInt(10);

			if (!casillas[fila][columna].isTieneMina()) {

				casillas[fila][columna].setTieneMina(true);

				minasColocadas++;

			}
		}
	}

	public void calcularMinasAdyacentes() {

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				int contador = 0;

				for (int f = fila - 1; f <= fila + 1; f++) {

					for (int c = columna - 1; c <= columna + 1; c++) {

						if (f >= 0 && f < 10 && c >= 0 && c < 10) {

							if (casillas[f][c].isTieneMina()) {
								contador++;
							}

						}

					}

				}

				if (casillas[fila][columna].isTieneMina()) {
					contador = 0;
				}

				casillas[fila][columna].setMinasAdyacentes(contador);

			}

		}
	}

	public void descubrirCasilla(int fila, int columna) throws CasillaYaDescubiertaException {

		if (casillas[fila][columna].isDescubierta()) {
			throw new CasillaYaDescubiertaException("Esta casilla ya fue descubierta.");
		}
		if (casillas[fila][columna].isMarcada()) {
			return;
		}
		casillas[fila][columna].setDescubierta(true);
	}

	public void alternarBandera(int fila, int columna) {

		Casilla casilla = casillas[fila][columna];

		if (!casilla.isDescubierta()) {

			casilla.setMarcada(!casilla.isMarcada());

		}
	}

	public boolean hayVictoria() {
		for (int fila = 0; fila < 10; fila++) {
			for (int columna = 0; columna < 10; columna++) {

				Casilla casilla = casillas[fila][columna];

				if (!casilla.isTieneMina() && !casilla.isDescubierta()) {
					return false;
				}
			}
		}

		return true;
	}

}
