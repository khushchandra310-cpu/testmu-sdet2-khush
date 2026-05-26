package listeners;

import base.DriverFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        System.out.println("STARTED: "
                + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println("PASSED: "
                + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("FAILED: "
                + result.getName());

        if (DriverFactory.driver != null) {

            ScreenshotUtils.captureScreenshot(
                    DriverFactory.driver,
                    result.getName()
            );
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("Execution Finished");
    }
}