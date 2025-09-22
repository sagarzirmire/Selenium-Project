package generic_Methods;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Desktopdatetimecode {

	public static void datetime(){
		

        // Get the current date and time to use in the filename
		
		Date d = new Date();
		
        SimpleDateFormat set= new SimpleDateFormat( "(dd-MM-yyyy)_(HH-mm-ss)");
        String date = set.format(d);

	}
	

}
