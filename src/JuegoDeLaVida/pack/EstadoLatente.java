package JuegoDeLaVida.pack;

public class EstadoLatente extends Estado {

    @Override
    public Estado calcularSiguiente(int vecinosVivos, Reglas reglas) {
        // FIJATE ACÁ: También tiene que ser una comparación (==)
        if (vecinosVivos == reglas.getLatenteNace()) {
            return new EstadoVivo();
        }
        return this;
    }

    @Override
    public boolean seConsideraViva() { 
        return false; 
    }

    @Override
    public String toString() { 
        return "X"; 
    }
}