package generic_Methods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelsheetdatareading {

	public static String getDataFromExcel(String path, String sheet,int r1, int c1) throws EncryptedDocumentException, IOException {
		
		FileInputStream file= new FileInputStream(path);
		Workbook wb= WorkbookFactory.create(file);
		
		Sheet sh= wb.getSheet("Sheet1");
		
		Row r=sh.getRow(r1);
		
		Cell c= r.getCell(c1);
		
		//long data= (long)c.getNumericCellValue();
		
		String data= c.getStringCellValue();
		
		return data;
		
	}
	
}
