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

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class AjouterUnSalairePage {
	private ConfigFileReader configFileReader;
	private WebDriverWait wait;
	private JavascriptExecutor executor;
	/**FindBy**/
	
	@FindBy(how = How.XPATH, using = "//body/div[@id='root']/div[@class='MuiDrawer-root MuiDrawer-docked css-v3kr55']/div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-elevation0 MuiDrawer-paper MuiDrawer-paperAnchorLeft MuiDrawer-paperAnchorDockedLeft css-e1df1o']/ul[@class='MuiList-root MuiList-padding css-zws9p5']/a[3]/li[1]/div[1]")
	public WebElement buttonAdministration;
	
	@FindBy(how = How.XPATH, using = "//span[normalize-space()='Finances']")
	public WebElement buttonFinance;
	 
	@FindBy(how = How.XPATH, using = "//ul[@class='MuiList-root MuiList-padding css-eturh6']//ul[1]//li[1]//div[1]//i[1]")
	public WebElement buttonCharge ;
	
	@FindBy(how = How.XPATH, using = "//a[@href='/administration/finance/gestionCharge/salaires']//li[@class='MuiListItem-root MuiListItem-padding css-zanowv']")
	public WebElement buttonSalaire;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='+Ajouter un Salaire']")
	public WebElement btnAjouterSalaire;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/input[1]")
	public WebElement selectNomPrenom;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/input[1]")
	public WebElement selectStatut;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[4]/div[1]/div[1]/input[1]")
	public WebElement selectDate;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[5]/div[1]/input[1]")
	public WebElement salaireBrute;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[3]/div[1]/form[1]/div[1]/div[1]/div[6]/div[1]/input[1]")
	public WebElement journeeDabsence;
	
	@FindBy(how = How.XPATH, using = "//button[normalize-space()='Ajouter']")
	public WebElement boutonAjouter;
	
	public AjouterUnSalairePage() {
		PageFactory.initElements(Setup.getDriver(),this);	
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
	}
	
	
	/**Methode**/
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("home.url"));	
	}
	public void clickOnAdministartionBtn() {
		buttonAdministration.click();
	}
	public void clickOnFinanceBtn() {
		buttonFinance.click();
	}
	public void clickOnChargeBtn() {
		buttonCharge.click();
	}
	public void clickOnSalaireBtn() {
		buttonSalaire.click();
	}
	public void clickOnBtnAjouterSalaire() {
		wait.until(ExpectedConditions.elementToBeClickable(btnAjouterSalaire)).click();	
	}
	public void fillNomPrenom(String nomPrenom) {
		selectNomPrenom.click();
		selectNomPrenom.sendKeys(nomPrenom);
		selectNomPrenom.sendKeys(Keys.ARROW_DOWN);
		selectNomPrenom.sendKeys(Keys.ENTER);
		 
	}
	public void fillStatut(String statut) {
		selectStatut.sendKeys(statut);
	}
	public void fillDateDembauche(String date) {
		selectDate.sendKeys(date);
	}
	public void fillSalaireBrute(String salaire) {
		salaireBrute.sendKeys(salaire);
	}
	public void fillFraisJourneeDabsence(String frais) {
		journeeDabsence.sendKeys(frais);
	}
	public void clickOnAjouterBtn() {
		boutonAjouter.click();
	}
}
