package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectMethodDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.manage().window().maximize();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		// handling of dropdown by select class
		
		WebElement day =driver.findElement(By.xpath("//select[@class='day']"));
		
		Select sc1= new Select(day);
		
		sc1.selectByValue("23");
		
		Thread.sleep(3000);
		
		WebElement month =driver.findElement(By.xpath("//select[@class='middle month']"));
		
		Select sc2= new Select(month);
		sc2.selectByIndex(0);
		Thread.sleep(3000);
		
		WebElement year= driver.findElement(By.xpath("//select[@class='year']"));
		Select sc3= new Select(year);
		sc3.selectByVisibleText("1997");
	}

}
