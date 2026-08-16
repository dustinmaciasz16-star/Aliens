package com.krakedev.alientest;

import com.krakedev.aliens.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		
		Alien alien1 = new Alien(15, "verde limon");
		
		alien1.imprimir();
		
		Alien alien2 = new Alien(27, "verde oscuro");
		
		alien2.imprimir();

	}

}
