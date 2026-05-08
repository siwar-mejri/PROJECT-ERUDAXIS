package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.AjouterUnNouveauProjetValidePage;
import com.e2etests.automation.page_objects.AuthentificationValidePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjouterUnNouveauProjetValideStepDefinition {
	private AjouterUnNouveauProjetValidePage ajouterUnNouveauProjetValidePage;
	public AjouterUnNouveauProjetValideStepDefinition () {
		this.ajouterUnNouveauProjetValidePage = new AjouterUnNouveauProjetValidePage();
	}
	
	@When("cliquer sur la rubrique gestion de projet")
	public void cliquerSurLaRubriqueGestionDeProjet() {
		ajouterUnNouveauProjetValidePage.clickOnRubriqueGestionDeProjet();
	}
	
	@When("cliquer sur le bouton AJOUTER PROJET")
	public void cliquerSurLeBoutonAJOUTERPROJET() {
		ajouterUnNouveauProjetValidePage.clickOnBtnAjouterProjet();
	}
	
	@When("saisir le titre de projet {string}")
	public void saisirLeTitreDeProjet(String string) {
		ajouterUnNouveauProjetValidePage.fillTitre(string);
	}
	@When("selectionner collaborateurs {string}")
	public void selectionnerCollaborateurs(String string) {
		ajouterUnNouveauProjetValidePage.fillCollaborateurs(string);
	}
	@When("selectionner Responsable {string}")
	public void selectionnerResponsable(String string) {
		ajouterUnNouveauProjetValidePage.fillResponsable(string);
	}
	@When("saisir le text dans Description {string}")
	public void saisirLeTextDansDescription(String string) {
		ajouterUnNouveauProjetValidePage.fillDescription(string);
	}
	@When("cliquer sur le button {string}")
	public void cliquerSurLeButton(String string) {
		ajouterUnNouveauProjetValidePage.clickOnAjouterButton();
	}
	@Then("cliquer sur {string} dans le pop up")
	public void cliquerSurDansLePopUp(String alert) {
		Assert.assertEquals(ajouterUnNouveauProjetValidePage.getTableText(),alert);
	}
}
