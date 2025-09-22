package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_6 {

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

Thread.sleep(3000);

//4. Click on 'Contact Us' button

WebElement contactus=driver.findElement(By.xpath("//a[text()=' Contact us']"));

contactus.click();

//5. Verify 'GET IN TOUCH' is visible

WebElement contactustext=driver.findElement(By.xpath("//h2[text()='Get In Touch']"));
boolean contactustext1 =contactustext.isDisplayed();

System.out.println(contactustext1+ " "+ "contact us text is displayed successfully");

Thread.sleep(3000);

//6. Enter name, email, subject and message

WebElement name =driver.findElement(By.xpath("//input[@name='name']"));
name.sendKeys("sagar zirmire");

Thread.sleep(3000);

WebElement email =driver.findElement(By.xpath("//input[@name='email']"));
email.sendKeys("sagarzirmire@gmail.com");

Thread.sleep(3000);

WebElement subject =driver.findElement(By.xpath("//input[@name='subject']"));
subject.sendKeys("How to do Automation Exercise");

Thread.sleep(3000);

WebElement message =driver.findElement(By.xpath("//textarea[@id='message']"));
message.sendKeys("1.launch the browser"+ " "+ "2.find x path of the perticular webelement" + " "+ "3.profrom click action");

Thread.sleep(3000);

//7. Upload file
//8. Click 'Submit' button
//9. Click OK button
//10. Verify success message 'Success! Your details have been submitted successfully.' is visible
//11. Click 'Home' button and verify that landed to home page successfully

driver.close();

	}

}
