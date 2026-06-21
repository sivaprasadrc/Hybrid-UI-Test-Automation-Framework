@InterestChecker
Feature: Checking the Interest Rates of HL

  Background:

#    Given User is in the Landing page
#    When User sends username and password and clicks login

  @JointHomeLoanInterest

  Scenario Outline: User Flows through Home Loan

#    Then add application will be displayed
#    When user creates application
#    Then "Select a Product" should be displayed
#    When User selects the product "Owner Occupied" and confirm it
#
#    Then Page lands on opening Page and Proceed "iframeYes"

    And Check header: "Ready to apply for a loan with us?"
    Then Click button: "Continue"

    And Check header: "get started"
    And Click radio: "<applicationNumber>"
    Then Click button: "Continue"

    And Check header: "Acknowledgement & Declaration"
    And Click the checkbox "By submitting this application"
    Then Click button: "Continue"

    And Check header: "Tell us about yourself"
    And User Fills Textboxes: "First name:<firstName>;Surname:<surName>;Date of birth:01-01-2000;Email:<email>;How long have you been:5"
    And User selects Dropdowns: "Title:Mr;Is your postal:Yes"
    And Click radio: "Yes"
    And User Fills Textboxes: "Please enter your member number:1001"
    And User Fills Suggestion Boxes: "Residential address:221B Baker St, London NW1 6XE, UK"
    And User Fills Textboxes: "Mobile Number:<phoneNum>"
    Then Click button: "Continue"

    And Check the InterestCards belonging to "<product>" and update in "<isSameReport>"

    Examples:
      | phoneNum   | applicationNumber | firstName   | surName | email          | product        | isSameReport |
      | 0400000000 | Single            | timeInWords | Shield  | shield@ezee.ai | Owner Occupied | No          |

