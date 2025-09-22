package selenium1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_Suggestion {

	public static void main(String[] args) {
		
		//Auto suggestion of searchbar
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.manage().window().maximize();
		
		
		WebElement searchbar =driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
		
		searchbar.click();
		
		searchbar.sendKeys("sh");
		
		
		List<WebElement> allsuggestions =driver.findElements(By.xpath("//div[@class='YGcVZO _2VHNef']"));
		
		for(int i=0;i<allsuggestions.size();i++) {
			
		String values =allsuggestions.get(i).getText();
			
			System.out.println(values);
			
	
		}
		

	}

}
