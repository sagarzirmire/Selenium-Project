package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_8 {


	public static void main(String[] args) {
		
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.facebook.com/");
        
        WebElement login=driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']"));
        
        String s=login.getAttribute("placeholder");
        System.out.println(s);

        WebElement password=driver.findElement(By.xpath("//input[@aria-label='Password']"));
       
        String s1=password.getAttribute("aria-label");
        System.out.println(s1);
        
        driver.close();

}
}


