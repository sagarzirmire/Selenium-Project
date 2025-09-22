package selenium1;

import java.awt.Point;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_2 {


		public static void main(String[] args) throws InterruptedException {
			
			
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

			WebDriver driver= new ChromeDriver();
			
			// launch the google browser
			
			driver.get("https://www.google.com/");
			
			// maximize the window
			
			driver.manage().window().maximize();
			
			// get the title of the web page
			
			String s= driver.getTitle();
		    System.out.println(s);
		    
		    // get the url of the web page
		    
		    String s1= driver.getCurrentUrl();
		    System.out.println(s1);
		    
		    // open facebook web page
		    
		    
	       driver.navigate().to("https://www.facebook.com/");
	       
	       Thread.sleep(2000);
	       
	       
	       // navigate back to google page
	       
	       driver.navigate().back();
	       
	       //verify google page is open or not
	       
	      String Acturl =driver.getCurrentUrl();
	       
	      String expurl="https://www.google.com/";
	       
	       if(Acturl.equals(expurl)) {
	    	   
	    	   System.out.println("Url is correct & Url is mathching");
	       }
	       else {
	    	   
	    	   System.out.println("Url is Wrong and not matching");
	       }
		    
	       Thread.sleep(2000);
	       
	       // set the size of the web browser
	       
	       Dimension d=new Dimension(200,400);
	       driver.manage().window().setSize(d);
	       
		  // set the position of the web browser
	       
	       Point p= new Point(100,500);
	       System.out.println(p);
			
			Thread.sleep(2000);
			
			// maximize the browser 
			
			driver.manage().window().maximize();
			
			Thread.sleep(2000);
			
			// navigate to facebook
			
			driver.navigate().forward();
			
			String Acturl11=driver.getCurrentUrl();
			
			System.out.println(Acturl11);
			
			String Expurl1="https://www.facebook.com/";
			
			if(Acturl11.equals(Expurl1)) {
				
				System.out.println("Url is matching");
			}
			else
			{
			
				System.out.println("url is not matching");
				
			}
			
			driver.navigate().refresh();
			
			Thread.sleep(2000);
			
			driver.close();
			
			
		}

	}


