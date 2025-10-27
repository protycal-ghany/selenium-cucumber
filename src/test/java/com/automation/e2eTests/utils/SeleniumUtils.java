 package com.automation.e2eTests.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Properties;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Classe SeleniumUtils - Bibliothèque d'utilitaires pour Selenium
 * 
 * Cette classe contient toutes les méthodes réutilisables pour effectuer
 * des actions sur les éléments web avec Selenium.
 * Évite la duplication de code en centralisant les interactions communes.
 */
public class SeleniumUtils extends BasePage {

	/* ========== ATTRIBUTS ========== */
	
	/** Propriétés de configuration chargées depuis un fichier */
	protected Properties properties;

	/** Flux d'entrée pour lire le fichier de configuration */
	protected FileInputStream configFis;

	/** Instance du WebDriver utilisée pour toutes les opérations */
	private static WebDriver driver;

	/* ========== CONSTRUCTEUR ========== */
	
	/**
	 * Constructeur - Initialise SeleniumUtils avec le driver actuel
	 */
	public SeleniumUtils() {
		super(driver);
		// Récupère l'instance du driver depuis la classe Setup
		SeleniumUtils.driver = Setup.getDriver();
	}

	/* ========== MÉTHODES DE LOCALISATION ========== */
	
	/**
	 * Crée un localisateur By selon le type spécifié
	 * 
	 * @param locatorTpye Type de localisateur (id, name, xpath, css, linkText, partialLinkText)
	 * @param value Valeur du localisateur
	 * @return Objet By correspondant au type demandé
	 */
	public By locatorValue(String locatorTpye, String value) {
		By byLocator;
		final By obj = null;
		
		// Détermine le type de localisateur à utiliser
		switch (locatorTpye) {
		case "id":
			byLocator = By.id(value);
			break;
		case "name":
			byLocator = By.name(value);
			break;
		case "xpath":
			byLocator = By.xpath(value);
			break;
		case "css":
			byLocator = By.cssSelector(value);
			break;
		case "linkText":
			byLocator = By.linkText(value);
			break;
		case "partialLinkText":
			byLocator = By.partialLinkText(value);
			break;
		default:
			byLocator = obj;
			break;
		}
		return byLocator;
	}

	/* ========== MÉTHODES DE NAVIGATION ========== */
	
	/**
	 * Ouvre l'URL spécifiée dans le navigateur
	 * 
	 * @param url URL à ouvrir
	 */
	public void get(String url) {
		driver.get(url);
	}

	/**
	 * Navigue vers l'URL spécifiée (utilise l'historique de navigation)
	 * 
	 * @param url URL de destination
	 */
	public void navigate(String url) {
		driver.navigate().to(url);
	}

	/* ========== MÉTHODES DE CLIC ========== */
	
	/**
	 * Clique sur un élément en utilisant la classe Actions
	 * Utile pour les éléments qui nécessitent un survol avant le clic
	 * 
	 * @param element Localisateur de l'élément à cliquer
	 */
	public void clickOnElementUsingActions(By element) {
		Actions actions = new Actions(driver);
		// Déplace la souris sur l'élément
		actions.moveToElement(Setup.getDriver().findElement(element));
		// Effectue le clic
		actions.click().perform();
	}

	/**
	 * Double-clique sur un élément en utilisant la classe Actions
	 * 
	 * @param element Localisateur de l'élément à double-cliquer
	 */
	public void doubleclickOnElementUsingActions(By element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(Setup.getDriver().findElement(element));
		actions.doubleClick().perform();
	}

	/**
	 * Clique sur un élément en utilisant JavaScript
	 * Contourne les limitations du clic Selenium standard
	 * Utile pour les éléments masqués ou non cliquables normalement
	 * 
	 * @param element Localisateur de l'élément à cliquer
	 */
	public void clickOnElementUsingJs(By element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		WebElement webElement = driver.findElement(element);
		// Exécute un clic via JavaScript
		jsExecutor.executeScript("arguments[0].click();", webElement);
	}

