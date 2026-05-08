package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.AjouterUnDevisSignePage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjouterUnDevisSigneStepDefinition {
	private AjouterUnDevisSignePage ajouterUnDevisSignePage;
	public AjouterUnDevisSigneStepDefinition (){
	this.ajouterUnDevisSignePage = new AjouterUnDevisSignePage();	
}
	@When("cliquer sur facturation")
	public void cliquerSurFacturation() {
		ajouterUnDevisSignePage.clickOnFacturationsBtn();  
	}
	@When("cliquer sur devis")
	public void cliquerSurDevis() {
		ajouterUnDevisSignePage.clickOnDevisBtn(); 
	}
	@When("cliquer sur le bouton {string}")
	public void cliquerSurLeBouton(String string) {
		ajouterUnDevisSignePage.clickOnNouveauDevisBtn();
	}
	@When("saisir le destinataire {string}")
	public void saisirLeDestinataire(String string) {
		ajouterUnDevisSignePage.clickOnDestinataireBtn(string); 
	}
	@When("saisir Durée de validité en Jours {string}")
	public void saisirDuréeDeValiditéEnJours(String string) {
		ajouterUnDevisSignePage.fillDuree(string);
	}
	@When("selectionner le Devise {string}")
	public void selectionnerLeDevise(String string) {
		ajouterUnDevisSignePage.fillDevise(string);
	}
	@When("selectionner  TVA non applicable")
	public void selectionnerTVANonApplicable() {
		ajouterUnDevisSignePage.clickOnTvaBtn();
	}
	@When("selectionner les Conditions de règlement {string}")
	public void selectionnerLesConditionsDeRèglement(String string) {
		ajouterUnDevisSignePage.fillConditionsDeReglement(string);
	}
	@When("selectionner {string} {int} par mois")
	public void selectionnerParMois(String string, Integer int1) {
		ajouterUnDevisSignePage.fillInteretDeRetard(string);
	}
	@When("selectionner la Modalité de paiement {string}")
	public void selectionnerLaModalitéDePaiement(String string) {
		ajouterUnDevisSignePage.fillModaliteDePaiement(string);
	}
	@When("selectionner Droit de timbre DT {string}")
	public void selectionnerDroitDeTimbreDT(String string) {
		ajouterUnDevisSignePage.fillDroitDeTimbre(string);
	}
	@When("selectionner Retenu à la source RS {string}")
	public void selectionnerRetenuÀLaSourceRS(String string) {
		ajouterUnDevisSignePage.fillRevenueSource(string);
	}
	@When("selectionner État de devis {string}")
	public void selectionnerÉtatDeDevis(String string) {
		ajouterUnDevisSignePage.fillEtatDevis(string);
	}
	@When("selectionner type d article {string}")
	public void selectionnerTypeDArticle(String string) {
		ajouterUnDevisSignePage.fillTypeDarticle(string);
	}
	@When("saisir la quantité {string}")
	public void saisirLaQuantité(String string) {
		ajouterUnDevisSignePage.fillQuantiteArticle(string);
	}
	@When("selectionner Prix HT {string}")
	public void selectionnerPrixHT(String string) {
		ajouterUnDevisSignePage.fillPrixDarticle(string);
	}
	@When("saisir Réduction {string}")
	public void saisirRéduction(String string) {
		ajouterUnDevisSignePage.fillReductionDarticle(string);
	}
	@When("saisir Remise générale en {double}")
	public void saisirRemiseGénéraleEn(Double double1) {
		//ajouterUnDevisSignePage.fillremiseGenealeDarticle(string);
	}
	@When("saisir le Texte d introduction visible sur le devis {string}")
	public void saisirLeTexteDIntroductionVisibleSurLeDevis(String string) {
		ajouterUnDevisSignePage.fillTexteIntroductionDevis(string);
	}
	@When("saisir Pied de page visible sur le devis {string}")
	public void saisirPiedDePageVisibleSurLeDevis(String string) {
		ajouterUnDevisSignePage.fillpiedDePage(string);
	}
	@When("saisir Texte de conclusion visible sur le devis {string}")
	public void saisirTexteDeConclusionVisibleSurLeDevis(String string) {
		ajouterUnDevisSignePage.fillTexteDeConclusion(string);
	}
	@When("saisir Conditions générales de vente visible sur le devis {string}")
	public void saisirConditionsGénéralesDeVenteVisibleSurLeDevis(String string) {
		ajouterUnDevisSignePage.fillConditionsGénérales(string);
	}
	@When("saisir notes\"hhhh\"")
	public void saisirNotesHhhh() {
		ajouterUnDevisSignePage.fillNotesArticle(null);
	}
	@When("cliquer sur le bouton créer le devis")
	public void cliquerSurLeBoutonCréerLeDevis() {
		ajouterUnDevisSignePage.clickOnCreerDevisBtn();
	}
	@When("cliquer sur {string}")
	public void cliquerSur(String string) {
		ajouterUnDevisSignePage.clickOnOkBtn();
	}
	@Then("un document pdf s affiche avec tout les informations")
	public void unDocumentPdfSAfficheAvecToutLesInformations() {
		ajouterUnDevisSignePage.affichageDeFichier();
	}



}
