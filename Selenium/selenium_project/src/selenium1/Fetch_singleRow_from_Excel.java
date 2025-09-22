package selenium1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fetch_singleRow_from_Excel {

	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		String path ="D:\\Seleniumsheet.xlsx";
//		
//		FileInputStream file= new FileInputStream(path);
//		
//		Workbook wb=  WorkbookFactory.create(file);
//		
//        Sheet sh =wb.getSheet("Sheet1");
//       
//        // Fetch numeric from excel
//      
//        Row r =sh.getRow(16);
//        
//        Cell c =r.getCell(4);
//        
//        long numericvalue =(long) c.getNumericCellValue();
//        
//        System.out.print(numericvalue+ " ");
//        
		
		String data= ExcelSheetReading.getDataFromExcel(path, "Sheet1", 16, 4);
		
		System.out.println(data);
		
		
        }
       
		
        
	}


