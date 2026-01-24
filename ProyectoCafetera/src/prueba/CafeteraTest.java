package prueba;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CafeteraTest {

	@Test
	void testCafetera() {
		
		int capacidadEsperada=1000;
		int cantidadEsperada=0;
		
		Cafetera cafe= new Cafetera();
		
		assertEquals(capacidadEsperada, cafe.getCapacidadMaxima());
        assertEquals(cantidadEsperada, cafe.getCantidadActual());
		
		
	}

	@Test
	void testCafeteraInt() {
		Cafetera cafe= new Cafetera(500);
		 assertEquals(500,cafe.getCapacidadMaxima());
		 assertEquals(500,cafe.getCantidadActual());
	}

	@Test
	void testCafeteraIntInt() {
		
		
		Cafetera cafe= new Cafetera(800,300);
		
		assertEquals(800,cafe.getCapacidadMaxima());
		assertEquals(300,cafe.getCantidadActual());
		
	}
	
	@Test
	void testSetGet() {
		Cafetera cafe= new Cafetera();
		cafe.setCapacidadMaxima(1200);
		cafe.setCantidadActual(500);
		
		int capacidad= cafe.getCapacidadMaxima();
		int cantidad= cafe.getCantidadActual();
		
		assertEquals(1200,cafe.getCapacidadMaxima());
		assertEquals(500,cafe.getCantidadActual());
	}
	

}
