package testcase;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericutility.ExcelFileUtility;
import genericutility.PropertiesFileUtility;
import genericutility.WebDriverUtility;
import objectrepository.HomePage;
import genericutility.JavaUtility;

public class CreateCampaignWithMandatoryFields {

	public static void main(String[] args) throws Throwable  {
		// TODO Auto-generated method stub
		//		ChromeOptions settings = new ChromeOptions();
		//		Map<String, Object> prefs = new HashMap<>(); 
		//		prefs.put("profile.password_manager_leak_detection", false);
		//		settings.setExperimentalOption("prefs", prefs);
		//		WebDriver driver=new ChromeDriver(settings); 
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
		Thread.sleep(2000);


		//WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		wutil.waitForPagetoLoad(driver);
		driver.get(URL);

		driver.findElement(By.id("username")).sendKeys(USERNAME);

		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);

		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		  String datereq = jutil.togetRequireddate(30);
	      
			///////by replacing with utility
	  
	        String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
	         String target = eutil.toreadfromExcelfile("Campaign", 1, 3);

		//create campaign
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.randomAlphabets());
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(target);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();



		// Validation
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		if (msg.contains(campname)) {

			System.out.println("Campaign created");
		} else {
			System.out.println("Campaign not created");
		}

//		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
//		//logout actions
//		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//		wutil.mouseHoverOnWebElement(driver, icon);
//		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
//		//driver.close();
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	    
	     //driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	  	//logout actions
		HomePage hp=new HomePage(driver);
	  	WebElement icon = hp.getUsericon();
	  	//driver.findElement(By.xpath("//div[@class='user-icon']"));
	  	wutil.mouseHoverOnWebElement(driver, icon);
	  	hp.getLogoutBtn().click();
	  	//driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
	  	
	  	
	  	driver.close();




	}

}
