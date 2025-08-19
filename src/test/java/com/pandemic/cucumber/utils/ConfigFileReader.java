package com.pandemic.cucumber.utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {

    private Properties properties;
    private final String propertyFilePath = "src/test/java/com/pandemic/cucumber/configs/Configuration.properties"; 

    public ConfigFileReader() {
        BufferedReader reader = null; 
        try {
            reader = new BufferedReader(new FileReader(propertyFilePath));
            properties = new Properties();
            properties.load(reader);
        } catch (FileNotFoundException e) {
            
            throw new RuntimeException("Configuration.properties not found at " + propertyFilePath);
        } catch (IOException e) {
            
            throw new RuntimeException("Failed to load Configuration.properties file: " + e.getMessage());
        } finally {
            
        
        }
    }

    public String getBrowser() {
        String browser = properties.getProperty("browser");
      
            return browser;
       
     
    }

    public String getViruspageUrl() {
        String url = properties.getProperty("virusurl");
        
            return url;
        
        
    }
    
    public String getDistrictpageUrl() {
        String url = properties.getProperty("districturl");
       
            return url;
        
    }



    
}
