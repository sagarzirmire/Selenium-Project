package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_4 {

	

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		 WebDriver driver= new ChromeDriver();
		 
		 driver.get("https://www.naukri.com/");
		 
		 
		 // to verify the Remote text is present on the web page or not 
		 
		 WebElement verifytxt=driver.findElement(By.xpath("//span[text()='Remote']")); 
		
		String Acttxt= verifytxt.getText();
		 System.out.println(Acttxt);
		 
		 String Exptxt="Remote";
		 
		 if(Acttxt.equals(Exptxt)) {
			 
			 System.out.println("the text is present");
		 }
		 else {
			 
			 System.out.println("the text is not present");
		 }
		 
		 
		 // to verify the title of web page
		 
		String Acttitleofpage= driver.getTitle();
		 System.out.println(Acttitleofpage);
		 
		String Exptitleofpage= "Jobs - Recruitment - Job Search - Employment - Job Vacancies - Naukri.com";
		 
		 if(Acttitleofpage.equals(Exptitleofpage)) {
			 
			 System.out.println("title is correct");
		 }
		 else {
			 
			 System.out.println("title is incorrect");
		 }
		 
		 Thread.sleep(2000);
		 
		 driver.close();
	}

}
