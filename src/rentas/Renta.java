package rentas;

import java.util.ArrayList;
import java.util.List;

import karts.Estado;
import karts.Kart;
import usuarios.Cliente;

public class Renta {
    private Cliente cliente;
    private List<DetalleRenta> detalles;
    private static int rentas = 0;

    public Renta(Cliente cliente) {
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        rentas++;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetalleRenta> getDetalles() {
        return detalles;
    }

    public void agregarKart(Kart kart, int horas) {
        if(horas > cliente.getHorasMaximas()) {
            throw new IllegalStateException("No puedes exceder las horas maximas");
        }

        if(kart.getEstado().equals(Estado.Ocupado)) {
            throw new IllegalStateException("Este kart ya esta ocupado");
        }
        
        kart.setEstado(Estado.Ocupado);
        DetalleRenta d = new DetalleRenta(kart, horas);
        detalles.add(d);
    }

    public double costoSinDescuento() {
        double total = 0;
        for(DetalleRenta d : detalles) {
            total += d.subtotal();
        }
        return total;
    }

    public double costo() {
        double descuento = cliente.getDescuento();
        double total = costoSinDescuento();

        return total - (total * descuento);
    }

    public static int getRentas() {
        return rentas;
    }

    public static void resetRentas() {
        rentas = 0;
    }

}
