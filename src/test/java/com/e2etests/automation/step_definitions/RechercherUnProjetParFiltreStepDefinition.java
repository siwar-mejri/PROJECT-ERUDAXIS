package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.RechercherUnProjetParFiltrePage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RechercherUnProjetParFiltreStepDefinition {
	private RechercherUnProjetParFiltrePage rechercherUnProjetParFiltrePage;
	public RechercherUnProjetParFiltreStepDefinition () {
		this.rechercherUnProjetParFiltrePage = new RechercherUnProjetParFiltrePage();
	}
	@When("saisir un titre de projet {string}")
	public void saisirUnTitreDeProjet(String string) {
		rechercherUnProjetParFiltrePage.fillTitre(string);
	}
	@Then("le titre de projet saffiche")
	public void leTitreDeProjetSaffiche() {
		rechercherUnProjetParFiltrePage.getText();  
	}



}
