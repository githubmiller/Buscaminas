package persistencia;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

import modelo.Tablero;

public class GestorPartida {

    public static void guardar(Tablero tablero, String archivo)
            throws IOException {

        ObjectOutputStream salida =
                new ObjectOutputStream(new FileOutputStream(archivo));

        salida.writeObject(tablero);
        salida.close();
    }

    public static Tablero cargar(String archivo)
            throws IOException, ClassNotFoundException {

        ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(archivo));

        Tablero tablero = (Tablero) entrada.readObject();
        entrada.close();

        return tablero;
    }
}