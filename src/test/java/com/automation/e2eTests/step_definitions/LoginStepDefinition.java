package com.automation.e2eTests.step_definitions;

import com.automation.e2eTests.page_objects.LoginPage;
import com.automation.e2eTests.utils.ConfigFileReader;
import com.automation.e2eTests.utils.SeleniumUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {

    public SeleniumUtils seleniumUtils;
    public ConfigFileReader configFileReader;
    public LoginPage loginPage;

    public LoginStepDefinition() {
        seleniumUtils = new SeleniumUtils();
        configFileReader = new ConfigFileReader();
        loginPage = new LoginPage();
    }

    @Given("Je me connecte sur le site proservices")
    public void jeMeConnecteSurLeSiteProservices() {
        seleniumUtils.get(configFileReader.getProperties("home.url"));
    }

    @When("Je saisis l'adresse mail")
    public void jeSaisisLAdresseMail() {
        seleniumUtils.writeText(LoginPage.getUsername(), configFileReader.getProperties("home.username"));
    }

    @When("Je saisis le mot de passe")
    public void jeSaisisLeMotDePasse() {
        seleniumUtils.writeText(LoginPage.getPassword(), configFileReader.getProperties("home.password"));
    }
    
    @When("Je clique sur le bouton se connecter")
    public void jeCliqueSurLeBoutonSeConnecter() throws InterruptedException {
        seleniumUtils.click(LoginPage.getBtnLogin());
    }

    @Then("Je me redirige vers la page Home {string}")
    public void jeMeRedirigeVersLaPageHome(String pageTitle) throws InterruptedException {
    	Thread.sleep(5000);
    }
    /*LOGOUT*/
    
    @When("Je clique sur le menu en haut à gauche")
    public void jeCliqueSurLeMenuEnHautÀGauche() {
    	seleniumUtils.click(LoginPage.getMenuList());
    }
    @When("Je clique sur se déconnecter")
    public void jeCliqueSurSeDéconnecter() {
    	seleniumUtils.click(LoginPage.getBtnDeconnecter());

    }
    @Then("Je me redirige vers la page de connexion {string}")
    public void jeMeRedirigeVersLaPageDeConnexion(String string) {
       
    }

}