package Testing_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcase_8 {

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

Thread.sleep(2000);

//6. The products list is visible

String productlist =driver.getCurrentUrl();
System.out.println(productlist);

String Expproductlist="https://automationexercise.com/products";

if(productlist.equals(Expproductlist)) {
	
	System.out.println("The Product list is open succcessfully");
}
else {
	
	System.out.println("The Product list is not open successfully");
}

//Thread.sleep(2000);

//7. Click on 'View Product' of first product
JavascriptExecutor js = (JavascriptExecutor )driver;

WebElement viewproduct =driver.findElement(By.xpath("(//a[text()='View Product'])[1]"));


js.executeScript("arguments[0].scrollIntoView(true);",viewproduct);


viewproduct.click();

Thread.sleep(3000);


//8. User is landed to product detail page

String Actproductdetailpagetitle =driver.getTitle();

System.out.println(Actproductdetailpagetitle);

String Expproductpageitle="Automation Exercise - Product Details";

if(Actproductdetailpagetitle.equals(Expproductpageitle)) {
	
System.out.println("succesfully landed to product detail page");
}

else {
	
	System.out.println("Not successfully landed to product detail page");
}

Thread.sleep(3000);


//9. Verify that product detail is visible: product name, category, price, availability, condition, brand

WebElement productname =driver.findElement(By.xpath("//*[text()='Blue Top']"));

boolean productname1 =productname.isDisplayed();
System.out.println(productname1 + "  " +"Blue Top");



WebElement category =driver.findElement(By.xpath("//*[text()='Category: Women > Tops']"));

boolean category1=category.isDisplayed();
System.out.println(category1 + "  " +"Category: Women > Tops");



WebElement price =driver.findElement(By.xpath("//*[text()='Rs. 500']"));

boolean price1=price.isDisplayed();
System.out.println(price1 + "  " +"Rs. 500");



WebElement availability =driver.findElement(By.xpath("//*[text()='Availability:']"));

boolean availability1 =availability.isDisplayed();
System.out.println(availability1 + "  " +"Available In Stock");



WebElement condition =driver.findElement(By.xpath("//*[text()='Condition:']"));

boolean condition1=condition.isDisplayed();
System.out.println(condition1 + "  " +"New Condition ");


WebElement brand =driver.findElement(By.xpath("//*[text()='Brand:']"));
 
boolean brand1=brand.isDisplayed();
System.out.println(brand1 + "  " +"Polo Brand");

Thread.sleep(2000);

driver.close();

	}

}
