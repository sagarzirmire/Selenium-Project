package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_7 {

public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
        WebDriver driver= new  ChromeDriver();
        
        driver.get("https://paytm.com/recharge");
     
        
      WebElement tab1= driver.findElement(By.xpath("//span[text()='Prepaid/Postpaid']"));    
       
        String s1= tab1.getText();
     
        System.out.println(s1);
       
        
        
        WebElement tab2= driver.findElement(By.xpath("//span[text()='Electricity']"));    
         
          String s2= tab2.getText();
       
          System.out.println(s2);
          
          
          WebElement tab3= driver.findElement(By.xpath("//span[text()='DTH']"));    
           
            String s3= tab3.getText();
         
            System.out.println(s3);
            
            
            WebElement tab4= driver.findElement(By.xpath("//span[text()='Metro']"));    
             
             String s4= tab4.getText();
           
              System.out.println(s4);
              
              
              WebElement tab5= driver.findElement(By.xpath("//span[text()='Broadband/Landline']"));    
               
                String s5= tab5.getText();
             
                System.out.println(s5);
                
                
                WebElement tab6= driver.findElement(By.xpath("//span[text()='Education']"));    
                 
                  String s6= tab6.getText();
               
                  System.out.println(s6);
                  
                  
                  WebElement tab7= driver.findElement(By.xpath("//span[text()='Pay Loan']"));    
                   
                    String s7= tab7.getText();
                 
                    System.out.println(s7);
                    
                    
                    WebElement tab8= driver.findElement(By.xpath("//span[text()='Invest in Stocks']"));    
                     
                       String s8= tab8.getText();
                   
                      System.out.println(s8);
                      
                      
                      WebElement tab9= driver.findElement(By.xpath("//span[text()='Book a Cylinder']"));    
                       
                       String s9= tab9.getText();
                     
                        System.out.println(s9);
                        
                        
                WebElement tab10= driver.findElement(By.xpath("//span[text()='Paytm First']"));    
                        
                String s10= tab10.getText();
                       
                System.out.println(s10);
                          
                         
                WebElement tab11= driver.findElement(By.xpath("//span[text()='Insurance/LIC Premium']"));    
                           
               String s11= tab11.getText();
                         
               System.out.println(s11);
                            
                            
               Thread.sleep(2000);
               driver.close();
                            
	}

}

