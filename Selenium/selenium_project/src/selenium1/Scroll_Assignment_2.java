package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll_Assignment_2 {

	public static void main(String[] args) throws InterruptedException {
		
		

System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://unacademy.com/");
  
        
       
       WebElement startlearning = driver.findElement(By.xpath("//span[text()='Start learning']"));
       
        JavascriptExecutor js= (JavascriptExecutor) driver;
        
        js.executeScript("arguments[0].scrollIntoView(true);",startlearning);
        
        Thread.sleep(3000);
        
        startlearning.click();
        
        Thread.sleep(3000);
        
        driver.close();
        
        
        
	}

}
