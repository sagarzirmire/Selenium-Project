package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// main page
		
		driver.get("https://www.google.com/webhp");
		Thread.sleep(3000);
		
		
		WebElement googlsearch=driver.findElement(By.xpath("//textarea[@title='Search']"));
		googlsearch.sendKeys("iphone");
		
		// get the list of all iphone suggestions
		
		List<WebElement> autosuggestions = driver.findElements(By.xpath("//div[@role='presentation']"));
		
		System.out.println(autosuggestions.size());
		
		Thread.sleep(3000);
		
		// using for each loop get all webelement and get text present on it.
		
		for(WebElement suggestion:autosuggestions ) {
		
			System.out.println(suggestion.getText());
			
		}
	}
}
