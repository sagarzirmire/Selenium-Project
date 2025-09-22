package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Testcase_1 {

	public static void main(String[] args) throws Exception {

		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		
		//1. Launch browser
		
		WebDriver driver= new ChromeDriver();
		
		//. Navigate to url 'http://automationexercise.com'
		
		driver.navigate().to("http://automationexercise.com");
		
		
		//3. Verify that home page is visible successfully
		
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
       
       // 5. Verify 'New User Signup!' is visible
       
       String ActTitle =driver.getTitle();
       
       System.out.println(ActTitle);
       
       String ExpTitle="Automation Exercise - Signup / Login";
       
       if(ActTitle.equals(ExpTitle)) {
    	   
    	   System.out.println("Test case Pass");
       }
       else {
    	   
    	   System.out.println("Test case fail");
       }
       
       //6. Enter name and email address
       
      WebElement name= driver.findElement(By.xpath("//input[@type='text']"));
      name.sendKeys("Sagar zirmire");
      
      Thread.sleep(3000);
      
      WebElement emailaddress =driver.findElement(By.xpath("(//input[@type='email'])[2]"));
      emailaddress.sendKeys("sagarzirmire7@gmail.com");
      
      Thread.sleep(3000);
      
     // 7. Click 'Signup' button
      
      WebElement signup= driver.findElement(By.xpath("//button[text()='Signup']"));
      signup.click();
      
      //8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
      
      WebElement info = driver.findElement(By.xpath("//b[text()='Enter Account Information']"));
     
      boolean Acttext=info.isDisplayed();
      System.out.println(Acttext);
   
      Thread.sleep(2000);
      
     // 9. Fill details: Title, Name, Email, Password, Date of birth
      
      
      WebElement radiobtn=driver.findElement(By.xpath("//input[@id='id_gender1']"));
      radiobtn.click();
      
      WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
      password.sendKeys("sagar@143");
      
     
      
      WebElement day=driver.findElement(By.xpath("//select[@id='days']"));
     
      Select day1= new Select(day);
      
      day1.selectByVisibleText("23");
      
      
      WebElement month=driver.findElement(By.xpath("//select[@id='months']"));
     
      Select months= new Select(month);
      
      months.selectByVisibleText("January");
      
      
      
      WebElement year=driver.findElement(By.xpath("//select[@id='years']"));
     
      Select years= new Select(year);
      
      years.selectByVisibleText("1997");
      
      
      
      //10. Select checkbox 'Sign up for our newsletter!'

      WebElement checkbox1 =driver.findElement(By.xpath("(//input[@value='1'])[1]"));
      
      checkbox1.click();
     
    
      Thread.sleep(2000);
      
     // 11. Select checkbox 'Receive special offers from our partners!'
      
      WebElement checkbox2=driver.findElement(By.xpath("(//input[@value='1'])[2]"));
      
      checkbox2.click();
      
      Thread.sleep(2000);
      
     // 12. Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
  
   WebElement firstname=driver.findElement(By.xpath("//input[@id='first_name']"));
   firstname.sendKeys("sagar");
 
   Thread.sleep(2000);
   
   WebElement lastname =driver.findElement(By.xpath("//input[@id='last_name']"));
  lastname.sendKeys("zirmire");
  
  Thread.sleep(2000);
  
   WebElement company =driver.findElement(By.xpath("//input[@id='company']"));
  company.sendKeys("Persistant");
  
  Thread.sleep(2000);
  
  WebElement  address1=driver.findElement(By.xpath("//input[@id='address1']"));
  address1.sendKeys("Opposite to Tech Mahindra at kothrud");
 
  Thread.sleep(2000);
  
 WebElement  address2 =driver.findElement(By.xpath("//input[@id='address2']"));
 address2.sendKeys("Hinjewadi Phase 2, pune");
 
 Thread.sleep(2000);
 
 WebElement country= driver.findElement(By.xpath("//select[@id='country']"));
  
   Select mycountry= new Select(country);
   mycountry.selectByVisibleText("India");
  
   Thread.sleep(2000);
   
   WebElement state =driver.findElement(By.xpath("//input[@id='state']"));
   state.sendKeys("Maharashtra");
   
   Thread.sleep(2000);
   
   WebElement city =driver.findElement(By.xpath("//input[@id='city']"));
   city.sendKeys("Pune");
   
   Thread.sleep(2000);
   
   WebElement zipcode =driver.findElement(By.xpath("//input[@id='zipcode']"));
   zipcode.sendKeys("411052");
   
 Thread.sleep(2000);
   
   WebElement mobileno =driver.findElement(By.xpath("//input[@id='mobile_number']"));
   mobileno.sendKeys("8888768332");
   
  
   
  // 13. Click 'Create Account button'
   
   WebElement  createaccbtn=driver.findElement(By.xpath("//button[text()='Create Account']"));
   createaccbtn.click();
   
   Thread.sleep(3000);
   
   //14. Verify that 'ACCOUNT CREATED!' is visible
   
   WebElement accountcreatedtxt =driver.findElement(By.xpath("//b[text()='Account Created!']"));
   
   boolean accountcreatedtxt1 =accountcreatedtxt.isDisplayed();
   
   if(accountcreatedtxt1) {
	   
	   System.out.println("account created displayed");
   }
   else {
	   
	   System.out.println("account created not displayed");
   }
   
   Thread.sleep(3000);
   
  // 15. Click 'Continue' button
   
  WebElement continuebtn =driver.findElement(By.xpath("//a[text()='Continue']"));
  
  continuebtn.click();
  
  
  //16. Verify that 'Logged in as username' is visible
  
 WebElement loggedin=driver.findElement(By.xpath("//a[text()=' Logged in as ']"));
  
 boolean loggedintxt=loggedin.isDisplayed();
 
 if(loggedintxt) {
	 System.out.println("true & username visibel");
 }
 else {
	 
	 System.out.println("false & username not visible");
 }
	 
	 Thread.sleep(3000);
	 
	 
	 
/*	 
	 
	// 17. Click 'Delete Account' button
	 
	 WebElement deletebtn =driver.findElement(By.xpath("//a[text()=' Delete Account']"));
	 
	 deletebtn.click();
	 
	 
	 
	// 18. Verify that 'ACCOUNT DELETED!' is visible 

   WebElement Accountdeletedtxt= driver.findElement(By.xpath("//b[text()='Account Deleted!']"));

   boolean Accountdeletedtxt1=Accountdeletedtxt.isDisplayed();

   if(Accountdeletedtxt1){
	
	System.out.println("True");
	
   }
   else {
	
	System.out.println("false");
  }


     //click 'Continue' button
	
  WebElement continue2=driver.findElement(By.xpath("//a[text()='Continue']"));
  continue2.click();

  */
	 // Click 'Logout' button
	 WebElement logout=driver.findElement(By.xpath("//a[text()=' Logout']"));
	 logout.click();
	 
	 driver.close();

  }
  
}


	