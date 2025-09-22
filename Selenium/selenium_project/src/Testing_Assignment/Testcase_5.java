package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_5 {

	public static void main(String[] args) throws InterruptedException {
		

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

WebElement alreadysignup=driver.findElement(By.xpath("//p[text()='Email Address already exist!']"));
		
boolean alreadysignupmsg =alreadysignup.isDisplayed();
System.out.println(alreadysignupmsg+ " "+ " Email address already exits");

driver.close();

	}

}
