package Final_Cucumber_Project_Stepdef;

import Final_Cucumber_Project_Locators.LoginLocators;
import Final_Cucumber_Project_Locators.RememberMeLocators;
import Final_Cucumber_Project_Utility.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RememberMeStepdef extends BaseClass{
	RememberMeLocators rememberMeLocators = new RememberMeLocators();
	LoginLocators loginLocators = new LoginLocators();
	
	public RememberMeStepdef() {
		
		}

		@When("User clicks on the {string} checkbox")
		public void user_clicks_on_the_checkbox(String string) {
			rememberMeLocators.rememberMeCheckbox.click();
			System.out.println("User clicked the 'Remember Me' checkbox");
		   
		}

		@Then("session should persist even after closing and reopening the browser")
		public void session_should_persist_even_after_closing_and_reopening_the_browser() {
			System.out.println("Closing browser to simulate session end");
			driver.quit();
			
			System.out.println("Reopening browser");
			our_browser();
			our_URL();
			
			String rememberedEmail = loginLocators.email.getAttribute("Username2");
			String rememberedPassword = loginLocators.password.getAttribute("Password2");
			
		
		
		
			
		   
		}

	}


