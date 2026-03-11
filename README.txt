PE Juego de la Vida - Final Libre Programación 2
 Hola, acá dejo mi entrega del Juego de la Vida para el final libre. El proyecto está enfocado en que sea lo más flexible 
 posible como lo es pedido en la consigna, separando bien la lógica de lo que se ve por consola para cumplir con lo que piden en la cátedra.

Diseño:
	Esta hecho mediante el patron state ya que esta enfocado al comportamiento de cada celda.
	Cada estado es una clase: Si la celda está viva, muerta o enferma, eso lo maneja un objeto aparte. 
	Para la ejecucion del tablero se utilizo un doble buffer, que lo que hace es calcular primero la siguiente generacion
 y cuando se calculan todas, recien ahi cambian

Estructura del proyecto
Lógica: Está todo en las clases Estado, Celda, Tablero y Reglas.

Carga de datos: Usé la clase CargadorTablero para leer los archivos .txt que están en la carpeta ejemplos/.

Presentación: El Simulador y el Main se encargan de imprimir en pantalla y manejar el tiempo de espera entre generacion y generacion.

Cómo probarlo
Entrar a la carpeta src y compilar.

Asegurarse de que la carpeta ejemplos/ esté en la raíz del proyecto.

Correr el Main.java.

Por defecto, el programa intenta cargar semilla.txt de la carpeta de ejemplos. Si no lo encuentra, arranca un tablero aleatorio para que se pueda ver algo igual.

Archivos de ejemplo incluidos
bloque.txt: Un cuadrado que se queda quieto .

oscilador.txt: La barrita que gira.

mixto.txt: Una mezcla de todo para ver cómo funcionan las celdas enfermas y las latentes.
Agustin Giano 47677310.
