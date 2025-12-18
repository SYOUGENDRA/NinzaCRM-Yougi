package Campaign;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseClass;
import genericutility.ExcelFileUtility;
import genericutility.JavaUtility;

import genericutility.WebDriverUtility;
import objectrepository.CampaignPage;
import objectrepository.HomePage;
import objectrepository.LoginPage;
@Listeners(ListenersUtility.ListernerImplementation.class)

public class CamapaignTest  extends BaseClass {

	@Test(groups = "regression")

	public void toCreateCampaignWithExpDateTest() throws Throwable,IOException {

		ExcelFileUtility eutil=new ExcelFileUtility();
		JavaUtility jutil= new JavaUtility();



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
		
		//driver.findElement(By.xpath("//button[@aria-label='close']")).click(); 
		 driver.findElement(By.xpath("//button[@aria-label='close']")).click();

		//driver.close();




	}
	//

	@Test(groups = "smoke")
	public void toCreateCampaignWithMandatoryFieldsTest() throws Throwable {
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		//String datereq = jutil.togetRequireddate(30);

		String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
		String target = eutil.toreadfromExcelfile("Campaign", 1, 3);
		// create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampBtn().click();
		CampaignPage cp = new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		WebElement size= cp.getTargetTF();
		size.clear();
		size.sendKeys(target);
		cp.getCreateCampSubmitBtnTF().click();
		// validation
		WebElement toastmsg = cp.getToastmsg();
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(campname)) {
			System.out.println("campaign created");
		}
		else {
			System.out.println("campaign not created");
		}
		
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		
	  	
	  	//driver.findElement(By.xpath("//div[@class='user-icon']"));
	  	
	  	
 
		
	}
			
			
//			
//			@Test(groups="smoke")
//			public void toCreateCampaignWithExpDateTest() throws Throwable {
//			
//			ExcelFileUtility eutil = new ExcelFileUtility();
//			JavaUtility jutil = new JavaUtility();
//			
//			String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
//			String target = eutil.toreadfromExcelfile("Campaign", 1, 3);
//			String daterequired = jutil.togetRequireddate(30);
//			// create campaign
//			HomePage hp = new HomePage(driver);
//			hp.getCreateCampBtn().click();
//			CampaignPage cp = new CampaignPage(driver);
//			cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
//			WebElement size=cp.getTargetTF();
//			size.clear();
//			cp.getTargetTF().sendKeys(target);
//			WebElement expClosedate = cp.getDateTF();
//			wutil.passInput(driver, expClosedate, daterequired);
//			cp.getCreateCampSubmitBtnTF().click();l
//			// validation
//			WebElement toastmsg = cp.getToastmsg();
//			wutil.waitForVisibilityOfElement(driver, toastmsg);
//			String msg = toastmsg.getText();
//			Assert.assertTrue(msg.contains(campname));
//			Thread.sleep(5000);
//			cp.getClosemsg().click();
//			}
			
			
	@Test(groups = "smoke")
	public void toCreateCampaignWithStatusTest() throws Throwable {
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		String campname = eutil.toreadfromExcelfile("Campaign", 1, 2);
		String target = eutil.toreadfromExcelfile("Campaign", 1, 3);
		String status = eutil.toreadfromExcelfile("Campaign", 1, 4);
		String daterequired = jutil.togetRequireddate(30);
		// create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampBtn().click();
		CampaignPage cp = new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname);
		cp.getStatusTF().sendKeys("pass");
		cp.getTargetTF().sendKeys(target);
		WebElement expClosedate = cp.getDateTF();
		wutil.passInput(driver, expClosedate, daterequired);
		cp.getCreateCampSubmitBtnTF().click();
		// validation
		WebElement toastmsg = cp.getToastmsg();
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(campname)) {
			System.out.println("campaign created");
		}
		else {
			System.out.println("campaign not created");
		}
		 driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}
}
