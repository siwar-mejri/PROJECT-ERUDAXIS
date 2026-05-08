package com.e2etests.automation.step_definitions;



import org.junit.Assert;

import com.e2etests.automation.page_objects.AuthentificationValidePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthentificationValideStepDefinition {
	private AuthentificationValidePage authentificationValidePage;
	public AuthentificationValideStepDefinition () {
		this.authentificationValidePage = new AuthentificationValidePage();
	}

	@Given("je me connecte a l application erudaxis")
	public void jeMeConnecteALApplicationErudaxis() {
		authentificationValidePage.goToUrl();
	}
	@When("je saisi l email {string}")
	public void jeSaisiLEmail(String string) {
		authentificationValidePage.fillEmail(string);
	}
	@When("je saisi le password {string}")
	public void jeSaisiLePassword(String string) {
		authentificationValidePage.fillPassword(string); 
	}
	@When("cliquer sur le bouton connecter")
	public void cliquerSurLeBoutonConnecter() {
		authentificationValidePage.clickOnConnectBtn();
	}
	@When("cliquer sur categorie lycee")
	public void cliquerSurCategorieLycee() {
		authentificationValidePage.clickOnCategorieLycee();
	}
	@Then("je suis sur la page d acceuil {string}")
	public void jeSuisSurLaPageDAcceuil(String text) {
		Assert.assertEquals(authentificationValidePage.getCategoryText(),text);
	}



}
