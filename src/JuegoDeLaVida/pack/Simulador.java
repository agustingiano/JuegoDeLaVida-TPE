package JuegoDeLaVida.pack;


public class Simulador {
    private Tablero tablero;
    private int maxGeneraciones;
    private int delayMilisegundos;

    public Simulador(Tablero tablero, int maxGeneraciones, int delayMilisegundos) {
        this.tablero = tablero;
        this.maxGeneraciones = maxGeneraciones;
        this.delayMilisegundos = delayMilisegundos;
    }

    public Tablero getTablero() {
		return tablero;
	}

	public void setTablero(Tablero tablero) {
		this.tablero = tablero;
	}

	public int getMaxGeneraciones() {
		return maxGeneraciones;
	}

	public void setMaxGeneraciones(int maxGeneraciones) {
		this.maxGeneraciones = maxGeneraciones;
	}

	public int getDelayMilisegundos() {
		return delayMilisegundos;
	}

	public void setDelayMilisegundos(int delayMilisegundos) {
		this.delayMilisegundos = delayMilisegundos;
	}

	//inicio de simulacion
    public void iniciar() {
        for (int i = 0; i <= maxGeneraciones; i++) {
            this.mostrarEstado(i);
            this.tablero.ejecutarGeneracion();
            this.pausar();
        }
        System.out.println(">>> Simulación finalizada.");
    }

    private void mostrarEstado(int numGeneracion) {
        System.out.println("\n----------------------------");
        System.out.println(" GENERACIÓN: " + numGeneracion);
        System.out.println("----------------------------");
        System.out.println(this.tablero.toString());
    }

    private void pausar() {
        try {
            Thread.sleep(this.delayMilisegundos);
        } catch (InterruptedException e) {
            System.out.println("Error en la pausa.");
        }
    }
}