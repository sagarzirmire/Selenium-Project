package test_pack;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom_pack.Naukri_login_POM;

public class NaukriTestClass {

	public static void main(String[] args) {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			
			driver.get("https://www.naukri.com/");
		     
		    driver.manage().window().maximize();
		    
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			Naukri_login_POM profile= new Naukri_login_POM(driver);
			
		   profile.firstloginbtn();
		   profile.naukriusername();
		   profile.naukripassword();
		   profile.secondloginbtn();
	}

}
