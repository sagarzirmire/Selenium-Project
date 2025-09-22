package Testing_Assignment;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import generic_Methods.Screenshot;




public class FindElements_Task {

	public static void main(String[] args) throws InterruptedException, IOException {
		
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(137)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// main page
		
		driver.get("https://paytm.com/");
		Thread.sleep(3000);
		

		List<WebElement> alltabs =driver.findElements(By.xpath("//li[@class='_2Szju']"));
		
		System.out.println(alltabs.size());
		
		// using mouse we can move pointer upto each drop down
		
		Actions act= new Actions(driver);
		
		
		for(WebElement tabs:alltabs) {
			
			act.moveToElement(tabs).perform();
			
			Thread.sleep(3000);
			
     		Screenshot.screenshot(driver);
     		
     		Thread.sleep(3000);
     		
     		driver.close();
		}
		
		//using for loop
		
		/*for(int i=0;i<alltabs.size();i++) {
		
			WebElement s=alltabs.get(i);
			
			Actions act= new Actions(driver);
			Thread.sleep(3000);

			act.moveToElement(s).build().perform();
			
			Screenshot_code.screenshot(driver);
			
			Thread.sleep(3000);
			
			driver.close();
			
		}
      */
		
	}

}
