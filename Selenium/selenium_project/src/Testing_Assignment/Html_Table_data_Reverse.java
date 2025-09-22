package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Html_Table_data_Reverse {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			Thread.sleep(3000);
			
			List<WebElement> reversedata =driver.findElements(By.xpath("//table[@id='customers']//tr/td"));
			System.out.println(reversedata);
			
			for(int i=reversedata.size()-1;i>=0;i--) {
				
				System.out.println(reversedata.get(i).getText());
			}
			driver.close();
	}

}
