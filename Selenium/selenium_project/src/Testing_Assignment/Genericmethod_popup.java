package Testing_Assignment;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class Genericmethod_popup {

	
	public static void swithWindowByTitle(WebDriver driver, String exptitle) {
		
		Set<String> alladdress= driver.getWindowHandles();
		
		for(String singleadd: alladdress) {
			
			driver.switchTo().window(singleadd);
			
			String acttitle= driver.getTitle();
			
			if(acttitle.equals(exptitle)) {
				
				
				System.out.println("Switch to window having title :- "+"  " +acttitle);
				
				break; 
			}
		}
		
	}
	
}
