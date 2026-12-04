# Buscaminas

Proyecto desarrollado en Java para la asignatura de Programación Orientada a Objetos.

## Descripción
Juego de Buscaminas en consola con un tablero de 10x10 y 10 minas aleatorias.

## Funcionalidades
- Descubrir casillas mediante coordenadas A1-J10.
- Mostrar las minas adyacentes.
- Revelar automáticamente casillas vacías.
- Marcar y retirar banderas con el prefijo M.
- Detectar condiciones de victoria y derrota.
- Guardar partidas con GUARDAR.
- Recuperar partidas con CARGAR.

## Ejecución
Importar el proyecto en Eclipse y ejecutar la clase controlador.Main.

## Persistencia
El estado del tablero se guarda en el archivo partida.dat mediante serialización de objetos.
