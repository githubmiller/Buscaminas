# Buscaminas

## 1. Descripción del proyecto

Proyecto desarrollado en Java para la asignatura de Programación Orientada a Objetos de la Universidad Politécnica Salesiana.

Consiste en una versión del juego Buscaminas ejecutada en consola, utilizando un tablero de 10 filas por 10 columnas y 10 minas colocadas aleatoriamente.

El objetivo es descubrir todas las casillas que no contienen minas, evitando seleccionar aquellas que sí las contienen.

## 2. Requisitos del sistema

- Java JDK 25.
- Eclipse IDE para Java Developers.
- Git para gestionar el código fuente.
- JUnit 5 para ejecutar las pruebas unitarias.

## 3. Instalación y configuración

1. Descargar o clonar el repositorio desde GitHub:

   https://github.com/githubmiller/Buscaminas

2. Abrir Eclipse IDE.
3. Seleccionar **File → Import**.
4. Elegir **General → Existing Projects into Workspace**.
5. Seleccionar la carpeta del proyecto Buscaminas.
6. Finalizar la importación.
7. Verificar que el proyecto esté configurado con Java 25.
8. Comprobar que JUnit 5 esté disponible en el Build Path para ejecutar las pruebas.

## 4. Ejecución del juego

1. En Eclipse, localizar el paquete `controlador`.
2. Abrir la clase `Main.java`.
3. Ejecutar el programa mediante **Run As → Java Application**.
4. El tablero aparecerá en la consola y solicitará una coordenada.

## 5. Instrucciones de uso

El tablero utiliza letras de la A a la J para identificar las filas y números del 1 al 10 para identificar las columnas.

### Descubrir una casilla

Introducir la coordenada correspondiente.

Ejemplo:

```text
A5
```

### Marcar una bandera

Introducir la letra M seguida de la coordenada.

Ejemplo:

```text
MA5
```

Para retirar una bandera, introducir nuevamente la misma coordenada con el prefijo M.

Una casilla marcada no puede descubrirse hasta retirar su bandera.

### Guardar una partida

Escribir:

```text
GUARDAR
```

El estado actual del tablero se almacena en el archivo `partida.dat`.

### Recuperar una partida

Escribir:

```text
CARGAR
```

El juego recupera el último estado guardado.

## 6. Reglas del juego

- El tablero contiene 10 minas distribuidas aleatoriamente.
- Cada casilla segura muestra la cantidad de minas adyacentes, incluyendo diagonales.
- Cuando se descubre una casilla vacía sin minas adyacentes, se revelan automáticamente las casillas vacías cercanas.
- El jugador pierde si descubre una mina.
- El jugador gana cuando descubre todas las casillas que no contienen minas.
- El tablero se muestra después de cada acción.

## 7. Ejemplo de ejecución

Ejemplo de una secuencia de interacción en consola:

```text
Ingrese una coordenada (ejemplo E5): MA5

Bandera actualizada.

Ingrese una coordenada (ejemplo E5): A5

Retire la bandera antes de descubrir esta casilla.

Ingrese una coordenada (ejemplo E5): GUARDAR

Partida guardada correctamente.

Ingrese una coordenada (ejemplo E5): CARGAR

Partida recuperada correctamente.
```

## 8. Estructura del proyecto

El proyecto se encuentra organizado en los siguientes paquetes:

```text
Buscaminas
│
└── src
    ├── modelo
    │   ├── Casilla.java
    │   ├── Tablero.java
    │   ├── ElementoJuego.java
    │   └── PruebaCasilla.java
    │
    ├── vista
    │   └── VistaConsola.java
    │
    ├── controlador
    │   ├── ControladorJuego.java
    │   └── Main.java
    │
    ├── excepciones
    │   └── CasillaYaDescubiertaException.java
    │
    ├── persistencia
    │   └── GestorPartida.java
    │
    └── pruebas
        ├── CasillaTest.java
        ├── TableroTest.java
        └── GestorPartidaTest.java
```

## 9. Programación orientada a objetos

Durante el desarrollo se aplicaron los siguientes conceptos:

### Encapsulamiento

Los atributos de las clases se mantienen privados cuando corresponde y se utilizan métodos de acceso y modificación para controlar su utilización.

### Herencia

Se implementó la clase abstracta `ElementoJuego`, de la cual hereda la clase `Casilla`.

### Polimorfismo

La clase `Casilla` implementa el método abstracto `mostrarInformacion()` definido en `ElementoJuego`, permitiendo utilizar referencias de la clase base para trabajar con objetos derivados.

### Modelo-Vista-Controlador (MVC)

El proyecto separa sus responsabilidades en tres componentes:

- **Modelo:** contiene `Casilla`, `Tablero` y `ElementoJuego`.
- **Vista:** contiene `VistaConsola`, encargada de mostrar el tablero.
- **Controlador:** contiene `ControladorJuego`, encargado de gestionar las acciones del usuario y coordinar el modelo con la vista.

## 10. Manejo de excepciones

Se incorporaron mecanismos para controlar situaciones incorrectas durante la ejecución:

- `InputMismatchException`: controla entradas de columna que no corresponden a un valor numérico.
- `ArrayIndexOutOfBoundsException`: contempla accesos fuera de los límites de la matriz.
- `CasillaYaDescubiertaException`: excepción personalizada que se produce cuando se intenta descubrir una casilla que ya fue descubierta.
- `IOException`: controla errores durante las operaciones de lectura y escritura de archivos.
- `ClassNotFoundException`: controla errores relacionados con la recuperación de objetos serializados.

## 11. Persistencia de partidas

La clase `GestorPartida` administra el almacenamiento y recuperación del estado del tablero mediante serialización de objetos Java.

Se utilizan:

- `ObjectOutputStream` para guardar la partida.
- `ObjectInputStream` para recuperar la partida.
- `try-with-resources` para garantizar el cierre adecuado de los flujos de archivos.

El archivo utilizado para almacenar la partida es `partida.dat`.

## 12. Pruebas unitarias y TDD

Se utilizó JUnit 5 para verificar el funcionamiento de las clases principales.

Las pruebas incluyen:

- Inicialización de casillas.
- Funcionamiento de las banderas.
- Colocación de diez minas.
- Control de casillas descubiertas.
- Protección de casillas marcadas.
- Ejecución repetida del método de colocación de minas.
- Guardado y recuperación de partidas.
- Manejo de archivos inexistentes.

También se aplicó el ciclo TDD (Red-Green-Refactor) para corregir el método `colocarMinas()`.

Primero se creó una prueba que verificaba que ejecutar dos veces el método no aumentara la cantidad de minas. La prueba falló inicialmente. Después se corrigió el método para contar las minas existentes antes de colocar nuevas y se ejecutaron nuevamente las pruebas.

### Resultado de las pruebas

```text
Runs: 9
Errors: 0
Failures: 0
```

Las nueve pruebas unitarias se ejecutaron correctamente en Eclipse.

## 13. Criterios de código limpio

Se aplicó el principio KISS (Keep It Simple) para mantener métodos sencillos y responsabilidades claramente delimitadas.

También se realizaron mejoras en el manejo de archivos mediante `try-with-resources` y en la colocación de minas para evitar agregar minas adicionales cuando el método se ejecuta nuevamente.

## 14. Repositorio GitHub

El código fuente y la documentación del proyecto se encuentran disponibles en:

https://github.com/githubmiller/Buscaminas

El repositorio contiene las clases Java, los paquetes del proyecto, las pruebas unitarias y este archivo README con las instrucciones de instalación y ejecución.