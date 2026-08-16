package com.krakedev.alientestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class PruebaFinal {
	
	@Test
	public void probarPrecioTotal() {
		Alien alien = new Alien(20, "Verde");

		alien.agregarBrazos(4);
		alien.agregarPiernas(2);
		alien.agregarOjos(5);

		assertEquals(21.0, alien.getPrecioTotal(), 0.001);
	}

	@Test
	public void probarAgregarElementos() {
		Alien alien = new Alien(20, "Azul");

		assertTrue(alien.agregarBrazos(4));
		assertTrue(alien.agregarPiernas(3));
		assertTrue(alien.agregarOjos(5));

		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(3, alien.getNumeroPies());
		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void probarLimiteExtremidades() {
		Alien alien = new Alien(20, "Rojo");

		assertTrue(alien.agregarBrazos(6));
		assertTrue(alien.agregarPiernas(4));

		assertFalse(alien.agregarBrazos(1));

		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(4, alien.getNumeroPies());
	}

	@Test
	public void probarLimiteOjos() {
		Alien alien = new Alien(15, "Morado");

		// Para tamaño 15 el máximo es 5 ojos
		assertTrue(alien.agregarOjos(5));

		// No permite superar el límite
		assertFalse(alien.agregarOjos(1));

		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void probarCasoCombinado() {
		Alien alien = new Alien(25, "Amarillo");

		assertTrue(alien.agregarBrazos(5));
		assertTrue(alien.agregarPiernas(5));
		assertTrue(alien.agregarOjos(7));

		assertEquals(5, alien.getNumeroBrazos());
		assertEquals(5, alien.getNumeroPies());
		assertEquals(7, alien.getNumeroOjos());

		assertEquals(38.75, alien.getPrecioTotal(), 0.001);
	}

}
