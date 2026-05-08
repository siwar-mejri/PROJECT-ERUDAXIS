package com.e2etests.automation.step_definitions;
import org.junit.Assert;

import com.e2etests.automation.page_objects.ModificationMotDePasseCasValidePage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ModificationMotDePasseCasValideStepDefinition {
	
	private ModificationMotDePasseCasValidePage modificationMotDePasseCasValidePage;
	public ModificationMotDePasseCasValideStepDefinition () {
		this.modificationMotDePasseCasValidePage = new ModificationMotDePasseCasValidePage();
	}
	@When("cliquer sur l icone utilisateur")
	public void cliquerSurLIconeUtilisateur() {
		modificationMotDePasseCasValidePage.iconeUtilisateur();
	}
	@When("cliquer sur le bouton Paramétres")
	public void cliquerSurLeBoutonParamétres() {
		modificationMotDePasseCasValidePage.boutonParametre();
	}
	@When("cliquer sur le bouton Mot De Passe")
	public void cliquerSurLeBoutonMotDePasse() {
		modificationMotDePasseCasValidePage.boutonMotDePasse() ;
	}
	@When("saisir le Mot de passe actuel valide {string}")
	public void saisirLeMotDePasseActuelValide(String string) {
		modificationMotDePasseCasValidePage.fillMotDePasseActuel(string);
	}
	@When("saisir Nouveau Mot de passe valide {string}")
	public void saisirNouveauMotDePasseValide(String string) {
		modificationMotDePasseCasValidePage.fillNouveauMotDePasse(string);
	}
	@When("saisir Confirmer votre mot de passe {string}")
	public void saisirConfirmerVotreMotDePasse(String string) {
		modificationMotDePasseCasValidePage.fillConfirmMotDePasse(string);
	}
	@When("cliquer sur le boutton confirmer")
	public void cliquerSurLeBouttonConfirmer() {
		modificationMotDePasseCasValidePage.boutonChangerLeMotDePasse();
	}
	@Then("un popup s affiche {string}")
	public void unPopupSAffiche(String text) {
		Assert.assertEquals(modificationMotDePasseCasValidePage.getAlertText(),text);
	
	}

	
}
