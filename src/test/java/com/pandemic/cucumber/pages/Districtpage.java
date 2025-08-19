package com.pandemic.cucumber.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.pandemic.cucumber.utils.ConfigFileReader;



public class Districtpage {
    private WebDriver driver;
    private ConfigFileReader configFileReader;

    @FindBy(id = "name")
    public WebElement nameInput;

    @FindBy(id = "email")
    public WebElement emailInput;

    @FindBy(id = "mobile1")
    public WebElement mobile1Input;
    @FindBy(id = "mobile2")
    public WebElement mobile2Input;
    @FindBy(id = "mobile3")
    public WebElement mobile3Input;

    @FindBy(id = "district")
    public WebElement districtDropdown;

    @FindBy(id = "Gender_0")
    public WebElement genderMale;
    @FindBy(id = "Gender_1")
    public WebElement genderFemale;
    @FindBy(id = "Gender_2")
    public WebElement genderOthers;

    @FindBy(id = "aadhaar")
    public WebElement aadhaarInput;

    @FindBy(id = "reason")
    public WebElement reasonDropdown;

    @FindBy(id="submitDistrict")
    public WebElement submitButton;
    @FindBy(xpath = "//div[normalize-space()='Submitted Details']")
    public WebElement districtViewContainer;



    public Districtpage(WebDriver driver) {
        this.driver = driver;
        this.configFileReader = new ConfigFileReader();
        PageFactory.initElements(driver, this);
    }

    public void navigateToDistrictPassPage() {
        driver.get(configFileReader.getDistrictpageUrl());
    }

    public void enterName(String name) {
        nameInput.sendKeys(name);
    }

    public void enterEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void enterMobileNumber(String mobileNumber) {
        if (mobileNumber.length() >= 3) {
            mobile1Input.sendKeys(mobileNumber.substring(0, 3));
        }
        if (mobileNumber.length() >= 6) {
            mobile2Input.sendKeys(mobileNumber.substring(3, 6));
        }
        if (mobileNumber.length() >= 10) {
            mobile3Input.sendKeys(mobileNumber.substring(6, 10));
        } else if (mobileNumber.length() > 6 && mobileNumber.length() < 10) {
            mobile3Input.sendKeys(mobileNumber.substring(6));
        }
    }

    public void selectDistrict(String district) {
        Select select = new Select(districtDropdown);
        select.selectByVisibleText(district);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            genderMale.click();
        } else if (gender.equalsIgnoreCase("Female")) {
            genderFemale.click();
        } else if (gender.equalsIgnoreCase("Others")) {
            genderOthers.click();
        } else {
            throw new IllegalArgumentException("Invalid gender option");
        }
    }

    public void enterAadhaarNumber(String aadhaar) {
        aadhaarInput.sendKeys(aadhaar);
    }

    public void selectReason(String reason) {
        Select select = new Select(reasonDropdown);
        select.selectByVisibleText(reason);
    }

    public void clickSubmitButton() {
        submitButton.click();
    }
    public String getDistrictViewText() {
        return districtViewContainer.getText();   	
    }
    public boolean DetailsHeadingDisplayed() {
        
             if(districtViewContainer.isDisplayed()) {
            	 return false;}
        
            
            return true;
        
    }
}