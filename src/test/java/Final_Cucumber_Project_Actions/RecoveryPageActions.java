package Final_Cucumber_Project_Actions;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Final_Cucumber_Project_Locators.RecoveryPageLocators;
import Final_Cucumber_Project_Utility.BaseClass;

public class RecoveryPageActions extends BaseClass{
	
	RecoveryPageLocators recoveryPageLocators = new RecoveryPageLocators();

	public void enterEmail (String email) {
		recoveryPageLocators.emailField.sendKeys(our_pro.getProperty("UserName3"));
	}
		
	public void clickRecoverButton() {
		recoveryPageLocators.recoverButton.click();
	}

		public void verifySuccessMessage () {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(recoveryPageLocators.successMessage));
	boolean vMessage = recoveryPageLocators.successMessage.isDisplayed();
		Assert.assertTrue(vMessage);
		
		
		
		
		
	}
}
