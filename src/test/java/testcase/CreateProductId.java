package testcase;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.apache.commons.compress.archivers.cpio.CpioArchiveEntry;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import genericutility.ExcelFileUtility;
import genericutility.PropertiesFileUtility;
import genericutility.WebDriverUtility;
import genericutility.JavaUtility;
import objectrepository.LoginPage;
import objectrepository.ProductPage;

public class CreateProductId {

	public static void main(String[] args) throws Throwable {


		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelFileUtility eutil=new ExcelFileUtility();
		JavaUtility jutil= new JavaUtility();
		WebDriverUtility wutil=new WebDriverUtility();

		String BROWSER = putil.toReaddatafrompropertiesFile("Browser");
		String URL = putil.toReaddatafrompropertiesFile("Url");
		String USERNAME = putil.toReaddatafrompropertiesFile("Username");
		String PASSWORD = putil.toReaddatafrompropertiesFile("Password");


		WebDriver driver=null;


		if(BROWSER.equals("Chrome")) {



			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>(); 
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(settings); 
		}
		else if(BROWSER.equals("Edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")) {
			driver=new FirefoxDriver();
		}


		driver.manage().window().maximize(); 
		wutil.waitForPagetoLoad(driver);

		// login 
		driver.get(URL);
//		driver.findElement(By.id("username")).sendKeys(USERNAME);
//
//		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//
//		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		//		  driver.get("http://49.249.28.218:8098/"); 
		//		  driver.findElement(By.id("username")).sendKeys("rmgyantra"); 
		//		  driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999"); 
		//		  driver.findElement(By.xpath("//button[text()='Sign In']")).click(); 
		 LoginPage lp=new LoginPage(driver);
			lp.getUsernameTF().sendKeys(USERNAME);
			 lp.getPwdTF().sendKeys(PASSWORD);
			lp.getLoginBtn().click();
		
		String prodname = eutil.toreadfromExcelfile("ProductD", 1, 0);
		String quantity1= eutil.toreadfromExcelfile("ProductD", 1, 1);
		String price1 = eutil.toreadfromExcelfile("ProductD", 1, 2);



	// enter details 
		
		ProductPage pp=new ProductPage(driver);
	  

		driver.findElement(By.linkText("Products")).click(); 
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
		//		ChromeOptions setting = new ChromeOptions();
		//		Map<String, Object> pref = new HashMap<>(); 
		//		prefs.put("profile.password_manager_leak_detection", false);
		//		settings.setExperimentalOption("prefs", prefs);
		//		Thread.sleep(5000);
		
		//WebElement vendordropdown = driver.findElement(By.name("vendorId")); 
		
				WebElement vendordropdown = pp.getVendor();
				wutil.select(vendordropdown, 2); 
				pp.getAddProdSumbitBtn().click();
				//driver.findElement(By.xpath("//button[contains(text(),'Add')]")).click(); 
				Thread.sleep(2000); 
				
				driver.findElement(By.xpath("//button[@aria-label='close']")).click(); 
				// logout 
				
//				WebElement icon =  hp.getUsericon();
//			  	wutil.mouseHoverOnWebElement(driver, icon);
			  	//driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
			  	
			  	Thread.sleep(2000);
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']")); 
				wutil.mouseHoverOnWebElement(driver, icon);
				driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click(); 
				driver.quit(); 
	}
}

