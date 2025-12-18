package testng;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DP {

	@Test(dataProvider = "loginDetails")
	
	public void login(String username,String password) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("http://49.249.28.218:8098/ ");
		 driver.findElement(By.id("username")).sendKeys(username);
		
		driver.findElement(By.id("inputPassword")).sendKeys(password);
       
      driver.findElement(By.xpath("//button[text()='Sign In']")).click();
      Thread.sleep(2000);
	}
//	
//	
//	@DataProvider
//	public Object[][] loginDetails() {
//		
//		Object[][] objarr=new Object[3][2];
//		
//		objarr[0][0]="Dhoni";
//		objarr[0][1]="Dhoni7";
//		objarr[1][0]="Virat";
//		objarr[1][1]="Virat18";
//		objarr[2][0]="Sachin";
//		objarr[2][1]="Sachin10";
//		
//		return objarr;
//		
//	}
	
	@DataProvider(name = "loginDetails")
	public  Object[][] getLoginData() throws Exception {

		File excel = new File("./src/test/resources/multipledata.xlsx");
		System.out.println(excel.exists());
//	    FileInputStream fis = new FileInputStream(excel);
//	    XSSFWorkbook wb = new XSSFWorkbook(fis);
//	    
//	    XSSFSheet sh = wb.getSheet("Sheet1");
//	    Row row1 = sh.getRow(1);
//		String UN = row1.getCell(0).getStringCellValue();
//		String PWD = row1.getCell(1).getStringCellValue();
	    FileInputStream fis = new FileInputStream("C:\\Users\\Yougendra\\Desktop\\Advance selenium\\multipledata.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 int rowCount =sh.getLastRowNum();
		 Object[][] objarr=new Object[rowCount][2];
		 for(int i=0;i<rowCount;i++) {
			 objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			 objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
			 
		 }
		 return objarr;
		
	}
}
