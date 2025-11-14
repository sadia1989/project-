package Final_Cucumber_Project_TestRunner;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Final_Cucumber_Project_Utility.BaseClass;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/resources/Final_Cucumber_Project_Features"},
plugin = {"pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},// HTML report/test result 
glue = {"Final_Cucumber_Project_Stepdef"},tags = "")

public class Final_Cucumber_Project_TestRunner extends AbstractTestNGCucumberTests {
	
	BaseClass our_Test = new BaseClass();
	@BeforeTest
	public void our_Session_Start() {
		our_Test.our_browser();
	}
	
	@AfterTest
	public void our_Session_End () throws Exception {
		Thread.sleep(50000);
		our_Test.driver.quit();
		
		
	}
	
}



