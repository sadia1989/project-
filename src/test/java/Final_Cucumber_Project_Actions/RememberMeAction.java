package Final_Cucumber_Project_Actions;

import Final_Cucumber_Project_Locators.LoginLocators;
import Final_Cucumber_Project_Locators.RememberMeLocators;
import Final_Cucumber_Project_Utility.BaseClass;

public class RememberMeAction extends BaseClass {
	RememberMeLocators rememberMeLocators = new RememberMeLocators();
	LoginLocators loginLocators = new LoginLocators();
	
	public RememberMeAction() {
		
	}
	public void clickRememberMeCheckbox() {
		rememberMeLocators.rememberMeCheckbox.click();
		
	}
	public void performLoginWithRememberMe (String email, String password) {
		
		loginLocators.loginLink.click();
		loginLocators.email.sendKeys(our_pro.getProperty("UserName2"));
		loginLocators.password.sendKeys(our_pro.getProperty("Password2"));
		rememberMeLocators.rememberMeCheckbox.click();
		loginLocators.loginButton.click();
		
		
		
	
}

}
