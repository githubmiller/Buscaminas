# Buscaminas

## 1. Descripción del proyecto

Proyecto desarrollado en Java para la asignatura de Programación Orientada a Objetos de la Universidad Politécnica Salesiana.

Consiste en una versión del juego Buscaminas ejecutada en consola, utilizando un tablero de 10 filas por 10 columnas y 10 minas colocadas aleatoriamente.

El objetivo es descubrir todas las casillas que no contienen minas, evitando seleccionar aquellas que sí las contienen.

## 2. Requisitos del sistema

- Java JDK 25.
- Eclipse IDE para Java Developers.
- Git para gestionar el código fuente.

## 3. Instalación y configuración

1. Descargar o clonar el repositorio desde GitHub:

   https://github.com/githubmiller/Buscaminas

2. Abrir Eclipse IDE.
3. Seleccionar File → Import.
4. Elegir General → Existing Projects into Workspace.
5. Seleccionar la carpeta del proyecto Buscaminas.
6. Finalizar la importación.
7. Verificar que el proyecto esté configurado con Java 25.

## 4. Ejecución del juego

1. En Eclipse, localizar el paquete controlador.
2. Abrir la clase Main.java.
3. Ejecutar el programa mediante Run As → Java Application.
4. El tablero aparecerá en la consola y solicitará una coordenada.

## 5. Instrucciones de uso

El tablero utiliza letras de la A a la J para identificar las filas y números del 1 al 10 para identificar las columnas.

### Descubrir una casilla

Introducir la coordenada correspondiente.

Ejemplo:

A5

### Marcar una bandera

Introducir la letra M seguida de la coordenada.

Ejemplo:

MA5

Para retirar una bandera, introducir nuevamente la misma coordenada con el prefijo M.

### Guardar una partida

Escribir:

GUARDAR

El estado actual del tablero se almacena en el archivo partida.dat.

### Recuperar una partida

Escribir:

CARGAR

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
¡Casilla segura! Puedes continuar.

Ingrese una coordenada (ejemplo E5): GUARDAR
Partida guardada correctamente.

Ingrese una coordenada (ejemplo E5): CARGAR
Partida recuperada correctamente.
