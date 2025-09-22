package selenium1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {

		System.getProperty("webdriver.chrome.driver","C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(138)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.get("https://www.deadlinkchecker.com/");

		// we found list of web elements means all multiple broken links of app i.e why
		// we use list

		// here we use "tagname" locator bcz our links are present always in "a" tagname
		// and "href" attribute

		List<WebElement> links = driver.findElements(By.tagName("a"));

		for (WebElement link : links) {
			
		    String url = link.getAttribute("href");
		   
		    // if URL is "Null" and Url start's with "Http" is it means the link is broken
		    
		    if (url != null && url.startsWith("http")) {
		    	
		        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
		        
		        connection.connect();

		        int responseCode = connection.getResponseCode();

		        if (responseCode >= 400) {
		        	
		            System.out.println(url + " → Link is broken (Response code: " + responseCode + ")");
		        }
		    }
		}
		
		driver.close();
		}
		
	}

