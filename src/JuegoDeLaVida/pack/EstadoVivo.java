package JuegoDeLaVida.pack;

public class EstadoVivo extends Estado {

    @Override
    public Estado calcularSiguiente(int vecinosVivos, Reglas reglas) {
        // 1. Regla de supervivencia: ya no hay "2" o "3" fijos [cite: 380, 381, 382]
        if (vecinosVivos < reglas.getVivoMin() || vecinosVivos > reglas.getVivoMax()) {
            return new EstadoMuerto(); 
        }
        
        // 2. Regla de enfermedad: ya no hay "0.25" fijo [cite: 411]
        if (Math.random() < reglas.getProbEnfermedad()) {
            return new EstadoEnfermo();
        }
        
        // si no muere ni se enferma sigue vivo
        return this; 
    }

    @Override
    public boolean seConsideraViva() { 
        return true; // Sigue contando como viva para sus vecinas 
    }

    @Override
    public String toString() { 
        return "O"; 
    }

	
}