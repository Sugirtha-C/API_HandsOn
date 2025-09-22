package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.util.HashMap;
import java.util.Map;

public class ExtentReportManager implements ITestListener {

    private ExtentReports extent; // Core object to manage the entire report
    private ExtentSparkReporter reporter; // Configuring the HTML report
    private Map<String, ExtentTest> classTests; // Map to keep track of ExtentTest instances for each test class

    @Override
    public void onStart(ITestContext context) {
        // Initialize the ExtentReports object and map
        extent = new ExtentReports();
        classTests = new HashMap<>();
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Get the class name and method name
        String className = result.getTestClass().getName();
        String methodName = result.getMethod().getMethodName();

        // Create a dynamic report path based on the test class name
        String reportPath = System.getProperty("user.dir") + "/src/test/resources/TestReport/" + className + ".html";

        // Initialize ExtentSparkReporter if not already done
        if (reporter == null) {
            reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setDocumentTitle("API Testing Report");
            reporter.config().setReportName("API Testing Report for " + className);

            // Attach reporter to ExtentReports
            extent.attachReporter(reporter);
            extent.setSystemInfo("Browser", "Chrome");
        }

        // Create a new test entry in the report
        ExtentTest extentTest = extent.createTest(methodName);
        extentTest.createNode(methodName);
        classTests.put(className, extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest extentTest = classTests.get(result.getTestClass().getName());
        if (extentTest != null) {
            extentTest.log(Status.PASS, "Test passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest extentTest = classTests.get(result.getTestClass().getName());
        if (extentTest != null) {
            extentTest.log(Status.FAIL, "Test failed");
            extentTest.fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest extentTest = classTests.get(result.getTestClass().getName());
        if (extentTest != null) {
            extentTest.log(Status.SKIP, "Test skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        // Flush all reports
        if (extent != null) {
            extent.flush();
        }
    }
}
