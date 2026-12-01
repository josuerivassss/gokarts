package karts;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class KartsTest{
	private KartInfantil infantil;
    private KartAdulto adulto;
    private KartDoble doble;

	@Before
	public void setUp(){
		//Given
		infantil = new KartInfantil(1, Tipo.KartInfantil);
		adulto = new KartAdulto(1, Tipo.KartAdulto);
		doble = new KartDoble(1, Tipo.KartDoble);
	}
	@After
	public void tearDown(){
		infantil = null;
		adulto = null;
		doble = null;
	}

	@Test
	public void testKartInfantilPerteneceAKart(){
		assertTrue(infantil instanceof Kart ); //When / Then
	}
	@Test
	public void testKartAdultoPerteneceAKart(){
		assertTrue(adulto instanceof Kart ); //When / Then
	}
	@Test
	public void testKartDoblePerteneceAKart(){
		assertTrue(doble instanceof Kart ); //When / Then
	}
	@Test
	public void testPrecioKartInfantil(){
		assertEquals(200, infantil.getPrecio(), 0.001); //When / Then
	}

}
