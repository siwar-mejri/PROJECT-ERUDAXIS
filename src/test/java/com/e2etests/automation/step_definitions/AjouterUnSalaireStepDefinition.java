package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.AjouterUnSalairePage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjouterUnSalaireStepDefinition {
	

	private AjouterUnSalairePage ajouterUnSalairePage;
	public AjouterUnSalaireStepDefinition () {
		this.ajouterUnSalairePage = new AjouterUnSalairePage();
	}	
	@When("cliquer sur la rubrique Administration")
	public void cliquerSurLaRubriqueAdministration() {
		ajouterUnSalairePage.clickOnAdministartionBtn();
	}
	@When("cliquer sur la rubrique Finances")
	public void cliquerSurLaRubriqueFinances() {
		ajouterUnSalairePage.clickOnFinanceBtn();
	}
	@When("cliquer sur la sous rubrique charges")
	public void cliquerSurLaSousRubriqueCharges() {
		ajouterUnSalairePage.clickOnChargeBtn();
	}
	@When("cliquer sur la sous rubrique salaires")
	public void cliquerSurLaSousRubriqueSalaires() {
		ajouterUnSalairePage.clickOnSalaireBtn();
	}
	@When("cliquer sur le bouton Ajouter un salaire")
	public void cliquerSurLeBoutonAjouterUnSalaire() {
	    ajouterUnSalairePage.clickOnBtnAjouterSalaire();
	}
	@When("selectionner le nom et prenom {string}")
	public void selectionnerLeNomEtPrenom(String string) {
		ajouterUnSalairePage.fillNomPrenom(string);
	}
	@When("selectionner le status {string}")
	public void selectionnerLeStatus(String string) {
		ajouterUnSalairePage.fillStatut(string);
	}
	@When("saisir la Date dembauche {string}")
	public void saisirLaDateDembauche(String string) {
		ajouterUnSalairePage.fillDateDembauche(string);
	}
	@When("saisir le salaire brute {string}")
	public void saisirLeSalaireBrute(String string) {
		ajouterUnSalairePage.fillSalaireBrute(string);
	}
	@When("saisir leFrais d une journee d absence {string}")
	public void saisirLeFraisDUneJourneeDAbsence(String string) {
		ajouterUnSalairePage.fillFraisJourneeDabsence(string);
	}
	@Then("cliquer sur le bouton ajouter")
	public void cliquerSurLeBoutonAjouter() {
		ajouterUnSalairePage.clickOnAjouterBtn();
	}



}
