package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseAction_Assignment_10 {

	public static void main(String[] args) throws InterruptedException {
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.flipkart.com/");
        
       WebElement loginbtn =driver.findElement(By.xpath("//span[text()='Login']"));
       
       Actions act=new Actions(driver);
       
       Thread.sleep(2000);
     act.moveToElement(loginbtn).perform();
     
     Thread.sleep(3000);
     
     WebElement orderbtn=driver.findElement(By.xpath("//a[@title='Orders']"));
     
     act.moveToElement(orderbtn).click().build().perform();
		
     Thread.sleep(3000);
     
     driver.close();
		
	}

}


