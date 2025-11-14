package Final_Cucumber_Project_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Final_Cucumber_Project_Locators.LoginLocators;
import Final_Cucumber_Project_Locators.RecoveryPageLocators;
import Final_Cucumber_Project_Utility.BaseClass;

public class LoginPageAction extends BaseClass{

	LoginLocators loc = new LoginLocators();
	RecoveryPageLocators link = new RecoveryPageLocators();
		
		public void login (String U, String P) {
	
		loc.loginLink.click();
		loc.email.clear();
		loc.email.sendKeys(U);
		loc.password.clear();
		loc.password.sendKeys(P);
		loc.loginButton.click();
		
		}
		public void verifyErrorMessage() throws Exception {
			Thread.sleep(1000);//small pause before waiting 
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Email-error")));
			
			wait.until(ExpectedConditions.visibilityOf(loc.wrongEmailError));//wait for the element to exist
			
			boolean isErrordisplayed = loc.wrongEmailError.isDisplayed();
			Assert.assertTrue(isErrordisplayed);
			System.out.print(isErrordisplayed);
			
		}
		
		public void forgotPassword () {
		link.forgotPasswordLink.click();
		
			
		}
		public void clickLoginButton() {
			loc.loginButton.click();
		}
			
		}
		

		