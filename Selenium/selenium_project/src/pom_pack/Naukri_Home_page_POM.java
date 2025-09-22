package pom_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Naukri_Home_page_POM {

	// decleration of data members of home page
	
	//test case 1
	
	@FindBy(xpath= "//span[text()='Search jobs here']")
	private WebElement searchbar;
	

	@FindBy(xpath= "//input[@placeholder='Enter keyword / designation / companies']")
	private WebElement keyword ;
	
	
	@FindBy(xpath= "//span[text()='Search']")
	private WebElement searchbtn;
	
	//test case 2
	
	@FindBy(xpath="//a[text()='Complete profile']")
	private WebElement completeprofile;
	
	//test case 3
	
	@FindBy(xpath="//div[@class='nI-gNb-drawer__icon']")
	private WebElement profiletab;
	
	@FindBy(xpath="//a[@title='Logout']")
	private WebElement logoutbtn;
	
	// initialization of data member of homepage using constructor
	
	public Naukri_Home_page_POM(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	// utilization of data member of homepages 
	
	public void Clickonsearchbar() {
		
		searchbar.click();
	}
	
	public void entrekeyword() {
	
		keyword.sendKeys("QA Automation");
	}
	
	public void clickonsearchbtn() {
		
		searchbtn.click();
	}
	
	public void presenceofcompleteprofile() {
		
	// to check the complete procile btn is displayed or not
		
	if(completeprofile.isDisplayed()) {
		
		System.out.println("complete profile button is displayed succesfully");
	
	}
	
	else {
		
		System.out.println("complete profile button is not displayed succesfully");
	}
	 
	}
	
	public void clickonprofiletab() {
		profiletab.click();
	}
	
	public void clickonlogoutbtn() {
		
		logoutbtn.click();
	}
}
