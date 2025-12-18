package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test
	  public void Dhoni() {
		  Reporter.log("Dhoni score is 91",true);
	  }
	
	@Test
	  public void Virat() {
		  Reporter.log("virat score is 90",true);
	  }
	
	@Test(enabled=false)
	  public void Sachin() {
		  Reporter.log("sachin  score is 200",true);
	  }
	
	
}
