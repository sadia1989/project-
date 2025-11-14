package Final_Cucumber_Project_Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Final_Cucumber_Project_Utility.BaseClass;

public class RememberMeLocators extends BaseClass {
	
	public RememberMeLocators() {
		PageFactory.initElements(driver, this);	
		
	}
@FindBy(id = "RememberMe")
public WebElement rememberMeCheckbox;

}
