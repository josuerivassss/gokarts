package karts;

public class KartInfantil extends Kart{
	private static final double PRECIO_INFANTIL = 200;
	public KartInfantil(int numero){
		super(numero, Tipo.KartInfantil);
	}	
	public double getPrecio(){
		return PRECIO_INFANTIL;
	}
}
