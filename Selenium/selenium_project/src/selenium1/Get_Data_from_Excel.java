package selenium1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Get_Data_from_Excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		

		FileInputStream file= new FileInputStream("D:\\Seleniumsheet.xlsx");
		
		
		//to open a excel sheet we need to call "create()" static method of "WorkbookFactory" class
		
		
		String data=WorkbookFactory.create(file).getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		
		System.out.println(data);
		
	}

}
