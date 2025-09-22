package selenium1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_5 {

	

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        // verify that check box is selected or Not
        
        WebElement checkbox=driver.findElement(By.xpath("//input[@type='checkbox']"));
        
        boolean result=checkbox.isSelected();
       
       // System.out.println(result); //it return false bcz checkbox is not selected
        
        if(result) {
        	
        	System.out.println("Test case fail");
        }
        else {
        	
        	System.out.println("Test case pass");
        }
        
        Thread.sleep(3000);
        // verify that if we click checkbox then new three option are open on webpage
    
            checkbox.click();
             
            boolean text1 =checkbox.isSelected();  
        
             System.out.println(text1);
             
             if(text1) {
            	 
            	 System.out.println("check box is selected");
             }
             else {
            	 
            	 System.out.println("checkbox is not selected");
             }
             
             Thread.sleep(3000);
             // verify 3 options are displayed 
             
             WebElement text2=driver.findElement(By.xpath("//label[text()='Select a Security Question']"));
             
             boolean result1=text2.isDisplayed();
             System.out.println(result1);
             
             WebElement text3=driver.findElement(By.xpath("//label[text()='Enter an Answer']"));
             
             boolean result2=text3.isDisplayed();
             System.out.println(result2);
             
             WebElement text4=driver.findElement(By.xpath("//label[text()='Enter an Answer']"));
             boolean result3=text4.isDisplayed();
             System.out.println(result3);
             
             Thread.sleep(3000);
             
             checkbox.click();
             
             Thread.sleep(3000);
             
           // uncheck the checkbox and verify 3 option is not displayed
           
            boolean result4= checkbox.isSelected();
            
            if (result4) {
            	
            	System.out.println("checkbox isselected");
            }
            else {
            	
            	System.out.println("checkbox is not selected");
            }
      
            Thread.sleep(3000);
            
            // verify again 3 options is displayed or not
            
           boolean result5 = text2.isDisplayed();
           
           boolean result6= text3.isDisplayed();
           
           boolean result7=text4.isDisplayed();
           
           if(result5 && result6 && result7 ) {
        	   
        	   System.out.println("test case fail " +"  "+ "options are not displayed");
        	   
           }
           
           else
           {
        	   System.out.println("test case pass"  + "  " + "options are not displayed");
           }
           
           
            Thread.sleep(3000);
             
            driver.close();
	}  
}


