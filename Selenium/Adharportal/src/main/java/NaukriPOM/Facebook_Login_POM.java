package NaukriPOM;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Facebook_Login_POM {

		// declare data members/ variables using private access modifier. webelement is the return type
		
		@FindBy (xpath ="//input[@id='email']")
		
		private WebElement username;
		

		@FindBy (xpath ="//input[@id='pass']")
		
		private WebElement password;
		

		@FindBy (xpath ="//button[@name='login']")
		
		private WebElement loginbtn;
		
		
		//initialize the data member using contructor and public is access modifier. 
		//if we declare private then we cannot access outside class
		
		
		public Facebook_Login_POM(WebDriver driver) {
			
		PageFactory.initElements(driver , this);	
		}
		
		//utilization
		
		public void entreUsername() {
			
		username.sendKeys("sagarzirmire@gmail.com");
		}
		
		public void entrePassword() {
			
		password.sendKeys("Sagar@123");
		}
		
		public void loginbtn() {
			
			loginbtn.click();
		}
		
	}

