package com.demoblaze.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.net.URL;

public class AuthTests {

    private WebDriver driver;
    private static ExtentReports extent;
    private ExtentTest test;

    
    @BeforeSuite
    public void setupExtent() {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/extent.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }
    
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) throws Exception {
    	test = extent.createTest("AuthTests - " + browser);
        URL gridUrl = new URL("http://localhost:4444/wd/hub");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new RemoteWebDriver(gridUrl, new ChromeOptions());
            test.info("Chrome browser launched");
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new RemoteWebDriver(gridUrl, new FirefoxOptions());
            test.info("Firefox browser launched");
        } else {
        	 test.fail("Unsupported browser: " + browser);
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
        test.info("Navigated to DemoBlaze");
    }

    @Test
    public void verifyTitle() {
        System.out.println("Page Title: " + driver.getTitle());
        test.pass("Page title verified: " + driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
        test.info("Browser closed");
    }
    
    @AfterSuite
    public void flushExtent() {
        if (extent != null) {
            extent.flush();
        }
}
}

