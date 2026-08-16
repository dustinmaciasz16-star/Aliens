package com.krakedev.alientestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class PruebaJUnitIA {

	@Test
	public void probarTamanioMinimo() {
		Alien alien = new Alien(2, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	@Test
	public void probarTamanioMaximo() {
		Alien alien = new Alien(35, "Azul");

		assertEquals(30, alien.getTamanio());
	}

	@Test
	public void probarTamanioValido() {
		Alien alien = new Alien(20, "Rojo");

		assertEquals(20, alien.getTamanio());
	}

	@Test
	public void probarColor() {
		Alien alien = new Alien(15, "Verde");

		assertEquals("Verde", alien.getColor());
	}

	@Test
	public void probarPrecioCuerpo() {
		Alien alien = new Alien(20, "Amarillo");

		assertEquals(4.0, alien.getPrecioCuerpo(), 0.001);
	}

	@Test
	public void probarPrecioExtremidad() {
		Alien alien = new Alien(20, "Morado");

		assertEquals(2.0, alien.getPrecioExtremidad(), 0.001);
	}

	@Test
	public void probarPrecioOjo() {
		Alien alien = new Alien(20, "Naranja");

		assertEquals(1.0, alien.getPrecioOjo(), 0.001);
	}
	
	@Test
	public void probarPrecioTotal() {
		Alien alien = new Alien(20, "Verde");

		alien.agregarBrazos(4);
		alien.agregarPiernas(2);
		alien.agregarOjos(5);

		assertEquals(21.0, alien.getPrecioTotal(), 0.001);
	}
	
}
