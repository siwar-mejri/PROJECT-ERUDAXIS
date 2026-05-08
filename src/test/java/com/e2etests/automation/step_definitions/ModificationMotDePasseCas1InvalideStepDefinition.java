package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.ModificationMotDePasseCas1InvalidePage;


import io.cucumber.java.en.When;

public class ModificationMotDePasseCas1InvalideStepDefinition {
	

	private ModificationMotDePasseCas1InvalidePage modificationMotDePasseCas1InvalidePage;
	public ModificationMotDePasseCas1InvalideStepDefinition () {
		this.modificationMotDePasseCas1InvalidePage = new ModificationMotDePasseCas1InvalidePage();
	
	}
	@When("saisir le Mot de passe actuel invalide {string}")
	public void saisirLeMotDePasseActuelInvalide(String string) {
	    
	}
	
	}


