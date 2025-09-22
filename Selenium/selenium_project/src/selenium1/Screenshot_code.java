package selenium1;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;



//     to take a screenshot code with date and time


public class Screenshot_code {

	
	public static void screenshot(WebDriver driver) throws IOException {
		

		Date d = new Date();
		
        SimpleDateFormat set= new SimpleDateFormat( "(dd-MM-yyyy)_(HH-mm-ss)");
        String date = set.format(d);

		
	 File source =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
	 File destination= new File("C:\\Users\\sagar\\OneDrive\\Desktop\\facebook"+date+ ".jpg");
	 
	 FileHandler.copy(source, destination);
	 
	}
	
	
	
}
