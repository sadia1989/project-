package Final_Cucumber_Project_Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Final_Cucumber_Project_Utility.BaseClass;

public class ProfilePageLocators extends BaseClass {
	
	public ProfilePageLocators () {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "My account")
	public WebElement myAccountLink;
	
	
	
	
	
	}

	
