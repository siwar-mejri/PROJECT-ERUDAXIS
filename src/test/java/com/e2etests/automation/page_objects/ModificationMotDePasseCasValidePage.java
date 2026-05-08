package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.e2etests.automation.utils.Setup;


public class ModificationMotDePasseCasValidePage {

	private WebDriverWait wait;	
	private JavascriptExecutor executor;
/**FindBy**/
	@FindBy(how = How.XPATH, using = "//img[@alt='profile-image']")
	public WebElement utilisateur;
	
	@FindBy(how = How.XPATH, using = "//div[@class='MuiBox-root css-7d48jc']//div[@class='MuiBox-root css-1rr4qq7']")
	public WebElement btnParametre;
	
	@FindBy(how = How.XPATH, using = "//a[normalize-space()='mot de passe']")
	public WebElement btnMotDePasse;
	
	@FindBy(how = How.XPATH, using = "//div[@label='Mot de passe actuel']//input[@id='nv-mot-de-passe']")
	public WebElement passwordActuel;
	
	@FindBy(how = How.XPATH, using = "//div[@label='Nouveau mot de passe']//input[@id='nv-mot-de-passe']")
	public WebElement nvMotDePasse;
	
	@FindBy(how = How.ID, using = "cofirm-mot-de-passe")
	public WebElement confirmMotDePasse;
	
	@FindBy(how = How.XPATH, using = "//button[@id='btn-change-pass']")
	public WebElement btnConfirm;
	
	@FindBy(how = How.ID, using = "swal2-title")
	public WebElement popUP;
	
	public ModificationMotDePasseCasValidePage(){
		PageFactory.initElements(Setup.getDriver(),this);
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
		this.executor = (JavascriptExecutor) Setup.getDriver();
		
	}
	
	
/**Method**/
	
	public void iconeUtilisateur() {
		wait.until(ExpectedConditions.elementToBeClickable(utilisateur)).click();
		}
	public void boutonParametre() {
		btnParametre.click();
	}
	public void boutonMotDePasse() {
		wait.until(ExpectedConditions.elementToBeClickable(btnMotDePasse)).click();
		
	}
	public void fillMotDePasseActuel(String actuelPsw) {
		executor.executeScript("arguments[0].scrollIntoView();",passwordActuel);	
		passwordActuel.sendKeys(actuelPsw);
	}
	public void fillNouveauMotDePasse(String nouveauPsw) {
		nvMotDePasse.sendKeys(nouveauPsw);
	}
	public void fillConfirmMotDePasse(String confirmPsw) {
		confirmMotDePasse.sendKeys(confirmPsw);
	}
	public void boutonChangerLeMotDePasse() {
		executor.executeScript("arguments[0].scrollIntoView();",btnConfirm);
		btnConfirm.click();
	}
	public String getAlertText() {
		return wait.until(ExpectedConditions.visibilityOf(popUP)).getText();
	}
}
