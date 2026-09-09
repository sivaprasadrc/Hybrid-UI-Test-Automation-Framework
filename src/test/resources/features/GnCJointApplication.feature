@GnCflows
Feature: Automated Process

  Background:

    Given PreRequisites Switches:
      | enableDropdownCheck | false |
      | enableColorPallete  | false |
      | takeScreenshot      | false |

  @JointHomeLoan

  Scenario Outline: User Flows through Home Loan

    Given Test Data Preparation for the scenario: "<Scenario>" and "<testcase>"

    And Check header: "Ready to apply for a loan with us?"
    Then Click button: "Continue"

    And Check header: "get started"
    And Click radio: "<applicationNumber>" for "applicationNumber"
    Then Click button: "Continue"

    And Check header: "Acknowledgement & Declaration"
    And Click the checkbox "By submitting this application"
    Then Click button: "Continue"

    And Check header: "Tell us about yourself"
    And User Fills Textboxes: "<applicant details>" for "applicant details"
    And User Fills Suggestion Boxes: "<applicant address>" for "applicant address"
    And User selects Dropdowns: "Title:Mr;Is your postal:Yes" for "applicant title"
    And Click radio: "Yes" for "membership"
    And User Fills Textboxes: "<primary contact>" for "primary contact"
    Then Click button: "Continue"


    And Check header: "Let's talk about the property"
    And Click radios: "<property details>" for "property details"
    Then Click button: "Continue"

    And Check header: "Australian Government 5% Deposit Scheme"
    And Click radio: "Yes" for "deposit scheme"
    Then Click button: "Continue"

    And Check header: "Which Scheme are you interested in"
    And Click the card "GENERAL STREAM" and click on "Select"
    Then Click button: "Continue"

    And Check header: "Property Details"
    And Click radios: "<repayment details>" for "repayment details"
    And User Fills Textboxes: "<loan values>" for "loan values"
    Then Click button: "Continue"

    And Check header: "Let's select your product features"
    And Click radios: "<loan feature>" for "loan feature"
    Then Click button: "Continue"

    And Check header: "Let's select a loan that suits you"
    And Click the card "First Home Buyer Loan" and click on "Select"
    Then Click button: "Continue"

    And Check header: "Let's talk about your income"
    And RowSet: "Base Salary:10000;Self-Employed Income:20000;Regular Overtime:30000;Bonus:40000" for "applicant salary"
    And RowSetDrop: "Base Salary:Fortnightly;Self-Employed Income:Monthly;Regular Overtime:Weekly;Bonus:Annually"
    Then Click button: "Continue"


    And Check header: "Let's talk about your income"
    And RowSet: "Rental Income:10000;Dividend Income:20000;Interest Income:30000;Other Income:40000" for "applicant income"
    And RowSetDrop: "Rental Income:Fortnightly;Dividend Income:Monthly;Interest Income:Weekly;Other Income:Annually"
    Then Click button: "Continue"



    And Check header: "Asset Details"
    And TableSet: "Enter the estimated value:900000,200000,300000;Enter the amount:200000,400000"
    And TableSetDrop: "Asset type:Savings,Shares,Vehicle"
    Then Click button: "Continue"



    And Check header: "Let's talk about your commitments"
    And TableSet: "Lender:XXX,YYY,ZZZ,SSS;Outstanding:100000,200000,400000;Monthly Repayment:1000,2000,3000,4000;Interest Rate:10.11,20.22,30.33,40.44;Term:10,20,30,40"
    Then Click button: "Continue"

    And Check header: "Line"
    And TableSet: "Lender:AAA,BBB,CCC,DDD;Outstanding:100000,200000,400000;Monthly Repayment:1000,2000,3000,4000;Interest Rate:10.11,20.22,30.33,40.44;Term:10,20,30,40"
    Then Click button: "Continue"

    And Check header: "Let's talk about your commitments"
    And TableSet: "Repayment Amount:100000,200000,300000"
    And TableSetDrop: "Repayment Frequency:Fortnightly,Monthly,Weekly,Annually;Still Required:Yes,Yes,No,No"
    Then Click button: "Continue"

    And Check header: "Leases"
    And TableSet: "Financial Institution:LLL,MMM,NNN,OOO;Credit Limit:100000,200000,300000,400000;Interest Rate:10.11,20.22,30.33,40.44"
    And TableSetDrop: "Repayment Frequency:Fortnightly,Monthly,Weekly,Annually;Still Required:Yes,Yes,No,No"
    And Click radio: "Yes" for "HEIC"
    And User Fills Textboxes: "What is the outstanding:450000" for "outstanding amount"
    Then Click button: "Continue"


    And Check header: "Let's talk about your expenses"
    And Click radio: "No" for "expense list"
    Then Click button: "Continue"

    And Check header: "Financial Wellbeing"
    And Click radios: "<relationship>" for "relationship"
    And Knob the Ion: "<Dependants>" for "Dependants" "<ans>" for "ages"
    Then Click button: "Continue"

    And Check header: "OTP Verification"
    Then Click button: "Continue"

    And Check header: "Application Assessment"
    Then Click button: "Continue"

    And Check header: "Additional Income Details"
    And User Fills Textboxes: "Where are you currently employed:CERN;What is your current job title:Scientist" for ""
    And User selects Dropdowns: "Occupation:Professional;Employment Status:Full Time Employed" for ""
    And Click radio: "Under 2 years" for ""
    And User Fills Textboxes: "Where were you previously employed:CERN" for ""
    Then Click button: "Continue"

    And Check header: "Verifying your identity"
    And Click radio: "No" for ""
    Then Click button: "Continue"

    And Check header: "Tax Residency Details"
    And Click radioOptions: "<Residency>" for "Residency"
    And User Fills Textboxes: "<TaxText>" for "TaxText"
    And User selects Dropdowns: "<TaxDrops>" for "TaxDrops"
    Then Click button: "Continue"

    And Check header: "Statement & Notices"
    And Click radio: "Online" for ""
    And User selects Dropdowns: "How did you hear:Our Website;Have you been referred:I have not been" for ""
    Then Click button: "Continue"

    Examples:
      | Scenario     | testcase       | applicationNumber | applicant details | applicant address | primary contact | property details | repayment details | loan values | loan feature | relationship | Dependants | ans     | Residency | TaxText | TaxDrops |
      | Scenario OO1 | Scenario OO1-1 | <fetch>           | <fetch>           | <fetch>           | <fetch>         | <fetch>          | <fetch>           | <fetch>     | <fetch>      | <fetch>      | <fetch>    | <fetch> | <fetch>   | <fetch> | <fetch>  |



#    @Before hooks
#  Background
#  Scenario steps
#  @After hooks