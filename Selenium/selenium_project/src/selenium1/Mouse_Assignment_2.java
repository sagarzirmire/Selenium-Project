package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mouse_Assignment_2 {

	public static void main(String[] args) throws InterruptedException {
		

System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.facebook.com/");
        
        WebElement username= driver.findElement(By.xpath("//input[@id='email']"));
        username.sendKeys("sagarzirmire@gmail.com");
        
        
        Thread.sleep(3000);
        WebElement password= driver.findElement(By.xpath("//input[@type='password']"));
        password.sendKeys("Princesagar..");
        
        Thread.sleep(3000);
        WebElement loginbtn= driver.findElement(By.xpath("//button[@name='login']"));
        loginbtn.click();
        Thread.sleep(3000);
	}

}
