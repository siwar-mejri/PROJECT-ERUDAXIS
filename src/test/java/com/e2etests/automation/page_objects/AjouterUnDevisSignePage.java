package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class AjouterUnDevisSignePage {
	private ConfigFileReader configFileReader;
	private Actions action;
	
	private WebDriverWait wait;
	private JavascriptExecutor executor;
	/**FindBy**/ 
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[1]/div[1]/ul[1]/a[3]/div[1]/div[1]/div[1]/ul[1]/div[1]/div[1]/div[1]/ul[2]/li[1]/div[1]")
	public WebElement rubriqueFacturations;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[1]/div[1]/ul[1]/a[3]/div[1]/div[1]/div[1]/ul[1]/div[1]/div[1]/div[1]/ul[2]/div[1]/div[1]/div[1]/a[1]/li[1]/div[1]")
	public WebElement sousRubriqueDevis;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[1]/a[1]/div[1]/div[1]/div[1]/span[1]/*[name()='svg'][1]")
	public WebElement nouveauDevis ;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[2]/div[1]/div[1]/div[1]")
	public WebElement destinataire ;

	@FindBy(how = How.XPATH, using = "//div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 MuiGrid-grid-sm-4 css-ql0jfo']//input[@value='0']")
	public WebElement dureeJours ;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[5]/div[1]/div[2]/div[1]/div[1]")
	public WebElement devise ;
	
	@FindBy(how = How.XPATH, using = "//span[@class='MuiSwitch-track css-1vchil']")
	public static WebElement tva;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[8]/div[1]/div[2]/div[1]/div[2]/div[1]/*[name()='svg'][1]")
	public static WebElement conditionReglement;
	
	@FindBy(how = How.ID, using = "react-select-5-input")
	public WebElement interetRetard ;
	
	@FindBy(how = How.ID, using = "react-select-6-input")
	public WebElement modalitePaiement ;

	@FindBy(how = How.ID, using = "react-select-26-input")
	public WebElement droitTimbre ;
	
	@FindBy(how = How.ID, using = "react-select-35-input")
	public WebElement revenueSource ;
	
	@FindBy(how = How.ID, using = "react-select-9-input")
	public WebElement etatDevis ;
	
	@FindBy(how = How.ID, using = "react-select-38-input")
	public WebElement typeArticle;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[26]/div[2]/input[1]")
	public WebElement quantiteArticle;
	
	@FindBy(how = How.ID, using = "//div[27]//div[2]//input[1]")
	public WebElement prixArticle;
	
	@FindBy(how = How.ID, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[29]/div[2]/input[1]")
	public WebElement reductionArticle;
	
	@FindBy(how = How.ID, using = "//div[@class='MuiBox-root css-0']//input[@value='0']")
	public WebElement remiseGeneale;
	
	@FindBy(how = How.ID, using = "//input[@placeholder=\"Texte d'introduction (visible sur le devis)\"]")
	public WebElement texteIntroduction;
	
	@FindBy(how = How.ID, using = "//input[@placeholder='Pied de page (visible sur le devis)']")
	public WebElement piedDePage;
	
	@FindBy(how = How.ID, using = "//input[@placeholder='Texte de conclusion (visible sur le devis)']")
	public WebElement texteConclusion;
	
	@FindBy(how = How.ID, using = "//input[@placeholder='Conditions générales de vente (visible sur le devis)']")
	public WebElement conditionsGénérales ;
	
	@FindBy(how = How.ID, using = "//input[@placeholder='notes']")
	public WebElement note ;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='Créer le devis']")
	public WebElement creerDevis ;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='ok']")
	public WebElement boutonOk ;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]")
	public WebElement fichierPdf ;
	
	public AjouterUnDevisSignePage() {
		PageFactory.initElements(Setup.getDriver(),this);
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
		this.executor = (JavascriptExecutor) Setup.getDriver();
		this.action = new Actions(Setup.getDriver());
	}
	
/**Methode**/
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("home.url"));	
	}
	public void clickOnFacturationsBtn() {
	rubriqueFacturations.click();
	}
	public void clickOnDevisBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(sousRubriqueDevis)).click();
	
	}
	public void clickOnNouveauDevisBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(nouveauDevis)).click();
	}
	public void clickOnDestinataireBtn(String desc) {
		wait.until(ExpectedConditions.elementToBeClickable(destinataire)).click();
		
		//destinataire.sendKeys(desc);
		//destinataire.sendKeys(Keys.ARROW_DOWN);
		//destinataire.sendKeys(Keys.ENTER);
	}
	public void fillDuree(String duree) {
		dureeJours.click();
		dureeJours.sendKeys(Keys.DELETE);
		dureeJours.sendKeys(duree);
	}
	public void fillDevise(String ds) {
		//wait.until(ExpectedConditions.elementToBeClickable(devise)).sendKeys(ds);
		//devise.sendKeys(ds);	
	}
	public void clickOnTvaBtn() {
		//wait.until(ExpectedConditions.elementToBeClickable(tva)).click();
		//tva.click();
	}
	public void fillConditionsDeReglement(String condition) {
		executor.executeScript("arguments[0].scrollIntoView();",conditionReglement);
		wait.until(ExpectedConditions.elementToBeClickable(conditionReglement)).sendKeys(condition);
		//conditionReglement.sendKeys(condition);
		conditionReglement.sendKeys(Keys.ARROW_DOWN);
		conditionReglement.sendKeys(Keys.ENTER);
		
	}
	public void fillInteretDeRetard(String interet) {
	interetRetard.sendKeys(interet);
	}
	public void fillModaliteDePaiement(String paiement) {
	modalitePaiement.sendKeys(paiement);
	}
	public void fillDroitDeTimbre(String timbre) {
	droitTimbre.sendKeys(timbre);
	}
	public void fillRevenueSource(String revenu ) {
	revenueSource.sendKeys(revenu);
	}
	public void fillEtatDevis(String etatD) {
	etatDevis.sendKeys(etatD);
	}
	public void fillTypeDarticle(String typeA) {
	typeArticle.sendKeys(typeA);
	}
	public void fillQuantiteArticle(String quantiteA) {
	quantiteArticle.sendKeys(quantiteA);
	}
	public void fillPrixDarticle(String prixA) {
	prixArticle.sendKeys(prixA);
	}
	public void fillReductionDarticle(String reductionA) {
	reductionArticle.sendKeys(reductionA);
	}
	public void fillremiseGenealeDarticle(String remiseG) {
	//remiseGeneale.sendKeys(remiseG);
	}
	public void fillTexteIntroductionDevis(String textD) {
	texteIntroduction.sendKeys(textD);
	}
	public void fillpiedDePage(String piedP) {
	piedDePage.sendKeys(piedP);
	}
	public void fillTexteDeConclusion(String textC) {
	texteConclusion.sendKeys(textC);
	}
	public void fillConditionsGénérales(String conditionG) {
	conditionsGénérales.sendKeys(conditionG);
	}
	public void fillNotesArticle(String noteA) {
	note.sendKeys(noteA);
	}
	public void clickOnCreerDevisBtn() {
	creerDevis.click();
	}
	public void clickOnOkBtn() {
	boutonOk.click();
	}
	public void affichageDeFichier() {
	wait.until(ExpectedConditions.visibilityOf(fichierPdf));
	}
	
	
}