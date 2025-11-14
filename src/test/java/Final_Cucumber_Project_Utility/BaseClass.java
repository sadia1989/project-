package Final_Cucumber_Project_Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static Properties our_pro;
	public static WebDriver driver;
	
	
	public BaseClass() {
		try {
			FileInputStream our_file = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\Final_Cucumber_Project_Config\\Final_Cucumber_Project.properties");
			our_pro = new Properties();
			our_pro.load(our_file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
		
		public void our_browser() {
		String ourAllBrowser =	our_pro.getProperty("Final_Cucumber_Project_Browser1");
		if (ourAllBrowser.equalsIgnoreCase("Chrome")) {
			driver = WebDriverManager.chromedriver().create();
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
			
		}
				
		
		else if(ourAllBrowser.equalsIgnoreCase("IE")) {
			driver = WebDriverManager.iedriver().create();
				
		}
		}
	
		public void our_URL() {
			driver.get(our_pro.getProperty("Final_Cucumber_Project_URL"));
			
			
			
			
		}

}
	
