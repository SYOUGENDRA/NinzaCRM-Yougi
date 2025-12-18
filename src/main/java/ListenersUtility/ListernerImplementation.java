package ListenersUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseClass;


public class ListernerImplementation implements ITestListener,ISuiteListener{

	ExtentSparkReporter spark;
	ExtentReports report;
	ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		
		Date d= new Date();
		String newDate = d.toString().replace(":", "_").replace(" "," _");
		
		spark=new ExtentSparkReporter("./AdvanceReport/report_"+newDate+".html");
	    spark.config().setDocumentTitle("Ninza CRM");
	    spark.config().setReportName("CRM");
	    spark.config().setTheme(Theme.DARK);
	    
	    report=new ExtentReports();
	    report.attachReporter(spark);
	    report.setSystemInfo("OS", "Window10");
	    
		Reporter.log("Report config",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		Reporter.log("Report backup",true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,"===="+result.getMethod().getMethodName()+"Execution START");
				//Reporter.log("===="+result.getMethod().getMethodName()+"Execution STARTED===",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS,"===="+result.getMethod().getMethodName()+"Execution SUCCESS");
		//Reporter.log("===="+result.getMethod().getMethodName()+"Execution SUCCESS==",true);	
	}

	@Override
	public void onTestFailure(ITestResult result) {
  
		String testName = result.getMethod().getMethodName();
		
		Date d= new Date();
		String newDate = d.toString().replace(":", "_").replace(" "," _");
		
		TakesScreenshot ts =(TakesScreenshot) BaseClass.sdriver;
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp);
		test.log(Status.FAIL,"===="+result.getMethod().getMethodName()+"Execution FAIL");
		
		//Reporter.log("===="+result.getMethod().getMethodName()+"Execution FAILED===",true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP,"===="+result.getMethod().getMethodName()+"Execution SKIP");
		//Reporter.log("===="+result.getMethod().getMethodName()+"Execution SKIPPED===",true);///okkkkkkk
	}

	
	
	
	
}
