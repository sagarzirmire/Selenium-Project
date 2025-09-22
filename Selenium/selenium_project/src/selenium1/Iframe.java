package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
	
	
	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				
		WebDriver driver= new  ChromeDriver();
		
		driver.get("https://practice-automation.com/iframes/");
		
		Thread.sleep(3000);
//		
//		//iframe by index
//		
//		driver.switchTo().frame(0);
//		
//		//iframe by id/name
//		
//		driver.switchTo().frame("iframe-1");
	
		//iframe by webelement
		
		WebElement frame= driver.findElement(By.xpath("//iframe[@id='iframe-1']"));
		
		driver.switchTo().frame(frame);
	
		
	WebElement text=	driver.findElement(By.xpath("//a[text()='Get started']"));
	
	System.out.println(text.getText());
	
	Thread.sleep(3000);
	
	
	// swith focus to main frame
	
	driver.switchTo().parentFrame();   // navigate from child frame to parent frame
	
    // driver.switchTo().defaultContent(); // navigate from any child to directly to main frame
	
	
	
	// find the element of main frame and check the text is present or not
	WebElement mainframe= driver.findElement(By.xpath("//p[text()='I’m an iframe']"));
	
		System.out.println(mainframe.getText());
		
		Thread.sleep(3000);
		
		driver.close();
		
	
	}
	
}
