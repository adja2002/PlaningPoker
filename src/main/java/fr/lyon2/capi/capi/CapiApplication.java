package fr.lyon2.capi.capi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale qui permet de lancer l'application de Planning Poker.
 */
@SpringBootApplication
public class CapiApplication {

	/**
	 * Retourne un message de démarrage.
	 *
	 * @return le message Hello world
	 */
	public static String message() {
		return "Hello world";
	}

	/**
	 * Affiche le message et démarre l'application Spring Boot.
	 *
	 * @param args les arguments passés au lancement de l'application
	 */
	public static void main(String[] args) {
		System.out.println(message());
		SpringApplication.run(CapiApplication.class, args);
	}
}