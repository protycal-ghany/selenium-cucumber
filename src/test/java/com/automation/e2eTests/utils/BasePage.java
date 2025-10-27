package com.automation.e2eTests.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Classe BasePage - Classe parente pour toutes les pages de l'application
 * Implémente le pattern Page Object Model (POM)
 * Toutes les classes de pages (LoginPage, HomePage, etc.) hériteront de cette classe
 */
public class BasePage {
	
	// Instance du WebDriver utilisée pour interagir avec le navigateur
	// 'protected' permet aux classes enfants (pages) d'accéder au driver
	protected WebDriver driver;
	
	// Logger statique pour enregistrer les informations de débogage et d'exécution
	// Partagé par toutes les instances de pages pour une gestion centralisée des logs
	protected static Logger log = LogManager.getLogger();
	
	/**
	 * Constructeur de la classe BasePage
	 * Appelé automatiquement lors de la création de n'importe quelle page héritant de BasePage
	 * 
	 * @param driver : Instance du WebDriver (Chrome, Firefox, Edge, etc.) à utiliser
	 */
	public BasePage(WebDriver driver) {
		
		// Affectation du driver passé en paramètre à l'attribut de la classe
		// Permet à toutes les méthodes de la classe d'utiliser ce driver
		this.driver = driver;
		
		// Initialisation automatique des éléments web annotés avec @FindBy
		// PageFactory scanne la classe et initialise les WebElements
		// Exemple : @FindBy(id="email") WebElement emailField; sera automatiquement initialisé
		PageFactory.initElements(driver, this);
	}
}