package com.automation.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.automation.e2eTests.utils.BasePage;
import com.automation.e2eTests.utils.Setup;

/**
 * Classe LoginPage - Représente la page de connexion de l'application
 * Implémente le pattern Page Object Model (POM) Contient tous les éléments et
 * actions possibles sur la page de login
 */
public class LoginPage extends BasePage {

	/* ========== DÉCLARATION DES ÉLÉMENTS WEB ========== */

	/**
	 * Champ de saisie pour l'adresse email / nom d'utilisateur Localisé par son ID
	 * : "sign-in-email-input"
	 * 
	 * @FindBy : Annotation pour localiser automatiquement l'élément sur la page
	 *         How.ID : Méthode de localisation par attribut ID
	 */
	/*Login*/
	@FindBy(how = How.ID, using = "sign-in-email-input")
	private static WebElement username;

	/**
	 * Champ de saisie pour le mot de passe Localisé par son ID :
	 * "sign-in-password-input" Élément de type input avec attribut type="password"
	 */
	@FindBy(how = How.ID, using = "sign-in-password-input")
	private static WebElement password;

	/**
	 * Bouton de connexion / validation du formulaire de login Localisé par son ID :
	 * "sign-in-button" Clic sur ce bouton déclenche la tentative de connexion
	 */
	@FindBy(how = How.ID, using = "sign-in-button")
	private static WebElement btnLogin;

	/**
	 * Élément affichant le nombre total de tickets (après connexion) Localisé par
	 * son ID : "SoftTyp3" Utilisé pour vérifier la réussite de la connexion ou
	 * afficher des statistiques
	 */
	@FindBy(how = How.ID, using = "SoftTyp3")
	private static WebElement totalTickets;
	
	/*Logout WebElement*/

	@FindBy(how = How.ID, using = "//div[@id='softAv']")
	private static WebElement menuList;
	
	@FindBy(how = How.ID, using = "softTypography1-forwardRef")
	private static WebElement btnDeconnecter;
	/* ========== CONSTRUCTEUR ========== */

	/**
	 * Constructeur de la page de connexion Appelle le constructeur de la classe
	 * parente BasePage Initialise automatiquement tous les WebElements annotés
	 * avec @FindBy via PageFactory (hérité de BasePage)
	 */
	public LoginPage() {
		// Récupère le driver depuis la classe Setup et l'envoie à BasePage
		super(Setup.getDriver());

	}
	/* ========== MÉTHODES D'ACTION (À IMPLÉMENTER) ========== */

	public static WebElement getUsername() {
		return username;
	}

	public static WebElement getPassword() {
		return password;
	}

	public static WebElement getBtnLogin() throws InterruptedException { 
	
		return btnLogin;
	}

	public static WebElement getTotalTickets() {
		return totalTickets; 
	}

	public static WebElement getBtnDeconnecter() {
		// TODO Auto-generated method stub
		return menuList;
	}

	public static WebElement getMenuList() {
		// TODO Auto-generated method stub
		return btnDeconnecter;
	}
	
	
	
	
	
	
	
	
	
	
	
}


