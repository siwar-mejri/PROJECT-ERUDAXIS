package com.e2etests.automation;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;
import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src/spec/features"},
		plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber-report.json",
				  "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
		//tags = ("@authentification_valide"),
		//tags = ("@authentification_invalide_cas1"),
		//tags = ("@authentification_invalide_cas2"),
		//tags = ("@modifier_le_mot_de_passe_cas_valide"),
		//tags = ("@modifier_le_mot_de_passe_cas_invalide"),
		//tags = ("@ajouter_un_nouveau_projet_valide"),
		tags = ("@rechercher_projet_par_filtre"),
		//tags = ("@ajouter_un_salaire"),
		//tags = ("@ajouter_un_devis_signe"),
		//glue = {"com.e2etests.automation.step_definitions"},
		monochrome = true,
		snippets = CAMELCASE
		)


public class RunWebSuiteTest {
	
	

}
