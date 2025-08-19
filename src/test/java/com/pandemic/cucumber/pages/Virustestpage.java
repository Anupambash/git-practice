package com.pandemic.cucumber.pages; 

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.pandemic.cucumber.utils.ConfigFileReader;
import com.pandemic.cucumber.utils.DriverSetup;

import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import org.openqa.selenium.By; 
import java.util.List;

public class Virustestpage {
    private WebDriver driver;
    private ConfigFileReader configFileReader;

    @FindBy(id = "aboveyes")
    public WebElement ageAbove60YesRadio;
    @FindBy(id = "aboveno")
    public WebElement ageAbove60NoRadio;

    @FindBy(id = "belowyes")
    public WebElement ageBelow10YesRadio;
    @FindBy(id = "belowno")
    public WebElement ageBelow10NoRadio;

    @FindBy(id = "livingwith")
    public WebElement livingSituationDropdown;

    @FindBy(id = "contactyes")
    public WebElement contactYesRadio;
    @FindBy(id = "contactno")
    public WebElement contactNoRadio;

    @FindBy(id = "symptom1")
    public WebElement feelingTiredCheckbox;
    @FindBy(id = "symptom2")
    public WebElement persistentCoughCheckbox;
    @FindBy(id = "symptom3")
    public WebElement runnyNoseCheckbox;
    @FindBy(id = "symptom4")
    public WebElement headAcheCheckbox;
    @FindBy(id = "symptom5")
    public WebElement lossOfTasteSmellCheckbox;

    @FindBy(id = "VirusTest")
    public WebElement submitButton;

    @FindBy(id = "testresult")
    public WebElement testResultDisplay;


    public Virustestpage(WebDriver driver) {
        this.driver = driver;
        this.configFileReader = new ConfigFileReader();
        PageFactory.initElements(driver, this);
    }

    public void navigateToVirusTestPage() {
        driver.get(configFileReader.getViruspageUrl());
    }

    public void selectAgeAbove60(String option) {
        if (option.equalsIgnoreCase("Yes")) {
            ageAbove60YesRadio.click();
        } else if (option.equalsIgnoreCase("No")) {
            ageAbove60NoRadio.click();
        } else {
            throw new IllegalArgumentException("Invalid option for Age above 60: " + option);
        }
    }

    public void selectAgeBelow10(String option) {
        if (option.equalsIgnoreCase("Yes")) {
            ageBelow10YesRadio.click();
        } else if (option.equalsIgnoreCase("No")) {
            ageBelow10NoRadio.click();
        } else {
            throw new IllegalArgumentException("Invalid option for Age below 10: " + option);
        }
    }

    public void selectLivingSituation(String situation) {
        Select select = new Select(livingSituationDropdown);
        select.selectByVisibleText(situation);
    }

    public void selectContactWithConfirmedCases(String option) {
        if (option.equalsIgnoreCase("Yes")) {
            contactYesRadio.click();
        } else if (option.equalsIgnoreCase("No")) {
            contactNoRadio.click();
        } else {
            throw new IllegalArgumentException("Invalid option for Contact with confirmed cases: " + option);
        }
    }

    public void checkSymptom(String symptomName) {
        if (!symptomName.isEmpty()) {
            WebElement checkbox;
            switch (symptomName.toLowerCase()) {
                case "feeling tired or week":
                    checkbox = feelingTiredCheckbox;
                    break;
                case "persistent cough":
                    checkbox = persistentCoughCheckbox;
                    break;
                case "runny nose":
                    checkbox = runnyNoseCheckbox;
                    break;
                case "head ache":
                    checkbox = headAcheCheckbox;
                    break;
                case "loss of taste or smell":
                    checkbox = lossOfTasteSmellCheckbox;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown symptom: " + symptomName);
            }
            
                checkbox.click();
            }
        
    }

    public void clickSubmitButton() {
        submitButton.click();
    }

    public String getTestResult() {
        return testResultDisplay.getText();
    }

    
}