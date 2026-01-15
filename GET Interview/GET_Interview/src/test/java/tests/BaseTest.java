package tests;

import base.BasePage;
import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * BaseTest - Foundation class for all test classes
 * Handles WebDriver setup and teardown
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Initialize WebDriver
        driver = BasePage.initializeDriver();
        Reporter.log("Browser initialized successfully");

        // Navigate to base URL
        driver.get(ConfigReader.getBaseUrl());
        Reporter.log("Navigated to: " + ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Take screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshotOnFailure(result.getName());
        }

        // Quit browser
        if (driver != null) {
            driver.quit();
            Reporter.log("Browser closed successfully");
        }
    }

    /**
     * Take screenshot on test failure
     */
    protected void takeScreenshotOnFailure(String testName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String screenshotName = testName + "_" + timestamp;

            BasePage basePage = new BasePage(driver) {};
            String screenshotPath = basePage.takeScreenshot(screenshotName);

            if (screenshotPath != null) {
                Reporter.log("Screenshot saved: " + screenshotPath);
                Reporter.log("<a href='" + new File(screenshotPath).getAbsolutePath() + "'>Screenshot</a>");
            }
        } catch (Exception e) {
            Reporter.log("Failed to capture screenshot: " + e.getMessage());
        }
    }

    /**
     * Get WebDriver instance
     */
    protected WebDriver getDriver() {
        return driver;
    }
}
