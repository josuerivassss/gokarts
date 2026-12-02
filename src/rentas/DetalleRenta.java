package rentas;

import karts.Kart;

public class DetalleRenta {
    private Kart kart;
    private int horas;

    public DetalleRenta(Kart kart, int horas) {
        this.kart = kart;
        this.horas = horas;
    }

    public Kart getKart() {
        return kart;
    }

    public int getHoras() {
        return horas;
    }

    public double subtotal() {
        return kart.getPrecio() * horas;
    }
}
