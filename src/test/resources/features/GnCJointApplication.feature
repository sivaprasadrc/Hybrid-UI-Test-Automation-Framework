@GnCflows
Feature: Automated Process

  Background:

    Given PreRequisites Switches:
      | enableDropdownCheck | true |
      | enableColorPallete  | true |
      | takeScreenshot      | true |

  @JointHomeLoan

  Scenario Outline: User Flows through Home Loan

#    Then add application will be displayed
#    When user creates application
#    Then "Select a Product" should be displayed
#    When User selects the product "Owner Occupied" and confirm it
#
#    Then Page lands on opening Page and Proceed "iframeYes"
    Given Test Data Preparation for the scenario: "<>" and "<>"

    And Check header: "Ready to apply for a loan with us?"
    Then Click button: "Continue"

    And Check header: "get started"
    And Click radio: "<applicationNumber>"
    Then Click button: "Continue"

    And Check header: "Acknowledgement & Declaration"
    And Click the checkbox "By submitting this application"
    Then Click button: "Continue"

    And Check header: "Tell us about yourself"
    And User Fills Textboxes: "First name:<firstName>;Surname:<surName>;Date of birth:01-01-2000;Email:siva.prasad@ezee.ai;How long have you been:5"
    And User Fills Suggestion Boxes: "Residential address:221B Baker St, London NW1 6XE, UK"
    And User selects Dropdowns: "Title:Mr;Is your postal:Yes"
    And Click radio: "Yes"
    And User Fills Textboxes: "Please enter your member number:1001;Mobile Number:<phoneNum>"
    Then Click button: "Continue"


    And Check header: "Let's talk about the property"
    And Click radios: "<looking>,<property>,<propertyType>"
    Then Click button: "Continue"

    And Check header: "Australian Government 5% Deposit Scheme"
    And Click radio: "Yes"
    Then Click button: "Continue"

    And Check header: "Which Scheme are you interested in"
    And Click the card "GENERAL STREAM" and click on "Select"
    Then Click button: "Continue"

    And Check header: "Property Details"
    And Click radios: "No,New,20 yrs,Fortnightly"
    And User Fills Textboxes: "What is the estimated purchase price:500000;How much would you like to borrow:200000;How much deposit:300000"
    Then Click button: "Continue"

    And Check header: "Let's select your product features"
    And Click radios: "Principal & Interest,Variable"
    Then Click button: "Continue"

    And Check header: "Let's select a loan that suits you"
    And Click the card "First Home Buyer Loan" and click on "Select"
    Then Click button: "Continue"

    And Check header: "Let's talk about your income"
    And RowSet: "Base Salary:10000;Self-Employed Income:20000;Regular Overtime:30000;Bonus:40000"
    And RowSetDrop: "Base Salary:Fortnightly;Self-Employed Income:Monthly;Regular Overtime:Weekly;Bonus:Annually"
    Then Click button: "Continue"


    And Check header: "Let's talk about your income"
    And RowSet: "Rental Income:10000;Dividend Income:20000;Interest Income:30000;Other Income:40000"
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
    And Click radio: "Yes"
    And User Fills Textboxes: "What is the outstanding:450000"
    Then Click button: "Continue"


    And Check header: "Let's talk about your expenses"
    And Click radio: "No"
    Then Click button: "Continue"

    And Check header: "Financial Wellbeing"
    And Click radios: "<Defacto>,No"
    And Knob the Ion: "<Dependants>" "<ans>"
    Then Click button: "Continue"

#    And Check header: "OTP Verification"
#    Then Click button: "Continue"
#
#    And Check header: "Application Assessment"
#    Then Click button: "Continue"
#
#    And Check header: "Additional Income Details"
#    And User Fills Textboxes: "Where are you currently employed:CERN;What is your current job title:Scientist"
#    And User selects Dropdowns: "Occupation:Professional;Employment Status:Full Time Employed"
#    And Click radio: "Under 2 years"
#    And User Fills Textboxes: "Where were you previously employed:CERN"
#    Then Click button: "Continue"
#
#    And Check header: "Verifying your identity"
#    And Click radio: "No"
#    Then Click button: "Continue"
#
#    And Check header: "Tax Residency Details"
#    And Click radioOptions: "<Residency>"
#    And User Fills Textboxes: "<TaxText>"
#    And User selects Dropdowns: "<TaxDrops>"
#    Then Click button: "Continue"
#
#    And Check header: "Statement & Notices"
#    And Click radio: "Online"
#    And User selects Dropdowns: "How did you hear:Our Website;Have you been referred:I have not been"
#    Then Click button: "Continue"

    Examples:
      | phoneNum   | applicationNumber | firstName   | surName | looking          | property          | propertyType | Defacto | Dependants | ans               | Residency                                                                                  | TaxText               | TaxDrops                                      |
      | 0400000000 | Single            | timeInWords | Shield  | Buy a first home | A home to live in | House        | Married | 4          | 20,22,23,24,25,26 | Residency Status:Australian Citizen;Are you a resident:No;Are you a politically exposed:No | Tax File Number:GSEPS | Please select the applicable:Pension Type Two |





#    @Before hooks
#  Background
#  Scenario steps
#  @After hooks