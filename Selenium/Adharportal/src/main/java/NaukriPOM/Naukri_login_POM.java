package NaukriPOM;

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
	public void naukriusername(String user){
		
		username.sendKeys(user);
	}
	
	public void naukripassword(String pass) {
		
		password.sendKeys(pass);
	}
	
	public WebElement getSecondloginbtnElement() {
		
     return  secondloginbtn;  // this method will return the WebElement 
	}
	
//	public void SecondloginbtnClick() {
//		
//	       secondloginbtn.click();;  // this method will return the WebElement 
//		}
	
}
