package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_9 {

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


//4. Click on 'Products' button

WebElement productbtn =driver.findElement(By.xpath("//a[text()=' Products']"));

productbtn.click();

Thread.sleep(3000);

//5. Verify user is navigated to ALL PRODUCTS page successfully

WebElement productpage =driver.findElement(By.xpath("//a[text()=' Products']"));

String ActTitle =driver.getTitle();

System.out.println(ActTitle);

String ExpTitle="Automation Exercise - All Products";

if(ActTitle.equals(ExpTitle)) {
	
	System.out.println("All product page open succesfully");
}

else {
	
	System.out.println("All product page not open succesfully");
}

Thread.sleep(3000);

//6. Enter product name in search input and click search button

WebElement searchproducttextbox =driver.findElement(By.xpath("//input[@id='search_product']"));
		
searchproducttextbox.sendKeys("Tshirt");


WebElement search=driver.findElement(By.xpath("//button[@id='submit_search']"));
search.click();

//7. Verify 'SEARCHED PRODUCTS' is visible

String ActproductpageTitle =driver.getTitle();
System.out.println(ActproductpageTitle);

String ExpproductpageTitle= "";

if(ActproductpageTitle.equals(ExpproductpageTitle)) {
	
	System.out.println("Test case pass and product page open successfully");
}
else {
	
	System.out.println("Test case fail and product page is not open successfully");
}


//8. Verify all the products related to search are visible


	}

}
