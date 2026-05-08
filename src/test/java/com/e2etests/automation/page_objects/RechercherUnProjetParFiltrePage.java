package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.utils.Setup;

public class RechercherUnProjetParFiltrePage {
	private WebDriverWait wait;
	/**FindBy**/
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Titre de projet...']")
	public WebElement titreDeProjet;
	
	@FindBy(how = How.XPATH, using = "//tbody/tr[1]/td[1]")
	public WebElement titreAfficher;
	
	public WebElement btnAjouterProjet; 
	public RechercherUnProjetParFiltrePage () {
		PageFactory.initElements(Setup.getDriver(),this);
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
	}
	
	/**Methode**/
	
	public void fillTitre(String title) {
		titreDeProjet.sendKeys(title);
	}
	
	public String getText() {
		return wait.until(ExpectedConditions.visibilityOf(titreAfficher)).getText();
	}
}
