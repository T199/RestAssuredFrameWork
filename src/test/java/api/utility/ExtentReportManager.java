package api.utility;

import java.awt.event.ItemListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;
	public void onStart(ITestContext context) {
		String timestamp = new SimpleDateFormat("YYYY.MM.dd.HH.mm.ss").format(new Date());
		timestamp = timestamp.replace(".","_");
		repName="Test-Resport"+ timestamp +".html";
		//sparkReporter = new ExtentSparkReporter(".//reports"+repName);
		String reportPath = System.getProperty("user.dir") + File.separator + "reports" +File.separator + repName;
		System.out.println("path :"+ reportPath);
		sparkReporter = new ExtentSparkReporter(reportPath);
		sparkReporter.config().setDocumentTitle("Rest Assured Framework");
		sparkReporter.config().setReportName("Pet User names APi test");
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "pet store --Users APIt");
		extent.setSystemInfo("operating-system",System.getProperty("os.name"));
		extent.setSystemInfo("operating-system",System.getProperty("username"));
		extent.setSystemInfo("Environment","QA");		
	}
	public void onTestSuccess(ITestResult result) {
		test= extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.PASS, "Test Passed");
	}
	public void onTestFailure(ITestResult result) {
		test= extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.FAIL, result.getThrowable().getMessage());
	}
	public void onTestSkipped(ITestResult result) {
		test= extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.SKIP, result.getThrowable().getMessage());
	}
	public void onFinish(ITestContext context) {
	extent.flush();
}
}
