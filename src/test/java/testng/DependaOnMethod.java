package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependaOnMethod {
	@Test
	  public void createAcc() {
		  Reporter.log("create successfully",true);
	  }
	@Test(dependsOnMethods = "createAcc")
	public void editAcc() {
		 Reporter.log("edit successfully",true);
	}
	
	@Test(dependsOnMethods = {"editAcc","createAcc"})
	public void deleteAcc() {
		 Reporter.log("deleted acc successfully",true);
	}
}
