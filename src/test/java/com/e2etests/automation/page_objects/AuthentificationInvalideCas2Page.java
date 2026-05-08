package com.e2etests.automation.page_objects;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import com.e2etests.automation.utils.Setup;

public class AuthentificationInvalideCas2Page {
	
	/**FindBy**/
	@FindBy(how = How.ID, using = "sign-in-password-input")
	public WebElement password;
	public AuthentificationInvalideCas2Page() {
		PageFactory.initElements(Setup.getDriver(),this);
		
	}
	/**Method**/
	public void fillPassword(String psd) {
		password.sendKeys(psd);
	}
	
}
