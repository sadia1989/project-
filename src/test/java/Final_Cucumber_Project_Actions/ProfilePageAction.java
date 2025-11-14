package Final_Cucumber_Project_Actions;

import org.testng.Assert;

import Final_Cucumber_Project_Locators.ProfilePageLocators;
import Final_Cucumber_Project_Utility.BaseClass;

public class ProfilePageAction extends BaseClass{
	ProfilePageLocators loc = new ProfilePageLocators();
	
	public void the_user_should_be_in_profile_page() {
		boolean accountLink = loc.myAccountLink.isDisplayed();
		Assert.assertTrue(accountLink);
		
		
		
	}
	

		
		
		
		
		
		}
	

	


	
		
	


