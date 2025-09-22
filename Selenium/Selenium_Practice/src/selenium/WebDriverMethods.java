package selenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.manage().window().maximize();
		
		driver.get("https://cetcell.mahacet.org/");
			
	// verify the URL of mahacet webpage
		
		String actUrl=driver.getCurrentUrl();
		
		//System.out.println(actUrl);
		
		String expUrl="https://cetcell.mahacet.org/";
		
		if(actUrl.equals(expUrl)) {
			
			System.out.println("mahacet Url is correct");
		}
		else {
			
			System.out.println("mahacet Url is wrong");
		}
		
		//get the title of of mahacet page and verify title is correct or not
		
		String actTitle=driver.getTitle();
		
		//System.out.println(actTitle);
		
		String expTitle="State Common Entrance Test Cell – GOVERNMENT OF MAHARASHTRA State Common Entrance Test Cell";
		
		if(actTitle.equals(expTitle)) {
			
			System.out.println("title is correct");
		}
		else {
			
			System.out.println("title is wrong");
		}
		
		Thread.sleep(3000);
		
		// forward to facebook page and verify we are on facebook page
		
		driver.navigate().to("https://www.facebook.com/");
		
		// verify the URL of facebook page
		
		String fbactUrl=driver.getCurrentUrl();
		//System.out.println(fbactUrl);
		
		String fbexpUrl="https://www.facebook.com/";
		
		if(fbactUrl.equals(fbexpUrl)) {
			
			System.out.println("Facebook Url is correct");
		}
		else
		{
			System.out.println("facebook Url is wrong");
		}
		

		// verify the facebook page title is correct or not
		
		String fbactTitle=driver.getTitle();
		
		//System.out.println(fbactTitle);
		
		String fbexpTitle="Facebook – log in or sign up";
		
		if(fbactTitle.equals(fbexpTitle)) {
			
			System.out.println("title is correct");
		}
		else {
			
			System.out.println("title is wrong");
		}
		
		Thread.sleep(3000);
		
		// navigate back to mahacet page 
		
		driver.navigate().back();
		
		Thread.sleep(3000);
			
		// refresh the page
		
		driver.navigate().refresh();
	
		Thread.sleep(2000);
		
		//navigate forward to facebook web page
		
		driver.navigate().forward();
		
		Thread.sleep(5000);
		
		//set size
		Dimension d= new Dimension(300,300);
		driver.manage().window().setSize(d);
		
		Thread.sleep(3000);
		
		// set position
		
		Point p= new Point(250,250);
		
		driver.manage().window().setPosition(p);
		
		// close current tab open by selenium
		
		Thread.sleep(3000);
		driver.close();
		
		
		
	}

}
