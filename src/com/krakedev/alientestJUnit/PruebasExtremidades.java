package com.krakedev.alientestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class PruebasExtremidades {

	@Test
	public void probarCasoValidoBrazos() {
		Alien alien = new Alien(20, "Verde");

		assertTrue(alien.agregarBrazos(4));
		assertEquals(4, alien.getNumeroBrazos());
	}

	@Test
	public void probarCasoValidoPiernas() {
		Alien alien = new Alien(20, "Azul");

		assertTrue(alien.agregarPiernas(4));
		assertEquals(4, alien.getNumeroPies());
	}

	@Test
	public void probarCasoLimite() {
		Alien alien = new Alien(20, "Rojo");

		assertTrue(alien.agregarBrazos(10));

		assertEquals(10, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	@Test
	public void probarExcesoDeExtremidades() {
		Alien alien = new Alien(20, "Morado");

		assertTrue(alien.agregarBrazos(6));

		assertFalse(alien.agregarPiernas(5));

		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	@Test
	public void probarCasoCombinado() {
		Alien alien = new Alien(20, "Amarillo");

		assertTrue(alien.agregarBrazos(4));
		assertTrue(alien.agregarPiernas(6));

		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(6, alien.getNumeroPies());
	}
	
}
