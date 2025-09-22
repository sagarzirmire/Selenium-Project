package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_Handling {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	
		        // Set up WebDriver
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://www.makemytrip.com/bus-tickets/");
		        driver.manage().window().maximize();
		        Thread.sleep(3000);

		       //to close the first login popup
		        
		        driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		       

		        Thread.sleep(3000);

		        // Click on the travel date input field
		        
		        driver.findElement(By.xpath("//input[@id='travelDate']")).click();
		        Thread.sleep(3000);
               
		        while(true) {
		        	
		        String monthyear =driver.findElement(By.xpath("//div[@class='flt_fsw_inputBox dates inactiveWidget ']")).getText();
		        
		        }
}
}


