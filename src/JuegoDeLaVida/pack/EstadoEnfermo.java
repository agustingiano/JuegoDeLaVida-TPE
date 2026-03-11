package JuegoDeLaVida.pack;


public class EstadoEnfermo extends Estado {

    @Override
    public Estado calcularSiguiente(int vecinosVivos, Reglas reglas) {
        // una celda enferma en la siguiente generacion muere si o si 
    
        return new EstadoMuerto(); 
    }

    @Override
    public boolean seConsideraViva() { 
        
        return true; 
    }

    @Override
    public String toString() { 
      
        return "E"; 
    }

	
}
