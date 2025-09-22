package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseRightClickAction {

	public static void main(String[] args) {
	
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://demo.guru99.com/test/simple_context_menu");
        
        WebElement rightclick=driver.findElement(By.xpath("//span[text()='right click me']"));

        Actions act= new Actions(driver);
        
        act.contextClick((rightclick)).build().perform();
	}

}
