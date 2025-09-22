package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Htmltablesinglerow {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			Thread.sleep(3000);
			
             // to get a single row in the table
			
			List<WebElement> singlerowdata=driver.findElements(By.xpath("(//table[@id='customers']//tr)[2]"));		
			System.out.println(singlerowdata.size());
				
			for(int i=0; i<singlerowdata.size();i++) {
				
				System.out.println(singlerowdata.get(i).getText()+" ");
					
			}
			
			
			// to get all row data in the table
			
			List<WebElement> allrowdata= driver.findElements(By.xpath("//table[@id='customers']//tr)"));
			
			for(int i=0;i<allrowdata.size();i++) {
				
				
				System.out.println(allrowdata.get(i).getText());
			}
			

			// to get a single row data in the table
			
			List<WebElement> singlerowdata1= driver.findElements(By.xpath("//table[@id='customers']//tr)[2]"));
			
			for(int i=0;i<singlerowdata1.size();i++) {
				
				
				System.out.println(singlerowdata1.get(i).getText());
			}
			driver.close();
	}

}
