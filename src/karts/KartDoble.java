package karts;

public class KartDoble extends Kart{
	private static final double PRECIO_DOBLE = 400;
	public KartDoble(int numero){
		super(numero, Tipo.KartDoble);
	}	
	public double getPrecio(){
		return PRECIO_DOBLE;
	}
}
