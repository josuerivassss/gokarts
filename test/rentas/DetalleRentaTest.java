package rentas;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import karts.KartAdulto;
import karts.KartDoble;
import karts.KartInfantil;

public class DetalleRentaTest {
    private KartInfantil kartInfantil;
    private KartAdulto kartAdulto;
    private KartDoble kartDoble;

    @Before 
    public void setUp() {
        kartInfantil = new KartInfantil(1);
        kartAdulto = new KartAdulto(2);
        kartDoble = new KartDoble(3);
    }

    @After 
    public void reset() {
        kartInfantil = null;
        kartAdulto = null;
        kartDoble = null;
    }

    @Test 
    public void testTodoKartTieneSusHoras() {
        // Given 
        DetalleRenta infantil = new DetalleRenta(kartInfantil, 2);
        DetalleRenta adulto = new DetalleRenta(kartAdulto, 3);
        DetalleRenta doble = new DetalleRenta(kartDoble, 4);

        // When
        int horasInfantil = infantil.getHoras();
        int horasAdulto = adulto.getHoras();
        int horasDoble = doble.getHoras();

        // Then
        assertEquals(2, horasInfantil, 0.001);
        assertEquals(3, horasAdulto, 0.001);
        assertEquals(4, horasDoble, 0.001);
    }

    @Test 
    public void testSubtotalKartInfantilUnaHora() {
        // Given
        DetalleRenta infantil = new DetalleRenta(kartInfantil, 1);

        // When
        double subtotal = infantil.subtotal();

        // Then
        assertEquals(kartInfantil.getPrecio() * 1, subtotal, 0.001);
    }

    @Test 
    public void testSubtotalKartAdultoDosHoras() {
        // Given
        DetalleRenta adulto = new DetalleRenta(kartAdulto, 2);

        // When
        double subtotal = adulto.subtotal();

        // Then
        assertEquals(kartAdulto.getPrecio() * 2, subtotal, 0.001);
    }

    @Test 
    public void testSubtotalKartDobleTresHoras() {
        // Given
        DetalleRenta doble = new DetalleRenta(kartDoble, 3);

        // When
        double subtotal = doble.subtotal();

        // Then
        assertEquals(kartDoble.getPrecio() * 3, subtotal, 0.001);
    }
}
