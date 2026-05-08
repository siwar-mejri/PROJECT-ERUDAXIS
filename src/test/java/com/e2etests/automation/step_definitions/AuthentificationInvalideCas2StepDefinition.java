package com.e2etests.automation.step_definitions;
import com.e2etests.automation.page_objects.AuthentificationInvalideCas2Page;
import io.cucumber.java.en.When;

public class AuthentificationInvalideCas2StepDefinition {
	private AuthentificationInvalideCas2Page authentificationInvalideCas2Page  ;
	public AuthentificationInvalideCas2StepDefinition () {
		this.authentificationInvalideCas2Page = new AuthentificationInvalideCas2Page();
	
	}
	@When("je saisi un password invalide {string}")
	public void jeSaisiUnPasswordInvalide(String string) {
		authentificationInvalideCas2Page.fillPassword(string);
	}



}
