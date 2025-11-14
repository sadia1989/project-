package Final_Cucumber_Project_Stepdef;

import Final_Cucumber_Project_Actions.RecoveryPageActions;
import Final_Cucumber_Project_Locators.RecoveryPageLocators;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RecoveryPageStepdef {
	
	RecoveryPageActions recoveryPageActions = new RecoveryPageActions();

	
	@When("User enters a valid email {string}")
	public void user_enters_a_valid_email(String string) {
		recoveryPageActions.enterEmail(string);
		
	}

	@When("User clicks on the recover button")
	public void user_clicks_on_the_recover_button() {
		recoveryPageActions.clickRecoverButton();
	   
	}

	@Then("a password reset link should be sent to the user's email")
	public void a_password_reset_link_should_be_sent_to_the_user_s_email() {
		recoveryPageActions.verifySuccessMessage();

	}
}
