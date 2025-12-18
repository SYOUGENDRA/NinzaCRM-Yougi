package DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToreaddatafromMultipleRows {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		 FileInputStream fis= new FileInputStream("./src/test/resources/multipledata.xlsx");
		    Workbook wb=WorkbookFactory.create(fis);
		    Sheet sh = wb.getSheet("Sheet1");
		    int rowCount =sh.getLastRowNum();
		    for(int i=1;i<=rowCount;i++) {
		    	String prodcat = sh.getRow(i).getCell(0).getStringCellValue();
		    	String prodname= sh.getRow(i).getCell(1).getStringCellValue();
		    	System.out.println(prodcat+"--"+prodname);
		    }
	}

}
