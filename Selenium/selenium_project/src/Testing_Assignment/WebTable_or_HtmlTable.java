package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable_or_HtmlTable {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			Thread.sleep(3000);
			
			// get all data from the table using only table tag 
			
			List<WebElement> alltabledata =driver.findElements(By.xpath("//table[@id='customers']"));
			
			System.out.println(alltabledata.size());
			
			for(WebElement w:alltabledata) {
				
				System.out.println(w.getText());
			}

			
		// how many headers will present in table we get using <th
//			List<WebElement> alltableheaders=driver.findElements(By.xpath("//table[@id='customers']//th"));
//			System.out.println(alltableheaders.size());
//			
//			Thread.sleep(3000);

			// get the all table data using either td tag( only data , not header )
			
			List<WebElement> tabledata=driver.findElements(By.xpath("//table[@id='customers']//td"));
			
			System.out.println(tabledata.size());
			
//			for(WebElement w:tabledata) {
//				
//				System.out.println(w.getText());
//			}
			
			// to get the value of single data in table
			
			for(int i=0;i<tabledata.size();i++) {
				
				String s =tabledata.get(0).getText();
				
				System.out.println(s);
			}
			
			
	}
	

}
