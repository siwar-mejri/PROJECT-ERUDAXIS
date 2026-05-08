package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;



public class AuthentificationValidePage {
	private ConfigFileReader configFileReader;
	private WebDriverWait wait;
	/**Findby**/

	@FindBy(how = How.ID, using = "sign-in-email-input")
	public WebElement email;

	@FindBy(how = How.ID, using = "sign-in-password-input")
	public WebElement password;

	@FindBy(how = How.XPATH, using = "//button[@id='sign-in-button']")
	public WebElement button;

	@FindBy(how = How.XPATH, using = "//h6[normalize-space()='lycee']")
	public WebElement categorieLyceeBtn;

	@FindBy(how = How.XPATH, using = "//p[@aria-label='lycee']")
	public WebElement categorieLycee;

	public AuthentificationValidePage() {
		PageFactory.initElements(Setup.getDriver(),this);
		this.configFileReader = new ConfigFileReader();	
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
	}

	/**Methods**/
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("home.url"));	
	}
	public void fillEmail(String mail) {
		email.sendKeys(mail);
	}
	public void fillPassword(String psw) {
		password.sendKeys(psw);
	}
	public void clickOnConnectBtn() {
		button.click();
	}
	public void clickOnCategorieLycee() {
		wait.until(ExpectedConditions.elementToBeClickable(categorieLyceeBtn)).click();
		
	}
	public String getCategoryText() {
		return wait.until(ExpectedConditions.elementToBeClickable(categorieLycee)).getText();
	}

}
