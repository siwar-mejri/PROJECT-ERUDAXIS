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




public class ModificationMotDePasseCas1InvalidePage {
	private WebDriverWait wait;	
	private JavascriptExecutor executor;
	
//**FindBy**//
	@FindBy(how = How.XPATH, using = "//div[@class='MuiInputBase-root MuiInputBase-colorPrimary Mui-focused css-ii3hj0']//input[@id='nv-mot-de-passe']")
	public WebElement motDePasseInvalide;
	
	
	public ModificationMotDePasseCas1InvalidePage(){
		PageFactory.initElements(Setup.getDriver(),this);
		this.wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(30));
		this.executor = (JavascriptExecutor) Setup.getDriver();
	}
	
	//**METHODE**//
	public void fillMotDePasseInvalide(String pswInvalide) {
		executor.executeScript("arguments[0].scrollIntoView();",motDePasseInvalide);
		motDePasseInvalide.sendKeys(pswInvalide);
		 
	}
	
	
}
