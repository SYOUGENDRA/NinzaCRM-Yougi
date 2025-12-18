package Product;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import base.BaseClass;
import genericutility.ExcelFileUtility;
import genericutility.JavaUtility;
import genericutility.WebDriverUtility;
import objectrepository.HomePage;
import objectrepository.LoginPage;
import objectrepository.ProductPage;

public class ProductTest extends BaseClass{
	@Test(groups = "regression")

	public void toCreateProductTest() throws Throwable {
		ExcelFileUtility eutil=new ExcelFileUtility();
		JavaUtility jutil= new JavaUtility();
		
		// login 
		
		String prodname = eutil.toreadfromExcelfile("ProductD", 1, 0);
		String quantity1= eutil.toreadfromExcelfile("ProductD", 1, 1);
		String price1 = eutil.toreadfromExcelfile("ProductD", 1, 2);



	// enter details 
		
		ProductPage pp=new ProductPage(driver);
	    HomePage hp=new HomePage(driver);

		hp.getProduct().click(); 
		pp.getAddProductBtn().click();
		//driver.findElement(By.xpath("//span[contains(text(),'Add Product')]")).click(); 
         pp.getProductname().sendKeys(prodname+jutil.togetRandomNo());
		//driver.findElement(By.name("productName")).sendKeys(prodname+jutil.togetRandomNo()); 
         WebElement categorydropdown =pp.getProdCategory();
		//WebElement categorydropdown = driver.findElement(By.name("productCategory")); 
		// Dropdown 1 
		wutil.select("Electricals", categorydropdown);
          
		WebElement quantity = pp.getQuantity(); 
          //WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear(); 
		quantity.sendKeys(quantity1); 

		WebElement price = pp.getPrice();
		price.clear(); 
		price.sendKeys(price1); 
		// DropDown 2 
	
		
				WebElement vendordropdown = pp.getVendor();
				wutil.select(vendordropdown, 2); 
				pp.getAddProdSumbitBtn().click();
				//driver.findElement(By.xpath("//button[contains(text(),'Add')]")).click(); 
				Thread.sleep(2000); 
				
				driver.findElement(By.xpath("//button[@aria-label='close']")).click(); 
//				// logout 
//				
////				WebElement icon =  hp.getUsericon();
////			  	wutil.mouseHoverOnWebElement(driver, icon);
//			  	//driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
//			  	
//			  	Thread.sleep(2000);
//				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']")); 
//				wutil.mouseHoverOnWebElement(driver, icon);
//				driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click(); 
//				driver.quit(); 
	}
}
