package Testing_Assignment;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Drivermethods {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.driver.chrome", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		
		WebDriver driver= new ChromeDriver();
		
		
		// implicit wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		
		//lauch the browser
		driver.get("https://cetcell.mahacet.org");
		
		//maximize the window
		driver.manage().window().maximize();
		
		//minimize the window
		
		driver.manage().window().minimize();
		
		// get the current url of the webpage
		
		String acturl =driver.getCurrentUrl();
		System.out.println(acturl);
		
		String expurl="https://cetcell.mahacet.org/";
		
		if(acturl.equals(expurl)) {
			
		System.out.println("URL MATCH");
			
		}
		else {
			
			System.out.println("URL NOT MATCH");
		}
		
	}

}
