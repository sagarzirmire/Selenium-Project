package selenium1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll_Assignment {

	public static void main(String[] args) throws InterruptedException {
		

System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.flipkart.com/mobile-phones-store?fm=neo%2Fmerchandising&iid=M_ea96354e-dc91-4d2c-9bf3-2ddc7f8bb568_1_372UD5BXDFYS_MC.ZRQ4DKH28K8J&otracker=hp_rich_navigation_2_1.navigationCard.RICH_NAVIGATION_Mobiles_ZRQ4DKH28K8J&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_2_L0_view-all&cid=ZRQ4DKH28K8J");
       
        Dimension d= new Dimension(450,800);
      driver.manage().window().setSize(d);
        
        Thread.sleep(3000);
        
        JavascriptExecutor js= (JavascriptExecutor)driver;
        
        js.executeScript("window.scrollBy(600,0)"); // + value of y represent move vertically downword
           
        Thread.sleep(3000);
        
        js.executeScript("window.scrollBy(-400,0)");
        
        Thread.sleep(6000);
        js.executeScript("window.scrollBy(0,10000)");
        Thread.sleep(3000);
        
        js.executeScript("window.scrollBy(0,-3000)");
        
        Thread.sleep(3000);
        driver.close();
      
	}

}
