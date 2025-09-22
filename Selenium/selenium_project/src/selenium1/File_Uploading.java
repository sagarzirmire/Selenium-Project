package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_Uploading {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				
		WebDriver driver= new  ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		Thread.sleep(3000);
		
		WebElement file =driver.findElement(By.xpath("//input[@id='file-upload']"));
		file.sendKeys("C:\\Users\\sagar\\Downloads\\April 2025 Automation (2).pdf");
		
		Thread.sleep(3000);
		
		driver.close();
	}

}
