@CreateTicket @smoktest
Feature: Authentification
  En tant qu'utilisateur je souhaite creer un ticket

  Background:
    Given Je me connecte sur le site proservices
    When Je saisis l'adresse mail
    And Je saisis le mot de passe
    And Je clique sur le bouton se connecter

  @Before @After
  Scenario: Je souhaite creer un ticket
    Then Je clique sur le bouton creation ticket
