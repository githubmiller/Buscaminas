package persistencia;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

import modelo.Tablero;

public class GestorPartida {

	public static void guardar(Tablero tablero, String archivo) throws IOException {

		try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))) {

			salida.writeObject(tablero);
		}
	}

	public static Tablero cargar(String archivo) throws IOException, ClassNotFoundException {

		try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

			return (Tablero) entrada.readObject();
		}
	}
}