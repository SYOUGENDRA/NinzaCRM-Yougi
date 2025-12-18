package genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {

	public String toreadfromExcelfile(String Campaign,int rowNum,int cellNum) throws Throwable {
	
	FileInputStream fis= new FileInputStream("C:\\Users\\Yougendra\\Desktop\\Advance selenium\\testscript.xlsx");
    Workbook wb=WorkbookFactory.create(fis);
    String data = wb.getSheet(Campaign).getRow(rowNum).getCell(cellNum).getStringCellValue();
    wb.close();
	return data;
}
	
	public int togetLastRowNum(String ProductD) throws Throwable {
		FileInputStream fis= new FileInputStream(".C:\\Users\\Yougendra\\Desktop\\Advance selenium\\testscript.xlsx");
	    Workbook wb=WorkbookFactory.create(fis);
	    Sheet sh= wb.getSheet(ProductD);
	    int rowCount=sh.getLastRowNum();
		return rowCount;
	    
	    
	}
}