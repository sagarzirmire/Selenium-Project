package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_6 {

	

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://www.jio.com/selfcare/login/");
        
        //verify that button is enable or disable
        
        WebElement btn=driver.findElement(By.xpath("//div[text()='Generate OTP']"));
	
	     boolean otpbtn=btn.isEnabled();
	   
	     if(otpbtn) {
	    	 
	    	 System.out.println("test case fail");
	     }
	     else {
	    	 
	    	 System.out.println("test case pass");
	     }
	
	     Thread.sleep(3000);
	   
	     // pass 10 digit no into text box and check button is enable or disabel
	     
	    WebElement txtbox= driver.findElement(By.xpath("//input[@id='inputField']"));
	   
	       txtbox.sendKeys("8888768332");	 
	       
	       if(btn.isEnabled()) {
	    	 
	    	 System.out.println("button is enable & test case is pass");
	     }
	     
	     else {
	    	 
	    	 System.out.println("button is disable & test case is fail");
	     }
	     
	       Thread.sleep(2000);
	  
	     // case -2 :- pass less than 10 digit no into textbox & verify that button is enable or not
	     
	       txtbox.clear();
	       
	       Thread.sleep(2000);
	       
	     txtbox.sendKeys("888876");
	     
	     Thread.sleep(2000);
	     
	     if (btn.isEnabled()) {
	    	 
	    	 System.out.println("button is disable & test case pass");
	     }
	     else {
	    	 
	    	 System.out.println("button is enable & test case fail");
	     }
	     
	     Thread.sleep(3000);
	     
	     txtbox.clear()	;
	     
	     Thread.sleep(3000);
	     
	     boolean otpbtn1 =btn.isEnabled();
	     
	     if(otpbtn1) {
	    	 
	    	 System.out.println("button is disable");
	     }
	     else {
	    	 
	    	 System.out.println("button is enable");
	     }
	}

}
