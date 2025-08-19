package com.pandemic.cucumber.definations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import com.pandemic.cucumber.pages.Virustestpage;
import com.pandemic.cucumber.utils.DriverSetup;
import org.testng.Assert;
import java.util.Map;
import com.pandemic.cucumber.utils.ExcelReader;

public class Virustest {

    private WebDriver driver;
    private Virustestpage virusTestPage;
    private Map<String, String> scenarioExcelData;

    public Virustest() {
        this.driver = DriverSetup.getDriver();
        this.virusTestPage = new Virustestpage(driver);
    }

    @Given("Pandemic Virus Test page")
    public void iAmOnThePandemicVirusTestPage() {
        virusTestPage.navigateToVirusTestPage();
    }

    @When("leave all fields empty on the form")
    public void iLeaveAllFieldsEmptyOnTheVirusTestForm() {
        
    }

    @When("Submit the form")
    public void iClickSubmitOnTheVirusTestForm() {
        virusTestPage.clickSubmitButton();
    }

    @Then("Error messages should display for required fields")
    public void errorMessagesShouldDisplayForRequiredFields() {
        System.out.println("Displayed Error Messages for Virus Test (implement assertion in page object)");
    }

    @When("Select age above 60 as {string}")
    public void iSelectAgeAbove60As(String option) {
        virusTestPage.selectAgeAbove60(option);
    }

    @When("Select age below 10 as {string}")
    public void iSelectAgeBelow10As(String option) {
        virusTestPage.selectAgeBelow10(option);
    }

    @When("Select living situation as {string}")
    public void iSelectLivingSituationAs(String situation) {
        virusTestPage.selectLivingSituation(situation);
    }

    @When("Select contact with confirmed cases as {string}")
    public void iSelectContactWithConfirmedCasesAs(String option) {
        virusTestPage.selectContactWithConfirmedCases(option);
    }

    @When("Check symptom {string}")
    public void iCheckSymptom(String symptomName) {
        virusTestPage.checkSymptom(symptomName);
    }

    @Then("I should see the test result as {string}")
    public void iShouldSeeTheTestResultAs(String expectedResult) {
        String actualResult = virusTestPage.getTestResult();
        Assert.assertEquals(actualResult, expectedResult);
    }

    @Then("the test result should not be displayed")
    public void theTestResultShouldNotBeDisplayed() {
        String actualResult = virusTestPage.getTestResult();
        Assert.assertNotEquals(actualResult, "You are safe");
    }

    @Given("the specific test data is from Excel sheet {string} row {int}")
    public void the_specific_test_data_is_from_excel_sheet_row(String sheetName, int rowIndex) {
        String excelFilePath = System.getProperty("user.dir") + "/src/test/resources/test_data.xlsx";
        ExcelReader reader = new ExcelReader(excelFilePath, sheetName);
            scenarioExcelData = reader.readSheetData().get(rowIndex);
       
    }

    @When("I fill the age and living situation details from Excel")
    public void i_fill_the_age_and_living_situation_details_from_excel() {
        virusTestPage.selectAgeAbove60(scenarioExcelData.get("AgeAbove60"));
        virusTestPage.selectAgeBelow10(scenarioExcelData.get("AgeBelow10"));
        virusTestPage.selectLivingSituation(scenarioExcelData.get("LivingSituation"));
    }

    @When("I fill the contact and symptoms from Excel")
    public void fill_the_contact_and_symptoms_from_excel() {
        virusTestPage.selectContactWithConfirmedCases(scenarioExcelData.get("ContactCases"));
        virusTestPage.checkSymptom(scenarioExcelData.get("Symptom1"));
    }
}
