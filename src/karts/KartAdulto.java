package karts;

public class KartAdulto extends Kart{
	private static final double PRECIO_ADULTO = 300;
	public KartAdulto(int numero){
		super(numero, Tipo.KartAdulto);
	}	
	public double getPrecio(){
		return PRECIO_ADULTO;
	}
}
