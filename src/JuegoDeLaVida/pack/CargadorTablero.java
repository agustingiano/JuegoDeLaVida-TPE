package JuegoDeLaVida.pack;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CargadorTablero {

    	//Se construye a partir de un archivo de texto
     // si el archivo no existe, captura el error para que no se cierre el programa.
     
    public Tablero cargarDesdeArchivo(String ruta, Reglas reglas) {
        try {
            File archivo = new File(ruta);
            Scanner lector = new Scanner(archivo);

            
            int filas = lector.nextInt();
            int columnas = lector.nextInt();

            Tablero tablero = new Tablero(filas, columnas, reglas);

            //recorremos el archivo para llenar la matriz
            for (int f = 0; f < filas; f++) {
                for (int c = 0; c < columnas; c++) {
                    if (lector.hasNext()) {
                        String simbolo = lector.next();
                        Estado estadoInicial = esteSimboloAEstado(simbolo);
                        
                        // Creamos la celda pasándole su estado y las reglas
                        tablero.setCelda(f, c, new Celda(estadoInicial, reglas));
                    }
                }
            }

            lector.close();
            return tablero;

        } catch (FileNotFoundException e) {
            System.out.println("No se pudo encontrar el archivo: " + ruta);
            return null;
        }
    }

    
     // genera un tablero aleatorio basandose en una probabilidad (0.0 a 1.0).
     
    public Tablero cargarAleatorio(int filas, int columnas, double probViva, Reglas reglas) {
        Tablero tablero = new Tablero(filas, columnas, reglas);

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Estado inicial;
                if (Math.random() < probViva) {
                    inicial = new EstadoVivo();
                } else {
                    inicial = new EstadoMuerto();
                }
                tablero.setCelda(f, c, new Celda(inicial, reglas));
            }
        }
        return tablero;
    }

   
     //Convierte el texto del archivo (. , O , X, E) en objetos de Estado.
    
    private Estado esteSimboloAEstado(String simbolo) {
        if (simbolo.equals("O")) {
            return new EstadoVivo();
        } else if (simbolo.equals("X")) {
            return new EstadoLatente();
        } else if (simbolo.equals("E")) {
            return new EstadoEnfermo();
        } else {
            return new EstadoMuerto();
        }
    }
}