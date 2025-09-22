package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_Assignment_9 {

	
	public static void main(String[] args) {

		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		
		// select 15 Aug 1947 from dropdown
		
		//Day dropdown 
		
		WebElement day=driver.findElement(By.xpath("//select[@id='day']"));
		
		Select s=new Select(day);
		
		s.selectByVisibleText("15");
		
		//Month dropdown
		
		
		WebElement month=driver.findElement(By.xpath("//select[@id='month']"));
		
		Select s1= new Select(month);
		
		s1.selectByVisibleText("Aug");
		
		//year dropdown
		
      WebElement year=driver.findElement(By.xpath("//select[@id='year']"));
		
		Select s2= new Select(year);
		
		s2.selectByVisibleText("1947");
		
		driver.close();
		

	}

}


