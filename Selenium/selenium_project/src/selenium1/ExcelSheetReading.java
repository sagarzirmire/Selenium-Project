package selenium1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelSheetReading {

	// generic method to get excel sheet data
	
	public static String getDataFromExcel(String path, String sheet,int row, int cell) throws EncryptedDocumentException, IOException {
		
		FileInputStream file= new FileInputStream(path);
		Workbook wb= WorkbookFactory.create(file);
		
		Sheet sh= wb.getSheet("Sheet1");
		
		Row r=sh.getRow(row);
		
		Cell c= r.getCell(cell);
		
		//long data= (long)c.getNumericCellValue();
		
		String data= c.getStringCellValue();
		
		return data;
		
		
		
		
	}
	
	
	
}