	/**
	 * Clique sur un élément WebElement
	 * Attend que l'élément soit cliquable avant de cliquer
	 * 
	 * @param elementAttr Élément sur lequel cliquer
	 */
	public void click(WebElement elementAttr) {
		// Vérifie si c'est un objet By
		if (elementAttr.getClass().getName().contains("By")) {
			waitForElementToBeClickable(elementAttr);
			driver.findElement((By) elementAttr).click();
		} else {
			elementAttr.click();
		}
	}

	/**
	 * Clique sur un élément identifié par son type de localisateur et sa valeur
	 * 
	 * @param locatorType Type de localisateur (id, xpath, css, etc.)
	 * @param value Valeur du localisateur
	 */
	public void click(String locatorType, String value) {
		try {
			By locator;
			locator = locatorValue(locatorType, value);
			WebElement element = driver.findElement(locator);
			// Attend que l'élément soit cliquable
			waitForElementToBeClickable(locator);
			element.click();
		} catch (NoSuchElementException e) {
			log.info("No Element Found to enter text", e);
		}
	}

	/* ========== MÉTHODES D'ACCÈS AUX INFORMATIONS ========== */
	
	/**
	 * Récupère le titre de la page courante
	 * 
	 * @return Titre de la page
	 */
	public String getTitle() {
		return driver.getTitle();
	}

	/**
	 * Récupère le code source HTML complet de la page
	 * 
	 * @return Code source de la page
	 */
	public String getPageSource() {
		return driver.getPageSource();
	}

	/* ========== MÉTHODES DE RECHERCHE D'ÉLÉMENTS ========== */
	
	/**
	 * Recherche un élément web unique sur la page
	 * 
	 * @param locator Localisateur de l'élément
	 * @return WebElement trouvé
	 * @throws NoSuchElementException si l'élément n'est pas trouvé
	 */
	public WebElement findElement(By locator) {
		try {
			return Setup.getDriver().findElement(locator);
		} catch (NoSuchElementException e) {
			log.error(this.getClass().getName(), "findElement", "Element not found " + locator);
			String message = e.getMessage();
			log.warn(message);
			throw new NoSuchElementException(message);
		}
	}

	/**
	 * Recherche tous les éléments correspondant au localisateur
	 * 
	 * @param locator Localisateur des éléments
	 * @return Liste des WebElements trouvés
	 * @throws NoSuchElementException si aucun élément n'est trouvé
	 */
	public List<WebElement> findElements(By locator) {
		try {
			return Setup.getDriver().findElements(locator);
		} catch (NoSuchElementException e) {
			log.error(this.getClass().getName(), "findElements", "element not found" + locator);
			throw new NoSuchElementException(e.getMessage());
		}
	}

	/* ========== MÉTHODES DE GESTION DES ALERTES ========== */
	
