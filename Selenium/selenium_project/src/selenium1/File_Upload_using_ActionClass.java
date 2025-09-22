package selenium1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class File_Upload_using_ActionClass {

	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				
		WebDriver driver= new  ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		Thread.sleep(3000);
		
		WebElement file =driver.findElement(By.xpath("//input[@id='file-upload']"));
		
	
	   Actions act=new Actions(driver);
		
		act.moveToElement(file).click().build().perform();
		
		Thread.sleep(3000);
		
		StringSelection selec= new StringSelection("C:\\Users\\sagar\\Downloads\\April 2025 Automation (2).pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selec, null);
		
	    Robot robo=new Robot();
		
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		
		
		robo.keyRelease(KeyEvent.VK_CONTROL);
		robo.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(3000);
		
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(3000);
		
		// to take a screenshot 
		
	   Screenshot_code.screenshot(driver);
	   
		Thread.sleep(3000);
		
		driver.close();

	}
}
