package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Assignment {

	public static void main(String[] args) throws InterruptedException {
		
		

System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.flipkart.com/");
        
        WebElement samsung =driver.findElement(By.xpath("(//*[@loading='lazy'])[31]"));

        Actions act= new Actions(driver);
        
        Thread.sleep(3000);
        
        act.moveToElement(samsung).click().build().perform();
	}

}
