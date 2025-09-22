package Testing_Assignment;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class PopUp_Main_and_child {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://paytm.com/");
		Thread.sleep(3000);
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)");
		
		
		WebElement rechargebtn =driver.findElement(By.xpath("//span[text()='Mobile Recharge']"));
		
		Thread.sleep(3000);
	
		rechargebtn.click();
		
		ArrayList<String> address= new ArrayList<String>(driver.getWindowHandles());
		System.out.println("address is "+address +"  "+address.size());
		
		driver.switchTo().window(address.get(1));
		System.out.println(driver.getTitle());
		
		Thread.sleep(6000);
		
		driver.close();
		
		
		
	}

}
