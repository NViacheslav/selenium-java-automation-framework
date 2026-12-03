package SeleniumProject.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import SeleniumProject.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	private static ExtentReports extentReports = ExtentReporterNG.getReportObject();
	private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	public static ExtentTest getTest() {
		return extentTest.get();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		if (extentTest.get() != null) {
			extentTest.get().log(Status.PASS, "Test Passed");
		}
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		if (extentTest.get() != null) {
			extentTest.get().fail(result.getThrowable());
		}

		WebDriver driver = null;

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException e) {
			e.printStackTrace();
		}

		if (driver != null) {
			String filePath = null;
			
			try {
				filePath = getScreenshot(result.getMethod().getMethodName(), driver);
			} catch (IOException e) {
				e.printStackTrace();
			}

			if (extentTest.get() != null && filePath != null) {
				try {
					extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

		ITestListener.super.onTestFailure(result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		if (extentTest.get() != null) {
			extentTest.get().log(Status.SKIP, "Test Skipped");
		}
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		extentReports.flush();
		extentTest.remove();
		ITestListener.super.onFinish(context);
	}

}
