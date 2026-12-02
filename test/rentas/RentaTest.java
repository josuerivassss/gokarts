package rentas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import karts.KartAdulto;
import karts.KartDoble;
import usuarios.Visitante;
import usuarios.Socio;

public class RentaTest {
    private KartAdulto kartAdulto;
    private KartDoble kartDoble;
    private Visitante visitante;
    private Socio socio;

    @Before 
    public void setUp() {
        kartAdulto = new KartAdulto(2);
        kartDoble = new KartDoble(3);
        visitante = new Visitante();
        socio = new Socio();
    }

    @After 
    public void reset() {
        Renta.resetRentas();
        kartAdulto = null;
        kartDoble = null;
        visitante = null;
        socio = null;
    }

    @Test 
    public void testConteoDeRentas() {
        // Given
        new Renta(visitante);
        new Renta(socio);

        // When
        int totalRentas = Renta.getRentas();

        // Then
        assertEquals(2, totalRentas, 0.001);
    }

    @Test 
    public void testSeAgreganKarts() {
        // Given
        Renta renta = new Renta(visitante);

        // When
        renta.agregarKart(kartAdulto, 1);

        // Then
        assertEquals(1, renta.getDetalles().size(), 0.001);
    }

    @Test 
    public void testNoSePuedeRentarMasDeLasHorasMaximas() {
        // Given
        int horasMaximasVisitante = visitante.getHorasMaximas();
        int horasMaximasSocio = socio.getHorasMaximas();

        // When
        Renta rentaVisitante = new Renta(visitante);
        Renta rentaSocio = new Renta(socio);

        // Then
        assertThrows(IllegalArgumentException.class, () -> rentaVisitante.agregarKart(kartAdulto, horasMaximasVisitante + 1));
        assertThrows(IllegalArgumentException.class, () -> rentaSocio.agregarKart(kartAdulto, horasMaximasSocio + 1));
    }

    @Test 
    public void testNoSePuedeRentarUnKartOcupado() {
        // Given
        Renta renta = new Renta(socio);

        // When
        renta.agregarKart(kartAdulto, 1);

        // Then
        assertThrows(IllegalStateException.class, () -> renta.agregarKart(kartAdulto, 1));
    }

    @Test 
    public void testCostoSinDescuentoSocio() {
        // Given
        Renta renta = new Renta(socio);

        // When
        renta.agregarKart(kartAdulto,2);
        renta.agregarKart(kartDoble, 2);

        // Then
        assertEquals((2 * kartAdulto.getPrecio()) + (2 * kartDoble.getPrecio()), renta.costoSinDescuento(), 0.001);
    }

    @Test 
    public void testCostoSinDescuentoVisitante() {
        // Given
        Renta renta = new Renta(visitante);

        // When
        renta.agregarKart(kartAdulto,1);
        renta.agregarKart(kartDoble, 1);

        // Then
        assertEquals((1 * kartAdulto.getPrecio()) + (1 * kartDoble.getPrecio()), renta.costoSinDescuento(), 0.001);
    }

    @Test 
    public void testCostoConDescuentoSocio() {
        // Given
        Renta renta = new Renta(socio);

        // When
        renta.agregarKart(kartAdulto,2);
        renta.agregarKart(kartDoble, 2);

        // Then
        assertEquals(((2 * kartAdulto.getPrecio()) + (2 * kartDoble.getPrecio())) * (1 - socio.getDescuento()), renta.costo(), 0.001);
    }

    @Test 
    public void testCostoConDescuentoVisitante() {
        // Given
        Renta renta = new Renta(visitante);

        // When
        renta.agregarKart(kartAdulto,1);
        renta.agregarKart(kartDoble, 1);

        // Then
        assertEquals(((1 * kartAdulto.getPrecio()) + (1 * kartDoble.getPrecio())) * (1 - visitante.getDescuento()), renta.costo(), 0.001);
    }

    @Test 
    public void testGetterDetallesRetornaCopia() {
        // Given
        Renta renta = new Renta(visitante);
        renta.agregarKart(kartAdulto, 1);

        // When
        int sizeDetalles = renta.getDetalles().size();
        renta.getDetalles().add(new DetalleRenta(kartDoble, 1));
        int sizeDetallesDespues = renta.getDetalles().size();

        // Then
        assertEquals(1, sizeDetalles);
        assertEquals(1, sizeDetallesDespues);
    }
}
