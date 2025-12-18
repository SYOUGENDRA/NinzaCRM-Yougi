package testng;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SoftAssert {
  @Test
  
  public void Demo1(){
	  String expectedTitle = "Instagram";
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		String actualTitle = driver.getTitle();
		
		
		org.testng.asserts.SoftAssert soft = new org.testng.asserts.SoftAssert();
	    soft.assertEquals(actualTitle, expectedTitle);
		System.out.println("Step1");
		System.out.println("Step2");
		soft.assertAll();
  }
}
