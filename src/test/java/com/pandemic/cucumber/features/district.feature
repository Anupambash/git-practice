@district
Feature: Pandemic District Pass Validations

  Scenario Outline: Fill all fields with valid data and verify submission
    Given District Pass page
    When Enter Name as "<Name>"
    And Enter Email as "<Email>"
    And Enter Mobile number as "<Mobile>"
    And Select District as "<District>"
    And Select Gender as "<Gender>"
    And Enter Aadhaar Number as "<Aadhaar Number>"
    And Select Reason as "<Reason>"
    And Click Submit on the District Pass form
    Then I should see the District Pass submission success message as "<Expected Result>"

    Examples:
      | Name      | Email             | Mobile     | District | Gender | Aadhaar Number | Reason                                | Expected Result |
      | Anupam rathour  | cucumber@s.com  | 9747474770 | Chennai  | Male   | 123456789012   | Interview                     | Success         |
      | Anupam Rathour| test@test.com     | 9988776655 | Madurai| Female | 987654321098   | Funeral                      | Success         |

  Scenario: Submit with invalid mobile number
    Given District Pass page
    When Enter Name as "Test User"
    And Enter Email as "test@example.com"
    And Enter Mobile number as "12345"
    And Select District as "Chennai"
    And Select Gender as "Male"
    And Enter Aadhaar Number as "123456789012"
    And Select Reason as "Interview"
    And Click Submit on the District Pass form
    Then I should see a validation error for mobile number

  Scenario: Submit with invalid name
    Given District Pass page
    When Enter Name as "25252"
    And Enter Email as "test@example.com"
    And Enter Mobile number as "9876543210"
    And Select District as "Chennai"
    And Select Gender as "Male"
    And Enter Aadhaar Number as "123456789012"
    And Select Reason as "Interview"
    And Click Submit on the District Pass form
    Then I should see a validation error for name

  Scenario: Submit with invalid Aadhaar number (less than 12 digits)
    Given District Pass page
    When Enter Name as "Anupam"
    And Enter Email as "test@example.com"
    And Enter Mobile number as "9876543210"
    And Select District as "Chennai"
    And Select Gender as "Male"
    And Enter Aadhaar Number as "123"
    And Select Reason as "Interview"
    And Click Submit on the District Pass form
    Then I should see a validation error for Aadhaar number
