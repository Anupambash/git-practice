package com.pandemic.cucumber.definations;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.pandemic.cucumber.utils.DriverSetup;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class Hooks {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static WebDriver driver;

    @Before
    public void setup(Scenario scenario) {
        driver = DriverSetup.getDriver();
        driver.manage().window().maximize();

        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("target/reports/ExtentReport.html");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }

        test = extent.createTest(scenario.getName());
        test.log(Status.INFO, "Scenario started: " + scenario.getName());

        System.out.println("Browser launched for: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
    	

    	if (scenario.isFailed()) {
    	    try {
    	        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

    	        String destinationPath = "target/reports/screenshots/" + scenario.getName().replace(" ", "_") + ".png";
    	        FileUtils.copyFile(screenshotFile, new File(destinationPath));    	       
    	        String relativePathForReport = "screenshots/" + scenario.getName().replace(" ", "_") + ".png";
    	        
    	       
    	        test.fail("Scenario Failed", MediaEntityBuilder.createScreenCaptureFromPath(relativePathForReport).build());
    	        
    	    } catch (IOException e) {
    	        test.log(Status.FAIL, "Failed to capture screenshot: " + e.getMessage());
    	    }

    	} else {
    	    test.log(Status.PASS, "Scenario Passed");
    	}

    	DriverSetup.quitDriver();
    	extent.flush();
    	System.out.println("Browser closed");
    }
}