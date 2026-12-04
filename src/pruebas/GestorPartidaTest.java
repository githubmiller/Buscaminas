package pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import modelo.Tablero;
import persistencia.GestorPartida;

/**
 * Gestiona el almacenamiento y recuperación de partidas mediante serialización
 * de objetos.
 *
 * Aplica KISS: utiliza métodos sencillos y try-with-resources para simplificar
 * el manejo de archivos.
 */
public class GestorPartidaTest {

	@TempDir
	Path carpetaTemporal;

	@Test
	public void guardarYRecuperarPartida() throws Exception {

		Tablero tablero = new Tablero();

		tablero.descubrirCasilla(0, 0);

		Path archivo = carpetaTemporal.resolve("partida.dat");

		GestorPartida.guardar(tablero, archivo.toString());

		Tablero recuperado = GestorPartida.cargar(archivo.toString());

		assertTrue(recuperado.obtenerCasilla(0, 0).isDescubierta());
	}

	@Test
	public void recuperarArchivoInexistente() {

		Path archivo = carpetaTemporal.resolve("inexistente.dat");

		assertThrows(IOException.class, () -> GestorPartida.cargar(archivo.toString()));
	}
}