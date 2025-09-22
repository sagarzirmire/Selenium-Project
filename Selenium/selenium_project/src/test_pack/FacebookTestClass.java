package test_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom_pack.Facebook_Login_POM;

public class FacebookTestClass {

	public static void main(String[] args) {
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.facebook.com/");
		
			
			//object of the login page
			
		Facebook_Login_POM login = new Facebook_Login_POM(driver); //constructor is parameterized of driver reference

		login.entreUsername();
		login.entrePassword();
		login.loginbtn();
		
		
	}

}
