package selenium1;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Desktop_Date_Time_code {


	public static void datetime(){
		

        // Get the current date and time to use in the filename
		
		Date d = new Date();
		
        SimpleDateFormat set= new SimpleDateFormat( "(dd-MM-yyyy)_(HH-mm-ss)");
        String date = set.format(d);

	}
	

	}


