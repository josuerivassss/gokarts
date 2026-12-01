package usuarios;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

public class ClienteTest {

    Cliente socio;
    Cliente visitante;

    @Before
    public void setUp() {
        // Given
        socio = new Socio();
        visitante = new Visitante();
    }

    @After
    public void tearDown() {
        socio = null;
        visitante = null;
    }

    @Test
    public void testDescuentoSocio() {
        // When
        double descuento = socio.getDescuento();

        // Then
        assertEquals(0.1, descuento, 0.001);
    }

    @Test
    public void testHorasMaximasVisitante() {
        // When
        int horas = visitante.getHorasMaximas();

        // Then
        assertEquals(1, horas);
    }

    @Test
    public void testDatosSocio() {
        // When
        double descuento = socio.getDescuento();
        int horas = socio.getHorasMaximas();

        // Then
        assertEquals(0.1, descuento, 0.001);
        assertEquals(2, horas);
    }
}
