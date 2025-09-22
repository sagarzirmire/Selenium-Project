package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Htmltablesinglecolumn {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://www.w3schools.com/html/html_tables.asp");
			Thread.sleep(3000);
			

			// to get a all column in the table
			
//			List<WebElement> allcolumndata= driver.findElements(By.xpath("//table[@id='customers']//tr//td)"));
//			
//			for(int i=0;i<allcolumndata.size();i++) {
//				
//				
//				System.out.println(allcolumndata.get(i).getText());
//			}
//			
	

			// to get a single column all values in the table
			
			List<WebElement> singlecolumndata= driver.findElements(By.xpath("//table[@class='ws-table-all']//tr//td[1]"));
			System.out.println(singlecolumndata.size());
			
			for(int i=0;i<singlecolumndata.size();i++) {
				
				System.out.println(singlecolumndata.get(i).getText());
			}
			

			// to get a single perticular values from single column  in the table
			
//			List<WebElement> singlecolumndata= driver.findElements(By.xpath("//table[@id='customers']//tr//td)[3]"));
//			
//			for(int i=0;i<singlecolumndata.size();i++) {
//				
//				System.out.println(singlecolumndata.get(i).getText());
//			}
			
			driver.close();
	}

}
