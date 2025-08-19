package com.pandemic.cucumber.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class DriverSetup {

    private static WebDriver driver;
    
    public static ConfigFileReader configFileReader = new ConfigFileReader();

    public static WebDriver getDriver() {
       if(driver==null) {
        	 driver = new ChromeDriver();}
        return driver;
       
    }

    
    public static String getVirusUrl() {
        return configFileReader.getViruspageUrl();
    }
    
    public static String getDistrictUrl() {
        return configFileReader.getDistrictpageUrl();
    }


    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null; 
        }
    }
}
