package testng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Configuration {
  @Test
   public void f(){
	  Reporter.log("testcase",true); 
	  
   }
  @BeforeSuite
  
  public void  beforesuite() {
	  Reporter.log("DB OPEN",true);
  }
  @BeforeMethod
  public void beforemethod(){
	  Reporter.log("login",true);
	  
   }
  @AfterMethod
  public void aftermethod(){
	  Reporter.log("logout",true); 
	  
   }
  @BeforeClass
  public void beforeclass(){
	  Reporter.log("lanuch the browser",true); 
	  
   }
  @AfterClass
  public void afterclass(){
	  Reporter.log("close the browser",true); 
	  
   }
  @BeforeTest
  public void beforeTest(){
	  Reporter.log("pre condition",true); 
	  
   }
  @AfterTest
  public void aftertest(){
	  Reporter.log("posts condition",true); 
	  
   }
@AfterSuite
  public void  aftersuite() {
	  Reporter.log("DBclose",true);
}


}
