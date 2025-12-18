package testng;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssset {

	@Test
	
	public void Demo() {
		
		String expectedTitle = "Instagam";
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		@Nullable
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
		System.out.println("Step1");
		System.out.println("Step2");
	
	}
	
}
