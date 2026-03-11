package JuegoDeLaVida.pack;

public class Tablero {
	private Celda[][] grilla;
    private int filas;
    private int columnas;
    private Reglas reglas;

    public Tablero(int filas, int columnas, Reglas reglas) {
        this.filas = filas;
        this.columnas = columnas;
        this.reglas = reglas;
        this.grilla = new Celda[filas][columnas];
    }

    
    // divide el proceso en dos pasos para que no salgan mal los calculos
     
     
    public void ejecutarGeneracion() {
        // las celdas miran a sus vecinos y deciden su futuro
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int vivos = contarVecinosVivos(f, c);
                grilla[f][c].siguienteGeneracion(vivos);
            }
        }

        // las celdas hacen el "switch" al nuevo estado
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                grilla[f][c].evolucionar();
            }
        }
    }

   
     //el truco de los dos for para chequear las 8 celdas de alrededor
 
    private int contarVecinosVivos(int f, int c) {
        int contador = 0;
        for (int i = f - 1; i <= f + 1; i++) {
            for (int j = c - 1; j <= c + 1; j++) {
               
                //  chequo que la posición est dentro de la matriz
                if (!(i == f && j == c) && esPosicionValida(i, j)) {
                    if (grilla[i][j].esViva()) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }

    private boolean esPosicionValida(int f, int c) {
        return f >= 0 && f < filas && c >= 0 && c < columnas;
    }

    public void setCelda(int f, int c, Celda celda) {
        if (esPosicionValida(f, c)) {
            grilla[f][c] = celda;
        }
    }

    @Override
    public String toString() {
        String resultado = "";
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                // delego en el toString de la celda y sumamos un espacio
                resultado = resultado + grilla[f][c].toString() + " ";
            }
            // al terminar la fila, sumamos un salto de línea
            resultado = resultado + "\n";
        }
        return resultado;
    }

}
