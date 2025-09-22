package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse {

	

	public static void main(String[] args) throws InterruptedException {
	
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.flipkart.com/");
        
       WebElement login=driver.findElement(By.xpath("//span[text()='Login']"));
       
       
       Actions act= new Actions(driver);
       
       Thread.sleep(5000);
       
       act.moveToElement(login).perform();
      
        WebElement rewardbtn =driver.findElement(By.xpath("//*[text()='Rewards']"));
       
        act.moveToElement(rewardbtn).click().build().perform();
        
        driver.close();
	}

}


