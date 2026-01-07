package com.aluracursos.practicas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PracticasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
       var principal = new Principal();

		System.out.println("***************************************");
		System.out.println("Pacticas Colecciones ");
		System.out.println("***************************************");
	    principal.mostrarColecciones();
		System.out.println("***************************************");
		System.out.println("Pacticas Streams ");
		principal.mostrarStreams();


	}
}
