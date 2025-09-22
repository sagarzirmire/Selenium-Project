package selenium1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleProgram {

	

	public static void main(String[] args) throws Exception {
		
		//set driver Path to chrome driver
		
	System.setProperty("webdriver.driver.chrome", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

	// Launch the browser
	
	WebDriver driver= new ChromeDriver();
	
	driver.get("https://www.facebook.com/");
	
	//Compare the Url 
	String Acturl =driver.getCurrentUrl();
	System.out.println(Acturl);
	String Expurl="https://www.facebook.com/";
	
	if (Acturl.equals(Expurl)) {
		
		System.out.println("Test case Pass");
		
	}
	else
	{
		
		System.out.println("Test case fail	");
	}
	
	//maximize the windows
	
	driver.manage().window().maximize();
	
	Thread.sleep(3000);
	
	// navigate to the another web application
	
	driver.navigate().to("https://web.whatsapp.com/");
	
	driver.manage().window().maximize();
	
	// verify the title
	
	String ActTitle =driver.getTitle();
	System.out.println(ActTitle);
	
	String ExpTitle="WhatsApp Web";
	
	if(ActTitle.equals(ExpTitle)) {
		
		System.out.println("test Case pass");
	}
	
	else
	{
		System.out.println("Test case Fail");
	}
	
	Thread.sleep(2000);
	
	// navigate back to the facebook again 
	driver.navigate().back();
	
	Thread.sleep(3000);
	
	driver.navigate().refresh();
	Thread.sleep(5000);
	
	driver.navigate().to("https://www.whatsapp.com/");
	
	driver.close();
	
	}

}


