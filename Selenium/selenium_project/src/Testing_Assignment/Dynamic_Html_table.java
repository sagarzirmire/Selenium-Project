package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Html_table {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver= new ChromeDriver();
			
			driver.get("https://demo.guru99.com/test/web-table-element.php");
			Thread.sleep(3000);
		
			List<WebElement> dynamictabledata =driver.findElements(By.xpath("//table[@class='dataTable']//td"));
			System.out.println(dynamictabledata.size());
			
			for(int i=0;i<dynamictabledata.size();i++) {
				
				System.out.println(dynamictabledata.get(i).getText());
			}
			
			Thread.sleep(3000);
			driver.close();
	}


	}


