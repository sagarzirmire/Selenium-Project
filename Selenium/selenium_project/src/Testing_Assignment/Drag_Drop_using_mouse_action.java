package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop_using_mouse_action {

	public static void main(String[] args) {
		
		
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        
       WebElement source= driver.findElement(By.xpath("//a[text()=' 5000']"));
       
       WebElement destination= driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
        
       Actions act= new Actions(driver);
       act.dragAndDrop(source, destination).perform();
       
	}

}
