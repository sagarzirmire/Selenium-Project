package selenium1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownSelect {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.driver.chrome", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(138)\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.get("https://www.facebook.com/r.php?entry_point=login");
        
        WebElement day =driver.findElement(By.xpath("//select[@id='day']"));
        WebElement month= driver.findElement(By.xpath("//select[@id='month']"));
        WebElement year= driver.findElement(By.xpath("//select[@id='year']"));
        Select s= new Select(day);
        s.selectByIndex(14);
        
        Select s1= new Select(month);
        s1.selectByVisibleText("Jun");
        
        Select s2= new Select(year);
        s2.selectByValue("1997");
        
        List<WebElement> alloptions=s2.getOptions();
        
        for(int i=0;i<alloptions.size();i++) {
        	
        	WebElement w=alloptions.get(i);
        	
        	System.out.println(w.getText());
        	
        }
        
		/*
		 * List<WebElement> alloptions =s2.getOptions();
		 * 
		 * for(WebElement w: alloptions) {
		 * 
		 * System.out.println(w.getText());
		 * 
		 * }
		 */
       Thread.sleep(6000);
        driver.close();
	}

}
