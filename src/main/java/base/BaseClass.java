package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericutility.PropertiesFileUtility;
import genericutility.WebDriverUtility;
import objectrepository.HomePage;
import objectrepository.LoginPage;

public class BaseClass {

	public WebDriver driver = null;
	public static WebDriver sdriver = null;// for listerner purpose
	public PropertiesFileUtility plib = new PropertiesFileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforeSuite() {
		Reporter.log("establish database connectivity",true);
	}
	@BeforeTest(groups = {"smoke","regression"})
	public void beforeTest() {
		Reporter.log("preconditions",true);
	}
	
	
	@BeforeClass(groups = {"smoke","regression"})
	public void beforeClass( ) throws Throwable  {
		//String BROWSER = plib.toReaddatafrompropertiesFile("Browser");
		String BROWSER = System.getProperty("BROWSER");
		if (BROWSER.equals("Chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>(); 
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(settings); 
			//driver = new ChromeDriver();
		} else if (BROWSER.equals("Edge")){
			driver = new EdgeDriver();
		} else if (BROWSER.equals("Firefox")) {
			driver = new FirefoxDriver();
		}
		sdriver=driver;
		Reporter.log("launching browser",true);
		
	}
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforeMethod() throws Throwable {
		String URL = plib.toReaddatafrompropertiesFile("Url");
		String USERNAME = plib.toReaddatafrompropertiesFile("Username");
		String PASSWORD = plib.toReaddatafrompropertiesFile("Password");
		driver.manage().window().maximize();
		wutil.waitForPagetoLoad(driver);
		driver.get(URL);
		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPwdTF().sendKeys(PASSWORD);
		lp.getLoginBtn().click();
		Reporter.log("Login done",true);
	}
	@AfterMethod(groups = {"smoke","regression"})
	public void afterMethod() {
		
		HomePage hp = new HomePage(driver);
		WebElement icon=hp.getUsericon();
		wutil.mouseHoverOnWebElement(driver, icon);
		hp.getLogoutBtn().click();
		Reporter.log("logout done",true);
		
		}
	
	@AfterClass(groups = {"smoke","regression"})
	public void afterClass() {
		driver.quit();
		Reporter.log("closing browser",true);
	}
	@AfterTest(groups = {"smoke","regression"})
	public void afterTest() {
		Reporter.log("post conditions",true);
	}
	@AfterSuite(groups = {"smoke","regression"})
	public void afterSuite() {
		Reporter.log("closeDB connection",true);
	}
}
	