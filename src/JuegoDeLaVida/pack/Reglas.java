package JuegoDeLaVida.pack;

public class Reglas {
	private int vivoMin, vivoMax;
    private int muertoNace;
    private int latenteNace;
    private double probEnfermedad;
    
    public Reglas(int vivoMin, int vivoMax, int muertoNace, int latenteNace, double probEnfermedad) {
		super();
		this.vivoMin = vivoMin;
		this.vivoMax = vivoMax;
		this.muertoNace = muertoNace;
		this.latenteNace = latenteNace;
		this.probEnfermedad = probEnfermedad;
	}
	public int getVivoMin() {
		return vivoMin;
	}
	public void setVivoMin(int vivoMin) {
		this.vivoMin = vivoMin;
	}
	public int getVivoMax() {
		return vivoMax;
	}
	public void setVivoMax(int vivoMax) {
		this.vivoMax = vivoMax;
	}
	public int getMuertoNace() {
		return muertoNace;
	}
	public void setMuertoNace(int muertoNace) {
		this.muertoNace = muertoNace;
	}
	public int getLatenteNace() {
		return latenteNace;
	}
	public void setLatenteNace(int latenteNace) {
		this.latenteNace = latenteNace;
	}
	public double getProbEnfermedad() {
		return probEnfermedad;
	}
	public void setProbEnfermedad(double probEnfermedad) {
		this.probEnfermedad = probEnfermedad;
	}


}
