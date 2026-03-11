package JuegoDeLaVida.pack;

public class Main {
    public static void main(String[] args) {
        
        // 1. Configuración inicial
        Reglas reglas = new Reglas(2, 3, 3, 1, 0.25);
        CargadorTablero cargador = new CargadorTablero();
        
        // 2. Cargamos el tablero (desde archivo o aleatorio)
       Tablero tablero = cargador.cargarDesdeArchivo("ejemplos/mixto.txt", reglas);
   
       // Para probar el oscilador:
        //Tablero tablero = cargador.cargarDesdeArchivo("ejemplos/oscilador.txt", reglas);
        
       //para probar bloque
        //Tablero tablero = cargador.cargarDesdeArchivo("ejemplos/bloque.txt", reglas);
        if (tablero == null) {
            tablero = cargador.cargarAleatorio(10, 10, 0.4, reglas);
        }

        // 3. Creamos el simulador y arrancamos
        // Parámetros: Tablero, cantidad de pasos, milisegundos de espera
        Simulador sim = new Simulador(tablero, 25, 800);
        sim.iniciar();
    }
}