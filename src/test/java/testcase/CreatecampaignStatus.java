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
import genericutility.JavaUtility;
import objectrepository.CampaignPage;
import objectrepository.HomePage;
import objectrepository.LoginPage;

public class CreatecampaignStatus {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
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
		
//				ChromeOptions settings = new ChromeOptions();
//				Map<String, Object> prefs = new HashMap<>(); 
//				prefs.put("profile.password_manager_leak_detection", false);
//				settings.setExperimentalOption("prefs", prefs);
//				WebDriver driver=new ChromeDriver(settings); 
				
				//WebDriver driver=new ChromeDriver();
				 driver.manage().window().maximize();
				 wutil.waitForPagetoLoad(driver);
//				 driver.get("http://49.249.28.218:8098/ ");
//				 WebElement username = driver.findElement(By.id("username"));
//				 username.sendKeys("rmgyantra");
//				WebElement password = driver.findElement(By.id("inputPassword"));
//		        password.sendKeys("rmgy@9999");
//		      driver.findElement(By.xpath("//button[@type='submit']")).click();
				 driver.get(URL);
//					driver.findElement(By.id("username")).sendKeys(USERNAME);
//					 
//					driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
//			       
//			      driver.findElement(By.xpath("//button[text()='Sign In']")).click();
			      
				 LoginPage lp=new LoginPage(driver);
					lp.getUsernameTF().sendKeys(USERNAME);
					 lp.getPwdTF().sendKeys(PASSWORD);
					lp.getLoginBtn().click();
				 
			      String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
			         String target = eutil.toreadfromExcelfile("Campaign", 1, 3);
			         String status = eutil.toreadfromExcelfile("Campaign", 1, 4);
		      
		      //create campaign
		      
//		      driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
//		      driver.findElement(By.name("campaignName")).sendKeys(campname+jutil.randomAlphabets());
//		    
//		      driver.findElement(By.name("campaignStatus")).sendKeys(status);
			         
			         HomePage hp= new HomePage(driver);
			         hp.getCreateCampBtn().click();
			         
			          CampaignPage cp= new CampaignPage(driver);
			          cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
			          cp.getStatusTF().sendKeys(status);
			        
			         WebElement size = cp.getTargetTF();       
//		      WebElement size = driver.findElement(By.name("targetSize"));
		      size.clear();
		      size.sendKeys(target);
		      
		      
		        //driver.findElement(By.name("expectedCloseDate")).sendKeys(datereq);
		        Thread.sleep(2000);
		        //driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		        cp.getCreateCampSubmitBtnTF().click();
		     // driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		      
		      //validation
		      
		        WebElement toastmsg = cp.getToastmsg();
		        wutil.waitForVisibilityOfElement(driver, toastmsg);
		          
		      String msg = toastmsg.getText();
		      
		      if(msg.contains(campname)) {
		    	 System.out.println("campaign created");
		      }
		      else {
		    	  System.out.println("campagin not created");
		      }
		      
		      
		     
		  	WebElement icon =  hp.getUsericon();
		  	wutil.mouseHoverOnWebElement(driver, icon);
		  	//driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		  	
		  	Thread.sleep(2000);
		  	//driver.close();
		      
		      
		        

			}

	}


