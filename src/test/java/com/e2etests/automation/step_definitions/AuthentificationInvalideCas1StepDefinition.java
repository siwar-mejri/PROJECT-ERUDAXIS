package com.e2etests.automation.step_definitions;


import org.junit.Assert;

import com.e2etests.automation.page_objects.AuthentificationInvalideCas1Page;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthentificationInvalideCas1StepDefinition {
	private AuthentificationInvalideCas1Page authentificationInvalideCas1Page  ;
	public AuthentificationInvalideCas1StepDefinition () {
		this.authentificationInvalideCas1Page = new AuthentificationInvalideCas1Page();
	}

	@When("saisir un email non valide {string}")
	public void saisirUnEmailNonValide(String string) {
		authentificationInvalideCas1Page.fillEmail(string);
	}

	@Then("un message informatif s affiche {string}")
	public void unMessageInformatifSAffiche(String text) {
	Assert.assertEquals(authentificationInvalideCas1Page.getAlertText(),text);  
	}

	
}
