package selenium1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_3 {


	public static void main(String[] args) throws InterruptedException {
	


		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver= new ChromeDriver();
		
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	    WebElement maleradiobtn = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
	     
		boolean result = maleradiobtn.isSelected();
		System.out.println(result);
	
		if(result) {
			
			System.out.println("Test case pass");
		}
		else
		{
			System.out.println("Test case fail");
		}
		
		
		Thread.sleep(3000);

		WebElement femalebtn =driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
		
		femalebtn.click();
		
		boolean result2 =femalebtn.isSelected();
		
		System.out.println(result2);
	
		if(result2) {
			
			
			System.out.println("radion button of female is selected");
		}
		
		else {
			
			System.out.println("radio button of female not is selected");
		}
		
		Thread.sleep(3000);
		
 	driver.close();
	
		
		
	}

}


