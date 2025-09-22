package selenium1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cricbuzz {

	public static void main(String[] args) {

		System.setProperty("webdriver.driver.chrome","C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(138)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.cricbuzz.com/live-cricket-scorecard/114607/wi-vs-aus-1st-t20i-australia-tour-of-west-indies-2025");
		
		List<WebElement> list =driver.findElements(By.xpath("//div[@class='cb-col cb-col-100 cb-scrd-itms']//div[5]"));
		
		
		int max=0;
		
		for(WebElement w:list) {
			
			int score=Integer.parseInt(w.getText());
			
			if(score>max) {
				
				max=score;
			}
		}
		
		System.out.println("max score is :- "+max);
	}
}
