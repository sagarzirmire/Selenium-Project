package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp_Using_Title {

	public static void main(String[] args) throws InterruptedException {
	

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// main page
		
		driver.get("https://paytm.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='Mobile Recharge']")).click();
		
		
		Genericmethod_popup.swithWindowByTitle(driver, "Online Recharge - Online Mobile Recharge & Prepaid Recharge Plans");
		
		Thread.sleep(3000);
		
		//switch to main page for that we use main page title
		
		Genericmethod_popup.swithWindowByTitle(driver,"Paytm: Secure & Fast UPI Payments, Recharge Mobile & Pay Bills");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='FASTag Recharge']")).click();
		Thread.sleep(3000);
		
		Genericmethod_popup.swithWindowByTitle(driver, "FASTag Recharge - Make Instant FASTag Online Recharge at Paytm");
		
		Thread.sleep(3000);
		
		driver.close();
		
		Thread.sleep(6000);
		
		driver.quit();
	
	}

}