	/**
	 * Accepte l'alerte JavaScript présente (clic sur "OK")
	 * 
	 * @throws NoAlertPresentException si aucune alerte n'est présente
	 */
	public void acceptAlert() {
		try {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (NoAlertPresentException e) {
			throw new NoAlertPresentException();
		}
	}

	/**
	 * Récupère le texte de l'alerte JavaScript affichée
	 * 
	 * @return Texte de l'alerte
	 * @throws NoAlertPresentException si aucune alerte n'est présente
	 */
	public String getAlertText() {
		try {
			Alert alert = driver.switchTo().alert();
			return alert.getText();
		} catch (NoAlertPresentException e) {
			throw new NoAlertPresentException();
		}
	}

	/* ========== MÉTHODES D'ATTENTE ========== */
	
	/**
	 * Attend qu'un élément devienne cliquable (visible et activé)
	 * Timeout de 20 secondes
	 * 
	 * @param locator Localisateur de l'élément
	 */
	public void waitForElementToBeClickable(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	/**
	 * Attend qu'un WebElement devienne cliquable
	 * Timeout de 20 secondes
	 * 
	 * @param locator WebElement à attendre
	 */
	public void waitForElementToBeClickable(WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	/**
	 * Met en pause l'exécution pendant un nombre de secondes spécifié
	 * 
	 * @param seconds Nombre de secondes à attendre
	 */
	public static void waitFor(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/* ========== MÉTHODES DE SAISIE DE TEXTE ========== */
	
	/**
	 * Efface le contenu d'un champ de saisie
	 * 
	 * @param element Champ à effacer
	 */
	public void clearField(WebElement element) {
		try {
			element.clear();
		} catch (Exception e) {
			log.info(String.format("The following element could not be cleared: [%s]", element.getText()));
		}
	}

	/**
	 * Saisit du texte dans un champ identifié par son localisateur
	 * Efface d'abord le contenu existant
	 * 
	 * @param locatorType Type de localisateur (id, xpath, css, etc.)
	 * @param value Valeur du localisateur
	 * @param text Texte à saisir
	 */
	public void writeText(String locatorType, String value, String text) {
		try {
			By locator;
			locator = locatorValue(locatorType, value);
			WebElement element = driver.findElement(locator);
			clearField(element);
			element.sendKeys(text);
		} catch (NoSuchElementException e) {
			log.info("No Element Found to enter text", e);
		}
	}

	/**
	 * Saisit du texte dans un WebElement
	 * Efface d'abord le contenu existant
	 * 
	 * @param elementAttr Élément dans lequel saisir le texte
	 * @param text Texte à saisir
	 */
	public void writeText(WebElement elementAttr, String text) {
		if (elementAttr.getClass().getName().contains("By")) {
			clearField(elementAttr);
			driver.findElement((By) elementAttr).sendKeys(text);
		} else {
			clearField(elementAttr);
			elementAttr.sendKeys(text);
		}
	}

	/**
	 * Lit et retourne le texte d'un élément
	 * 
	 * @param elementAttr Élément dont on veut lire le texte
	 * @return Texte de l'élément
	 */
	public String readText(WebElement elementAttr) {
		if (elementAttr.getClass().getName().contains("By")) {
			return driver.findElement((By) elementAttr).getText();
		} else {
			return elementAttr.getText();
		}
	}

	/* ========== MÉTHODES D'AUTO-COMPLÉTION ========== */
	
	/**
	 * Gère les champs de saisie avec auto-suggestion
	 * Saisit du texte, attend les suggestions, puis sélectionne l'option souhaitée
	 * 
	 * @param elementWeb Champ de saisie
	 * @param writeText Texte à saisir pour déclencher les suggestions
	 * @param textTo Texte exact de l'option à sélectionner dans la liste
	 * @throws InterruptedException si l'attente est interrompue
	 */
	public void autoSuggest(WebElement elementWeb, String writeText, String textTo) throws InterruptedException {
		// Saisit le texte dans le champ
		elementWeb.sendKeys(writeText);
		// Attend l'apparition des suggestions (3 secondes)
		Thread.sleep(3000);
		waitForElementToBeClickable(elementWeb);
		// Récupère toutes les suggestions (supposées être des éléments <li>)
		List<WebElement> options = driver.findElements(By.tagName("li"));
		// Parcourt les options et clique sur celle qui correspond
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase(textTo)) {
				option.click();
				break;
			}
		}
	}

	/**
	 * Sélectionne une option dans une liste déroulante par son texte
	 * 
	 * @param textTo Texte de l'option à sélectionner
	 * @param elementWeb Élément conteneur de la liste
	 * @param locator Localisateur des options
	 */
	public void OptionWithText(String textTo, WebElement elementWeb, By locator) {
		try {
			WebElement autoOptions = elementWeb;
			// Récupère toutes les options
			List<WebElement> optionsTo = autoOptions.findElements(locator);
			// Cherche et clique sur l'option correspondante
			for (WebElement option : optionsTo) {
				if (option.getText().equals(textTo)) {
					log.info("Trying to : " + textTo);
					option.click();
					break;
				}
			}
		} catch (NoSuchElementException e) {
			log.info(e.getStackTrace());
		} catch (Exception e) {
			log.info(e.getStackTrace());
		}
	}

	/* ========== MÉTHODES DE GESTION DES FRAMES (IFRAMES) ========== */
	
	/**
	 * Bascule vers une iframe et retourne l'élément actif
	 * 
	 * @param driver Instance du WebDriver
	 * @param iframeId ID de l'iframe
	 * @return Élément actif dans l'iframe
	 */
	public WebElement switchToNewWindow(WebDriver driver, String iframeId) {
		driver.switchTo().frame(iframeId);
		return driver.switchTo().activeElement();
	}

	/**
	 * Retourne au contexte principal (sort de toutes les iframes)
	 */
	public void switchToDefaultFrame() {
		driver.switchTo().defaultContent();
	}

	/**
	 * Retourne à l'iframe parente (un niveau au-dessus)
	 */
	public void switchToParentFrame() {
		driver.switchTo().parentFrame();
	}

	/* ========== MÉTHODES DE GESTION DES ONGLETS/FENÊTRES ========== */
	
	/**
	 * Bascule vers l'onglet suivant (index 1)
	 */
	public void switchToNextTab() {
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(1));
	}

	/**
	 * Ferme l'onglet actuel et bascule vers le suivant
	 */
	public void closeAndSwitchToNextTab() {
		driver.close();
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(1));
	}

