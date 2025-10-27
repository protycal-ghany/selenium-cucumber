package com.automation.e2eTests.utils;

// Importations nécessaires pour le fonctionnement du WebDriver et du logging
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Classe Setup :
 * --------------
 * Cette classe a pour rôle d’**initialiser et de configurer le WebDriver**
 * avant chaque scénario Cucumber.
 *
 * 👉 C’est ici que le navigateur (Chrome, Firefox, Edge) est lancé automatiquement.
 *
 * Elle utilise l’annotation {@code @Before} pour exécuter le code **avant chaque scénario**.
 * Le navigateur à ouvrir est déterminé dynamiquement selon le paramètre système `-Dbrowser`.
 *
 * ✅ Navigateurs pris en charge :
 * - Chrome (par défaut)
 * - Firefox
 * - Edge
 *
 * Si aucun navigateur n’est précisé, Chrome est utilisé par défaut.
 *
 * Un logger est également intégré pour afficher dans la console :
 * - le nom du scénario en cours
 * - les informations sur le navigateur utilisé
 */
public class Setup {

    /** 
     * Instance unique du WebDriver pour tout le scénario.
     * Elle sera partagée entre les différentes classes du test.
     */
    public static WebDriver driver;

    /** 
     * Logger pour suivre les étapes d’exécution dans la console.
     * (ex : démarrage du scénario, initialisation du navigateur, etc.)
     */
    private static final Logger LOGGER = LogManager.getLogger(Setup.class.getName());

    /**
     * Méthode exécutée automatiquement **avant chaque scénario Cucumber**.
     * L’annotation `@Before` fait partie du cycle de vie Cucumber.
     *
     * Elle initialise le navigateur choisi selon le paramètre `-Dbrowser`.
     * Exemple : `mvn test -Dbrowser=firefox`
     *
     * @param scenario → représente le scénario en cours d’exécution (permet d’accéder à son nom, état, etc.)
     * @throws IllegalArgumentException → si le navigateur demandé n’est pas supporté
     */
    @Before
    public void setWebDriver(Scenario scenario) {

        // Affiche dans la console le nom du scénario qui démarre
        LOGGER.info("Démarrage du scénario : " + scenario.getName());

        // Récupération du navigateur choisi via la ligne de commande
        // Exemple : mvn test -Dbrowser=firefox
        String browser = System.getProperty("browser");

        // Si aucun navigateur n’est précisé, Chrome sera utilisé par défaut
        if (browser == null) {
            browser = "chrome";
        }

        // Sélection du navigateur à lancer selon la valeur du paramètre
        switch (browser.toLowerCase()) {

            // 🚀 Cas 1 : Chrome (navigateur par défaut)
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();

                // Liste d’options pour configurer le navigateur
                chromeOptions.addArguments("--start-maximized");             // Ouvre la fenêtre maximisée
                chromeOptions.addArguments("--remote-allow-origins=*");     // Autorise les connexions distantes
                chromeOptions.addArguments("disable-infobars");             // Désactive la barre d’informations
                chromeOptions.addArguments("--disable-extensions");         // Désactive les extensions
                chromeOptions.addArguments("--disable-gpu");                // Désactive l’accélération GPU (Windows)
                chromeOptions.addArguments("--disable-dev-shm-usage");      // Corrige les problèmes de mémoire partagée
                chromeOptions.addArguments("--no-sandbox");                 // Contourne le modèle de sécurité OS
                chromeOptions.addArguments("--disable-logging");            // Supprime les logs inutiles
                chromeOptions.addArguments("--log-level=3");                // Réduit le niveau de logs
                chromeOptions.addArguments("--remote-debugging-pipe");      // Active le débogage distant

                // (Optionnel) Exécution sans interface graphique (mode "headless")
                // chromeOptions.addArguments("--headless=new");

                // Initialisation du WebDriver pour Chrome
                driver = new ChromeDriver(chromeOptions);
                LOGGER.info("Navigateur Chrome initialisé avec succès.");
                break;

            // 🚀 Cas 2 : Firefox
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized"); // Ouvre la fenêtre en grand
                driver = new FirefoxDriver(firefoxOptions);
                LOGGER.info("Navigateur Firefox initialisé avec succès.");
                break;

            // 🚀 Cas 3 : Edge
            case "edge":
                driver = new EdgeDriver();
                LOGGER.info("Navigateur Edge initialisé avec succès.");
                break;

            // 🚫 Cas non supporté
            default:
                throw new IllegalArgumentException("Le navigateur \"" + browser + "\" n’est pas supporté.");
        }
    }

    /**
     * Méthode utilitaire pour récupérer l’instance du WebDriver.
     * Cela permet à d’autres classes (comme les Step Definitions ou les Page Objects)
     * d’utiliser le même driver pour interagir avec le navigateur.
     *
     * @return l’instance active du WebDriver
     */
    public static WebDriver getDriver() {
        return driver;
    }

    /**
     * Méthode utilitaire pour récupérer le logger global.
     * Utile pour centraliser les logs depuis d’autres classes.
     *
     * @return l’instance du logger Log4j2
     */
    public static Logger getLogger() {
        return LOGGER;
    }
}
