package selenium1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	

	public static void main(String[] args) throws InterruptedException {

		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		
		//day
		
		WebElement day =driver.findElement(By.xpath("//select[@class='day']"));
		day.click();
		
		Select s1= new Select(day);
		
		List<WebElement>l1 =s1.getOptions();
		
		
		for(WebElement w1: l1) {		
			System.out.println(w1.getText()); //use get text method to get days otherwise they show other output
			
		}
		
		System.out.println();
		
		Thread.sleep(3000);
		
		// Months 
		
		WebElement month =driver.findElement(By.xpath("//select[@class='middle month']"));
		month.click();
		
		Select s2= new Select(month);
		
	List<WebElement> monthsalloptions =s2.getOptions();
	
	for(WebElement w2: monthsalloptions) {
		
		System.out.println(w2.getText());
		
	}
	
	System.out.println();
	
	Thread.sleep(3000);
	
	// years
		WebElement year =driver.findElement(By.xpath("//select[@class='year']"));
		year.click();
		
		Select s3= new Select(year);
		
		List<WebElement> yearalloptions =s3.getOptions();
		
		
		for(WebElement w3 :yearalloptions) {
			
			System.out.println(w3.getText());
		}
		
		System.out.println();
		Thread.sleep(3000);
		
	}

}

