package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.e2etests.automation.utils.Setup;

public class AjouterUnNouveauProjetValidePage {
	private WebDriverWait wait;
	private JavascriptExecutor executor;
/**FindBy**/ 
	@FindBy(how = How.XPATH, using = "//a[@href='/suiviTache/ListeProjet']//li[@class='MuiListItem-root MuiListItem-padding css-1dft1f']//div[@class='MuiBox-root css-bto76g']")
	public WebElement gestionDeProjet;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='+Ajouter Projet']")
	public WebElement btnAjouterProjet; 
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Titre De Projet']")
	public WebElement titre;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/input[1]")
	public WebElement collaborateurs;
	
	@FindBy(how = How.XPATH, using = "(//span[@class='MuiChip-label MuiChip-labelMedium css-9iedg7'])[1]")
	public WebElement collab_ajout;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/div[1]/div[1]/input[1]")
	public WebElement responsable; 
	
	@FindBy(how = How.XPATH, using = "//textarea[@placeholder='Description']")
	public WebElement description;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='Ajouter']")
	public WebElement btnAjouter;
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Titre de projet...']")
	public WebElement search_input;
	
	@FindBy(how = How.XPATH, using = "(//tbody)[1]")
	public WebElement table_projet;
	

	public AjouterUnNouveauProjetValidePage() {
		PageFactory.initElements(Setup.getDriver(),this);
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
		this.executor = (JavascriptExecutor) Setup.getDriver();
	}
	
/**Methode**/

	public void clickOnRubriqueGestionDeProjet() {

		wait.until(ExpectedConditions.elementToBeClickable(gestionDeProjet)).click();
	}
	
	public void clickOnBtnAjouterProjet() {
		wait.until(ExpectedConditions.elementToBeClickable(btnAjouterProjet)).click();
		
	}
	
	public void fillTitre(String title) {
		titre.sendKeys(title);
	}
	
	public void fillCollaborateurs(String collab) {
		collab_ajout.click();
		collaborateurs.sendKeys(collab);
		collaborateurs.sendKeys(Keys.ARROW_DOWN);
		collaborateurs.sendKeys(Keys.ENTER);
		
	}
	
	public void fillResponsable(String resp) {
		responsable.click();
		responsable.sendKeys(resp);
		responsable.sendKeys(Keys.ARROW_DOWN);
		responsable.sendKeys(Keys.ENTER);
	}

	
	public void fillDescription(String desc) {
		description.sendKeys(desc);
	}
	public void clickOnAjouterButton() {
		btnAjouter.click();
	}
	public void fillTitleSearch(String title) {
		search_input.sendKeys(title);
	}

	public String getTableText() {
		return wait.until(ExpectedConditions.visibilityOf(table_projet)).getText();
	}

}

