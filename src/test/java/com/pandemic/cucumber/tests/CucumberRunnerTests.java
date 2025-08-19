    package com.pandemic.cucumber.tests; 

    import io.cucumber.testng.AbstractTestNGCucumberTests;
    import io.cucumber.testng.CucumberOptions;
    import org.testng.annotations.DataProvider;

    @CucumberOptions(
            features = "src/test/java/com/pandemic/cucumber/features",            
            glue = {"com/pandemic/cucumber/definations",
                    "com/pandemic/cucumber/setup"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/cucumber-html-report.html",
                    "json:target/cucumber-reports/cucumber.json",
                    "junit:target/cucumber-reports/cucumber.xml"
                    
            },
            
            tags = "@virus or @district"
    )
    public class CucumberRunnerTests extends AbstractTestNGCucumberTests {

      
    }
    