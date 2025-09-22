package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Html_table_skipfirst_and_last_value {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			Thread.sleep(3000);
			
			List<WebElement> element =driver.findElements(By.xpath("//table[@id='customers']//tr/td"));
			//System.out.println(element);
			
			//skip first element means 0 th position and -1 is used to skip last element. element.size() gives the last element
			
			Thread.sleep(3000);
			
			for(int i=1;i<element.size()-1;i++) {
				
				System.out.println(element.get(i).getText());
				
			}
			driver.close();
	}

}
