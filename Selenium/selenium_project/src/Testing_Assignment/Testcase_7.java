package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_7 {

	public static void main(String[] args) throws InterruptedException {
	

System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		

//1. Launch browser

WebDriver driver= new ChromeDriver();

//. Navigate to url 'http://automationexercise.com'

driver.navigate().to("http://automationexercise.com");

Thread.sleep(3000);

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

//4. Click on 'Test Cases' button

WebElement Testcasebtn =driver.findElement(By.xpath("//a[text()=' Test Cases']"));

Testcasebtn.click();

//5. Verify user is navigated to test cases page successfully
WebElement Testcasetext =driver.findElement(By.xpath("//b[text()='Test Cases']"));

Thread.sleep(3000);

boolean testcasetext1 =Testcasetext.isDisplayed();
System.out.println(testcasetext1 );

Thread.sleep(3000);
driver.close();

	}

}
