package selenium1;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll_using_Mouse_robotclass {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		// scroll using robot class with mouse
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				
		        WebDriver driver= new  ChromeDriver();
		        
		        driver.get("https://www.naukri.com/");
		        
		        
		     driver.manage().window().maximize();
		     
		    Thread.sleep(5000);
		     
		     
		     Robot robot= new Robot();
		     
		     
		     // scroll down
		     robot.mouseWheel(25);
		     
		     Thread.sleep(3000);
		   
		     robot.mouseWheel(-5);		
		     
		     
		     Thread.sleep(2000);
		     
		     driver.close();

	}

}
