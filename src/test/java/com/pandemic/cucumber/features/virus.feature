    @virus
    Feature: Pandemic Virus Test Validations

      Scenario: Empty Virus Test Form Submission
        Given Pandemic Virus Test page
        When leave all fields empty on the form
        And Submit the form
        Then Error messages should display for required fields 
    
    @virus
  Scenario Outline: Fill all fields and verify result
    Given Pandemic Virus Test page
    When Select age above 60 as "<age_above_60>"
    And Select age below 10 as "<age_below_10>"
    And Select living situation as "<living_situation>"
    And Select contact with confirmed cases as "<contact_cases>"
    And Check symptom "<symptom1>"
    And Check symptom "<symptom2>"
    And Check symptom "<symptom3>"
    And Check symptom "<symptom4>"
    And Check symptom "<symptom5>"
    And Submit the form
    Then I should see the test result as "<expected_result>"

    Examples:
      | age_above_60 | age_below_10 | living_situation | contact_cases | symptom1                 | symptom2            | symptom3    | symptom4  | symptom5             | expected_result      |
      | Yes          | No           | Alone            | No            | Feeling tired or week    | Persistent cough    | Runny nose  | Head ache | Loss of taste or smell | You are safe |
      | No           | No           | Family      | Yes           | Feeling tired or week    | Persistent cough    | Runny nose  | Head ache | Loss of taste or smell | You have 50% chance to be affected |
      | No           | No           | Alone            | No            |                          |                     |             |           |                      | You are safe |
      | No           | Yes          | Family      | Yes           | Feeling tired or week    |                     |             |           |                      | You have 50% chance to be affected |

     @virus
  Scenario: Selecting both yes for below 10 and above 60 from Excel
    Given Pandemic Virus Test page
    Given the specific test data is from Excel sheet "SpecificVirusTest" row 1
    When I fill the age and living situation details from Excel
    And I fill the contact and symptoms from Excel
    And Submit the form 
    Then the test result should not be displayed