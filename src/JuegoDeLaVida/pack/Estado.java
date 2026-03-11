package JuegoDeLaVida.pack;

//Cada celda y su estado de vida implementaran aca sus reglas
public abstract class Estado {
	
	//se calcula el siguiente estado segun los vecinos vivos que tenga
	public abstract Estado calcularSiguiente(int vecinosVivos, Reglas reglas);
	
	//Viva y Enferma devolveran true, Muerta y Latente false.
	public abstract boolean seConsideraViva();

	@Override
    public abstract String toString();
}

