package JuegoDeLaVida.pack;

public class EstadoMuerto extends Estado {

    @Override
    public Estado calcularSiguiente(int vecinosVivos, Reglas reglas) {
        // ERROR PROBABLE: if (reglas.getNaceMuerto()) 
        // CORRECCIÓN: Tenés que compararlo con los vecinos actuales usando ==
        if (vecinosVivos == reglas.getMuertoNace()) { 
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
        return "."; 
    }
}