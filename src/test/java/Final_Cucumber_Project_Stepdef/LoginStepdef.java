package Final_Cucumber_Project_Stepdef;

import Final_Cucumber_Project_Actions.LoginPageAction;
import Final_Cucumber_Project_Actions.ProfilePageAction;
import Final_Cucumber_Project_Utility.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepdef extends BaseClass{
	 LoginPageAction  loginPageAction = new  LoginPageAction();
	 ProfilePageAction profilePageAction = new ProfilePageAction();
	
	@Given("the user is on the login {string} page")
	public void the_user_is_on_the_login_page(String URL) {
		our_URL();
		
	    }

	@When("the user enters valid username and password")
	public void the_user_enters_valid_username_and_password() {
		loginPageAction.login(our_pro.getProperty("UserName2"), our_pro.getProperty("Password1"));
		
	}
	
	@When("User enters invalid username and password")
	public void user_enters_invalid_username_and_password() {
		loginPageAction.login(our_pro.getProperty("UserName2"), our_pro.getProperty("Password2"));
	
	    }
	
	@When("clicks on the login button")
	public void clicks_on_the_login_button() {
		loginPageAction.clickLoginButton();
		
	   
	}
	
	@Then("the user should be in profile page")
	public void the_user_should_be_in_profile_page() {
		profilePageAction.the_user_should_be_in_profile_page();
	
		
	   }
	@Then("User should see an error message")
	public void user_should_see_an_error_message() throws Exception{
	loginPageAction.verifyErrorMessage();
	}
		@When("User clicks on the {string} link")
	public void user_clicks_on_the_link(String string) {
		loginPageAction.forgotPassword();
		
	   
	}
	
}



	
	   
	



