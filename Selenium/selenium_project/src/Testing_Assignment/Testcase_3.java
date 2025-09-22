package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_3 {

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
       
		
   	
       // 6. Enter incorrect email address and in correct password
        
        WebElement emailaddress3= driver.findElement(By.xpath("(//input[@type='email'])[1]"));
        emailaddress3.sendKeys("sagarzirmire8@gmail.com");
        
        Thread.sleep(3000);
        
        WebElement password3 =driver.findElement(By.xpath("//input[@type='password']"));
        password3.sendKeys("sagar#123");
        
        Thread.sleep(3000);
        
        // 7. Click 'login' button
        
        WebElement login3= driver.findElement(By.xpath("//button[text()='Login']"));
        login3.click();
       
        //8. Verify error 'Your email or password is incorrect!' is visible
        
        WebElement errormsg =driver.findElement(By.xpath("//p[text()='Your email or password is incorrect!']"));
      
        boolean errormsgtxt =errormsg.isDisplayed();
        
        System.out.println(errormsgtxt + "  " + " Error message is displayed");
        
        Thread.sleep(3000);
        
        driver.close();
		
	}

}
