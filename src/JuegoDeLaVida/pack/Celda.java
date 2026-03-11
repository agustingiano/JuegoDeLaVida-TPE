package JuegoDeLaVida.pack;

public class Celda {
	private Estado estadoActual;
	private Estado estadoSiguiente;
	private Reglas reglas;
	public Celda (Estado estadoInicial, Reglas reglas) {
		this.estadoActual = estadoInicial;
		this.reglas = reglas;
	}

	public Estado getEstadoActual() {
		return estadoActual;
	}

	public void setEstadoActual(Estado estadoActual) {
		this.estadoActual = estadoActual;
	}

	public Estado getEstadoSiguiente() {
		return estadoSiguiente;
	}

	public void setEstadoSiguiente(Estado estadoSiguiente) {
		this.estadoSiguiente = estadoSiguiente;
	}

	//Calcula el proximo estado
	public void siguienteGeneracion(int vecinosVivos) {
        this.estadoSiguiente = this.estadoActual.calcularSiguiente(vecinosVivos,this.reglas);
    }
	
     //se actualiza el estado actual y se deja libre el siguiente 
    public void evolucionar() {
        if (this.estadoSiguiente != null) {
            this.estadoActual = this.estadoSiguiente;
            this.estadoSiguiente = null; 
        }
    }

    //Se delega el metodo 
    public boolean esViva() {
        return this.estadoActual.seConsideraViva();
    }
    //Representacion
    @Override
    public String toString() {
        // La celda no sabe q letra le toca, se lo pregunta a su estado
        return this.estadoActual.toString(); 
    }
 
    // El tablero usará esto para inicializar la grilla
    public void setEstado(Estado nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }
}