	/**
	 * Bascule vers l'onglet précédent (index 0)
	 */
	public void switchToPreviousTab() {
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(0));
	}

	/**
	 * Ferme l'onglet actuel et retourne au premier onglet
	 */
	public void closeTabAndReturn() {
		driver.close();
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(0));
	}

	/**
	 * Bascule vers le deuxième onglet et le ferme
	 */
	public void switchToPreviousTabAndClose() {
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(1));
		driver.close();
	}

	/**
	 * Bascule vers une fenêtre en fonction de son titre
	 * 
	 * @param targetTitle Titre de la fenêtre cible
	 */
	public static void switchToWindow(String targetTitle) {
		// Sauvegarde l'identifiant de la fenêtre d'origine
		String origin = Setup.getDriver().getWindowHandle();
		// Parcourt toutes les fenêtres ouvertes
		for (String handle : Setup.getDriver().getWindowHandles()) {
			Setup.getDriver().switchTo().window(handle);
			// Si le titre correspond, reste sur cette fenêtre
			if (Setup.getDriver().getTitle().equals(targetTitle)) {
				return;
			}
		}
		// Si aucune fenêtre ne correspond, retourne à l'origine
		Setup.getDriver().switchTo().window(origin);
	}

	/* ========== MÉTHODES D'INTERACTION AVANCÉES ========== */
	
	/**
	 * Coche un bouton radio
	 * 
	 * @param driver Instance du WebDriver
	 * @param by Localisateur du bouton radio
	 */
	public void checkRadio(WebDriver driver, By by) {
		WebElement inputElement = driver.findElement(by);
		inputElement.click();
	}

	/**
	 * Effectue un survol de souris sur un élément
	 * Utile pour déclencher des menus déroulants ou des tooltips
	 * 
	 * @param elementAttr Élément à survoler
	 */
	public void mouseHover(WebElement elementAttr) {
		Actions actions = new Actions(driver);
		WebElement mouseHover = elementAttr;
		actions.moveToElement(mouseHover).perform();
	}

	/**
	 * Tente de cliquer sur un élément avec plusieurs tentatives
	 * Réessaye toutes les secondes jusqu'au timeout
	 * 
	 * @param element Élément à cliquer
	 * @param timeout Nombre de tentatives (en secondes)
	 */
	public static void clickWithTimeOut(WebElement element, int timeout) {
		for (int i = 0; i < timeout; i++) {
			try {
				element.click();
				return; // Sort si le clic réussit
			} catch (WebDriverException e) {
				waitFor(1); // Attend 1 seconde avant de réessayer
			}
		}
	}

	/* ========== MÉTHODES UTILITAIRES ========== */
	
	/**
	 * Ferme le navigateur et termine la session WebDriver
	 */
	public void closeBrowser() {
		driver.quit();
	}

	/**
	 * Extrait le texte de tous les éléments d'une liste
	 * Ignore les éléments avec texte vide
	 * 
	 * @param list Liste de WebElements
	 * @return Liste des textes des éléments
	 */
	public static List<String> getElementsText(List<WebElement> list) {
		List<String> elemTexts = new ArrayList<>();
		for (WebElement el : list) {
			if (!el.getText().isEmpty()) {
				elemTexts.add(el.getText());
			}
		}
		return elemTexts;
	}

	/**
	 * Trouve les éléments par localisateur et extrait leurs textes
	 * 
	 * @param locator Localisateur des éléments
	 * @return Liste des textes des éléments trouvés
	 */
	public static List<String> getElementsText(By locator) {
		List<WebElement> elems = Setup.getDriver().findElements(locator);
		List<String> elemTexts = new ArrayList<>();
		for (WebElement el : elems) {
			if (!el.getText().isEmpty()) {
				elemTexts.add(el.getText());
			}
		}
		return elemTexts;
	}

	/* ========== MÉTHODES DE CHIFFREMENT ========== */
	
	/**
	 * Encode une chaîne de caractères en Base64
	 * Utile pour chiffrer des mots de passe dans les fichiers de config
	 * 
	 * @param realStr Chaîne à encoder
	 * @return Chaîne encodée en Base64
	 */
	public static String encoderString(String realStr) {
		byte[] encodedStr = Base64.getEncoder().encode(realStr.getBytes());
		return (new String(encodedStr));
	}

	/**
	 * Décode une chaîne Base64 en texte clair
	 * 
	 * @param encodedStr Chaîne encodée en Base64
	 * @return Chaîne décodée (texte clair)
	 */
	public static String decoderString(String encodedStr) {
		byte[] decoderString = Base64.getDecoder().decode(encodedStr.getBytes());
		return (new String(decoderString));
	}

	/* ========== MÉTHODES DE GESTION DES FICHIERS ========== */
	
	/**
	 * Vérifie si une colonne d'un fichier CSV contient une valeur spécifique
	 * 
	 * @param pathToFile Chemin du fichier CSV
	 * @param columnIndex Index de la colonne à vérifier
	 * @param targetValue Valeur recherchée
	 * @return true si la valeur est trouvée, false sinon
	 * @throws IOException Si une erreur d'I/O se produit
	 */
	public boolean columnContainsValue(String pathToFile, int columnIndex, String targetValue) throws IOException {
		Reader in = new FileReader(pathToFile);
		Iterable<CSVRecord> records = CSVFormat.DEFAULT.parse(in);
		// Parcourt toutes les lignes du CSV
		for (CSVRecord record : records) {
			String rowValue = record.get(columnIndex);
			if (targetValue.equals(rowValue))
				return true;
		}
		return false;
	}

	/**
	 * Lit un fichier JSON et retourne un objet JSON à l'index spécifié
	 * Lit le fichier waitConfig.json depuis le répertoire de config
	 * 
	 * @param i Index de l'objet dans le tableau JSON
	 * @return Objet JSONObject à l'index spécifié, null si erreur
	 */
	public JSONObject JsonData(int i) {
		JSONParser parser = new JSONParser();
		try {
			// Parse le fichier JSON
			Object obj = parser.parse(new FileReader("./src/test/resources/configs/waitConfig.json"));
			JSONArray array = (JSONArray) obj;
			// Retourne l'objet à l'index spécifié
			JSONObject jsonObject = (JSONObject) array.get(i);
			return jsonObject;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return null;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		} catch (ParseException e) {
			e.printStackTrace();
			return null;
		}
	}
}