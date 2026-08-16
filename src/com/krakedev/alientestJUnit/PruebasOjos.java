package com.krakedev.alientestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class PruebasOjos {
	
	@Test
	public void probarMaximoTresOjos() {
		Alien alien = new Alien(10, "Verde");

		assertTrue(alien.agregarOjos(3));
		assertEquals(3, alien.getNumeroOjos());
	}

	@Test
	public void probarExcesoTresOjos() {
		Alien alien = new Alien(10, "Azul");

		assertTrue(alien.agregarOjos(3));
		assertFalse(alien.agregarOjos(1));

		assertEquals(3, alien.getNumeroOjos());
	}

	@Test
	public void probarMaximoCincoOjos() {
		Alien alien = new Alien(15, "Rojo");

		assertTrue(alien.agregarOjos(5));
		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void probarExcesoCincoOjos() {
		Alien alien = new Alien(15, "Morado");

		assertTrue(alien.agregarOjos(5));
		assertFalse(alien.agregarOjos(1));

		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void probarMaximoSieteOjos() {
		Alien alien = new Alien(25, "Amarillo");

		assertTrue(alien.agregarOjos(7));
		assertEquals(7, alien.getNumeroOjos());
	}

	@Test
	public void probarExcesoSieteOjos() {
		Alien alien = new Alien(25, "Naranja");

		assertTrue(alien.agregarOjos(7));
		assertFalse(alien.agregarOjos(1));

		assertEquals(7, alien.getNumeroOjos());
	}

}
