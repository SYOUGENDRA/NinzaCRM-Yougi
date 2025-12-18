package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {

	
	  @Test(priority=2)
	  public void amazon() {
		  Reporter.log("Amazon is executed",true);
	  }
	  
	  @Test(priority=-1)
	  public void cricbuzz() {
		  Reporter.log("cricbuzz is executed",true); 
	  }
	  
	  @Test(priority=1)
	  public void baskinrobbins() {
		  Reporter.log("baskinrobbins is executed",true);  
	  }
	  
	  @Test(priority=1)
	  public void bigbasket() {
		  Reporter.log("bigbasket is executed",true);
	  }
}
