package testcase;



import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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
import genericutility.JavaUtility;
import objectrepository.CampaignPage;
import objectrepository.HomePage;
import objectrepository.LoginPage;



public class CreateCampaignexpectedclosedDate {

	public static void main(String[] args) throws Throwable  {
		// TODO Auto-generated method stub
		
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
		//driver.findElement(By.id("username")).sendKeys(USERNAME);
		LoginPage lp=new LoginPage(driver);
		lp.getUsernameTF().sendKeys(USERNAME);
		 
		//driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
       lp.getPwdTF().sendKeys(PASSWORD);
      //driver.findElement(By.xpath("//button[text()='Sign In']")).click();
      lp.getLoginBtn().click();
      //date creation
      String datereq = jutil.togetRequireddate(30);
      
		///////by replacing with utility
  
        String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
         String target = eutil.toreadfromExcelfile("Campaign", 1, 3);
         //String status = eutil.toreadfromExcelfile("Campaign", 1, 4);
      
      
       
        //create campaign
        HomePage hp= new HomePage(driver);
        hp.getCreateCampBtn().click();
        //driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
        //driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.randomAlphabets());
         CampaignPage cp= new CampaignPage(driver);
         cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
         
       // WebElement size = driver.findElement(By.name("targetSize"));
        WebElement size = cp.getTargetTF();
        size.clear();
       size.sendKeys(target);
        cp.getDateTF().sendKeys(datereq);
        //driver.findElement(By.name("expectedCloseDate")).sendKeys(datereq);
        Thread.sleep(2000);
        //driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
        cp.getCreateCampSubmitBtnTF().click();
        
        //validation
       // WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
        WebElement toastmsg = cp.getToastmsg();
     wutil.waitForVisibilityOfElement(driver, toastmsg);
       
       String msg = toastmsg.getText();

     if(msg.contains(campname)) {
   	 System.out.println("campaign created");
     }
     else {
   	  System.out.println("campagin not created");
     }
   driver.findElement(By.xpath("//button[@aria-label='close']")).click();
    
     //driver.findElement(By.xpath("//button[@aria-label='close']")).click();
  	//logout actions
  	WebElement icon = hp.getUsericon();
  	//driver.findElement(By.xpath("//div[@class='user-icon']"));
  	wutil.mouseHoverOnWebElement(driver, icon);
  	hp.getLogoutBtn().click();
  	//driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
  	
  	
  	driver.close();
     
     


	}
	}

