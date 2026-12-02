package rentas;

public class Recibo {
    public String generar(Renta renta) {
        return "RECIBO SOLICITADO: \n" +
        "TOTAL DE KARTS: " + renta.getDetalles().size() + "\n" +
        "SUBTOTAL: $" + renta.costoSinDescuento() + "\n" +
        "DESCUENTO APLICADO:" + renta.getCliente().getDescuento() * 100 + " %" + "\n" +
        "COSTO FINAL:" + renta.costo();
    }
}
