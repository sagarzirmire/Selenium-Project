package selenium1;
	

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {

	
	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// open google web browser
		
		driver.get("https://www.google.com/");
		
		String Acturl =driver.getCurrentUrl();
		System.out.println(Acturl);
		
		String Expurl= "https://www.google.com/";
		
		// verify the Url
		if (Acturl.equals(Expurl)) {
			
			System.out.println("test case pass and url is correct");
		}
		else {
			
			System.out.println("test case fail and url is not correct");
		}
		
		// wait for 2 sec and maximize browser
		
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		// change the size of the browser
		
		Dimension d= new Dimension(300,400);
		driver.manage().window().setSize(d);
		
		Thread.sleep(3000);
		
		//change the posititon of the browser
		
        Point p= new Point(500, 600);
		driver.manage().window().setPosition(p);
		
		Thread.sleep(3000);
		
		driver.close();
	}
}
