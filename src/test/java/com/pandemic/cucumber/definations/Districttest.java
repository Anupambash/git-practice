package com.pandemic.cucumber.definations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import com.pandemic.cucumber.pages.Districtpage;
import com.pandemic.cucumber.utils.DriverSetup;

import org.testng.Assert;

public class Districttest {
    private WebDriver driver;
    private Districtpage districtPassPage;

    public Districttest() {
        this.driver = DriverSetup.getDriver();
        this.districtPassPage = new Districtpage(driver);
    }

    @Given("District Pass page")
    public void iAmOnTheDistrictPassPage() {
        districtPassPage.navigateToDistrictPassPage();
    }

    @When("Enter Name as {string}")
    public void iEnterNameAs(String name) {
        districtPassPage.enterName(name);
    }

    @When("Enter Email as {string}")
    public void iEnterEmailAs(String email) {
        districtPassPage.enterEmail(email);
    }

    @When("Enter Mobile number as {string}")
    public void iEnterMobileNumberAs(String mobileNumber) {
        districtPassPage.enterMobileNumber(mobileNumber);
    }

    @When("Select District as {string}")
    public void iSelectDistrictAs(String district) {
        districtPassPage.selectDistrict(district);
    }

    @When("Select Gender as {string}")
    public void iSelectGenderAs(String gender) {
        districtPassPage.selectGender(gender);
    }

    @When("Enter Aadhaar Number as {string}")
    public void iEnterAadhaarNumberAs(String aadhaarNumber) {
        districtPassPage.enterAadhaarNumber(aadhaarNumber);
    }

    @When("Select Reason as {string}")
    public void iSelectReasonAs(String reason) {
        districtPassPage.selectReason(reason);
    }

    @When("Click Submit on the District Pass form")
    public void iClickSubmitOnTheDistrictPassForm() {
        districtPassPage.clickSubmitButton();
    }

    @Then("I should see the District Pass submission success message as {string}")
    public void iShouldSeeTheDistrictPassSubmissionSuccessMessageAs(String expectedResult) {
       
        Assert.assertTrue(districtPassPage.getDistrictViewText().contains("Submitted Details"),
            "Expected 'Submitted Details' text not found in the success view.");

        System.out.println("District Pass form submitted successfully. Expected result: " + expectedResult);
        System.out.println("Actual text in success view: " + districtPassPage.getDistrictViewText());
    }

    @Then("I should see a validation error for mobile number")
    public void iShouldSeeAValidationErrorForMobileNumber() {
        Assert.assertTrue(districtPassPage.DetailsHeadingDisplayed(), "Mobile number validation error was not displayed.");
   
    }

    @Then("I should see a validation error for name")
    public void iShouldSeeAValidationErrorForName() {
        Assert.assertTrue(districtPassPage.DetailsHeadingDisplayed(), "Name validation error was not displayed.");

    }
    @Then("I should see a validation error for Aadhaar number")
    public void iShouldSeeAValidationErrorForAadhaarNumber() {
       Assert.assertTrue(districtPassPage.DetailsHeadingDisplayed(), "Aadhaar number validation error was not displayed.");

    }
}
