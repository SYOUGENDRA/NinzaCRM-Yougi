package testng;

import org.testng.Assert;
import org.testng.annotations.Test;import ListenersUtility.ListernerImplementation;

public class InvoiceTest {

	
	@Test(retryAnalyzer= ListenersUtility.RetryListernerimplementation.class)
	
	public void invoicetest() {
		System.out.println("invoice");
		Assert.assertEquals("hdfc", "hdfx");
	}
}
