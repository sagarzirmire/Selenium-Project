package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Customize_Dropdown {

	public static void main(String[] args) {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(138)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://cetcell.mahacet.org/");
		
		WebElement download=driver.findElement(By.xpath("//ul[@id=\"menu-1-cfe6ae2\"] //li[@class=\"menu-item menu-item-type-custom menu-item-object-custom menu-item-has-children menu-item-25082\"] //a[contains(@id,'sm-175345')]"));
		
		Actions act= new Actions(driver);
		act.moveToElement(download);
	}

}
