package base;

import java.lang.reflect.Method;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentTest;

import utils.*;

public class BaseTest {

    @BeforeMethod
    public void setup(Method method) {
        DriverFactory.initDriver();
        ExtentManager.startTest(method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(result.getName());
            ((ExtentTest) ExtentManager.getTest()).fail("Test Failed, Screenshot attached")
                    .addScreenCaptureFromPath(screenshotPath);
        }

        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void generateReport() {
        ExtentManager.flush();
    }
}