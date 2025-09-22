package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_4 {

	public static void main(String[] args) throws InterruptedException {
		
		
		
System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        //1. Launch browser

		WebDriver driver= new ChromeDriver();
		
		//2. Navigate to url 'http://automationexercise.com'

		driver.navigate().to("http://automationexercise.com");
		
		
		 //  3. Verify that home page is visible successfully
		
		String Acturl=driver.getCurrentUrl();
		System.out.println(Acturl);
		
		String Expurl="https://automationexercise.com/";
		
       if(Acturl.equals(Expurl)){
    	   
    	   System.out.println("Test case pass");
    	   
       }
      
       else {
    	   
    	   System.out.println("Test case fail");
       }
       
    
       //4. Click on 'Signup / Login' button

       WebElement login=driver.findElement(By.xpath("//a[text()=' Signup / Login']"));
       
       login.click();
       
       //5. Verify 'Login to your account' is visible
       
       String ActTitle =driver.getTitle();
       
       System.out.println(ActTitle);
       
       String ExpTitle="Automation Exercise - Signup / Login";
       
       if(ActTitle.equals(ExpTitle)) {
    	   
    	   System.out.println("Test case Pass");
       }
       else {
    	   
    	   System.out.println("Test case fail");
       }
       
		
      // 6. Enter correct email address and password
       
       WebElement emailaddress4= driver.findElement(By.xpath("(//input[@type='email'])[1]"));
       emailaddress4.sendKeys("sagarzirmire7@gmail.com");
       
       Thread.sleep(3000);
       
       WebElement password4 =driver.findElement(By.xpath("//input[@type='password']"));
       password4.sendKeys("sagar@143");
       
       Thread.sleep(3000);
       
       // 7. Click 'login' button
       
       WebElement login4= driver.findElement(By.xpath("//button[text()='Login']"));
       login4.click();
       
       
       //8. Verify that 'Logged in as username' is visible
       
       WebElement loggedin=driver.findElement(By.xpath("//a[text()=' Logged in as ']"));
       boolean loggedintxt=loggedin.isDisplayed();
       
       if(loggedintxt) {
    	   
    	   System.out.println("true");
       }
       
       else {
    	   
    	   System.out.println("false");
       }
       
       
    //9. Click 'Logout' button
       
  	 WebElement logout=driver.findElement(By.xpath("//a[text()=' Logout']"));
  	 logout.click();
  	 
  	//10. Verify that user is navigated to login page
  	 
  	 
     String Acturllogin =driver.getCurrentUrl();
  	 
     System.out.println(Acturllogin);
     
     String Explogin="https://www.automationexercise.com/login";
     
     if(Acturllogin.equals(Explogin)) {
    	 
    	 System.out.println(" Successfully navigated");
     }
     else {
    	 
    	 System.out.println("Unsuccesful to navigate");
     }
  	 
     Thread.sleep(3000);
     
    driver.close();
     
     
     
	}

}
