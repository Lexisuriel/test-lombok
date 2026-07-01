package com.persona.test;

import com.persona.modelo.Persona;

public class TestearPersinaLombok {

	public static void main(String[] args) {
		try {
			Persona persona = new Persona();
			
			persona.setId(100);
			persona.setNombre("CARLOS");
			persona.setTelefono("1234567890");
			
			System.out.println(persona.getId()+","+persona.getNombre()
			+","+persona.getTelefono());
			
			String personaDatos = persona.toString();
			System.out.println("TO STRING:" + personaDatos);
			
			Persona p = new Persona(200,"KARLA","0987654321");
			System.out.println(p.getId()+","+p.getNombre()+","+p.getTelefono());
			
			
			Persona p_2 = Persona.builder()
					.id(100)
					.nombre("ARMANDO")
					.telefono("0987456321")
					.build();
			System.out.println(p_2);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
	}
	
	
}
