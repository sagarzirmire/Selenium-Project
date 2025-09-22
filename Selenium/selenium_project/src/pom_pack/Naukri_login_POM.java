package pom_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Naukri_login_POM {

	//Decleration of variable/ data members
	
	@FindBy(xpath="//a[text()='Login']")
	private WebElement firstlogin;
	
	@FindBy(xpath= "//input[@placeholder='Enter your active Email ID / Username']")
	private WebElement username;
	
	@FindBy(xpath= "//input[@placeholder='Enter your password']")
	private WebElement password;
	
	@FindBy(xpath= "//button[text()='Login']")
	private WebElement secondloginbtn;
	
	
	//initialization of variable using parameterized constructor
	
	public Naukri_login_POM(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	//utilization of the variables
	
	
	public void firstloginbtn() {
		
		firstlogin.click();
	}
	public void naukriusername(){
		
		username.sendKeys("software1training@gmail.com");
	}
	
	public void naukripassword() {
		
		password.sendKeys("Pass@123");
	}
	
	public  void secondloginbtn() {
		
		secondloginbtn.click();
	}
}
