package com.automation.e2eTests.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

/**
 * Classe TearDown - Gestion de la fin des scénarios de test
 * Cette classe contient les méthodes d'nettoyage exécutées après chaque scénario Cucumber
 */
public class TearDown {
	
	/**
	 * Méthode exécutée automatiquement après chaque scénario de test
	 * 
	 * Cette méthode effectue les actions suivantes :
	 * 1. Capture une capture d'écran si le scénario a échoué
	 * 2. Attache la capture d'écran au rapport de test
	 * 3. Enregistre le statut final du scénario dans les logs
	 * 4. (Optionnel) Ferme le navigateur
	 * 
	 * @After : Annotation Cucumber qui indique que cette méthode doit être exécutée
	 *          après chaque scénario, quel que soit son résultat (succès ou échec)
	 * 
	 * @param scenario : Objet représentant le scénario en cours d'exécution
	 *                   Contient des informations comme le nom, le statut, et permet
	 *                   d'attacher des fichiers (captures d'écran, logs, etc.)
	 */
	@After 
	public void quitDriver(Scenario scenario) {
		
		// Vérification si le scénario a échoué
		// ATTENTION : Il y a un point-virgule en trop après la condition if
		// qui fait que le bloc s'exécute TOUJOURS, même si le test réussit
		if(scenario.isFailed()); { // ERREUR : Le ";" rend la condition inutile
			
			// Capture d'écran du navigateur au moment de l'échec
			// On récupère le driver depuis la classe Setup et on le caste en TakesScreenshot
			// getScreenshotAs(OutputType.BYTES) retourne l'image sous forme de tableau d'octets
			final byte[] screenshot = ((TakesScreenshot) Setup.getDriver()).getScreenshotAs(OutputType.BYTES);
			
		
			// Attachement de la capture d'écran au rapport Cucumber
			// Paramètres :
			// - screenshot : les données binaires de l'image
			// - "image/png" : le type MIME de l'image
			// - "Screenshot" : le nom de la pièce jointe dans le rapport
			scenario.attach(screenshot, "image/png", "Screenshot");
		}
		
		// Fermeture du navigateur (actuellement commenté)
		// Décommenter cette ligne pour fermer le navigateur après chaque scénario
		// Cela permet de repartir sur un navigateur propre pour le scénario suivant
		//Setup.getDriver().quit();
		
		// Enregistrement dans les logs du résultat du scénario
		// Affiche : le nom du scénario et son statut (PASSED, FAILED, SKIPPED, etc.)
		// Cela permet de tracer l'exécution des tests dans les fichiers de log
		Setup.getDriver().quit();
		Setup.getLogger().info("Scenario: " + scenario.getName() + " - finished " + scenario.getStatus());
	}
}