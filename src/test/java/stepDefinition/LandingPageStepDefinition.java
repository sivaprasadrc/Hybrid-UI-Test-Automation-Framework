package stepDefinition;

import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utils.EnvConfigReader;
import utils.GenericUtils;
import utils.TestContextSetup;
import utils.UtilityManager;

import java.io.IOException;

public class LandingPageStepDefinition {
    TestContextSetup tc;
    LandingPage lp;
    PageObjectManager pageObjectManager;
    UtilityManager utilityManager;
    GenericUtils gu;


    public LandingPageStepDefinition(TestContextSetup tc) {
        this.tc = tc;
        this.pageObjectManager = tc.getPageObjectManager();
        this.utilityManager = tc.getUtilityManager();
    }


    @Given("User is in the Landing page")
    public void userIsInTheLandingPage() {

        lp = pageObjectManager.getLandingPage();
        gu = utilityManager.getUtils();
        gu.logStatus("User is in the landing page" + lp.goToLandingPage());
    }

    @Then("add application will be displayed")
    public void addApplicationWillBeDisplayed() {
        lp = pageObjectManager.getLandingPage();
    }

    @When("User sends username and password and clicks login")
    public void userSendsUsernameAndPasswordAndClicksLogin() throws InterruptedException {
//        String username = System.getenv("USERNAME");//Refer envConfig
//        String password = System.getenv("PASSWORD");//Refer envConfig
        String username = "";
        String password = "";
        if(username==null||username.isEmpty()){
            throw new RuntimeException("Username is not set");
        }
        if(password==null||password.isEmpty()){
            throw new RuntimeException("password is not set");
        }
        lp  = pageObjectManager.getLandingPage();
        Thread.sleep(1000);
        lp.sendKeys("userName",username);
        lp.sendKeys("password",password);
        lp.click("login");

    }

    @When("user creates application")
    public void userCreatesApplication() {
        lp = pageObjectManager.getLandingPage();
        lp.click("home__addnew");
    }

    @Then("{string} should be displayed")
    public void shouldBeDisplayed(String header) {
        lp = pageObjectManager.getLandingPage();
        lp.click("You can select a Product",header);
    }

    @When("User selects the product {string} and confirm it")
    public void userSelectsTheProductAndConfirmIt(String product) {
        lp = pageObjectManager.getLandingPage();
        lp.click("getProduct",product);
        lp.click("CONFIRM");

    }

    @Then("Page lands on opening Page and Proceed {string}")
    public void pageLandsOnOpeningPageAndProceed(String frame) {
        lp = pageObjectManager.getLandingPage();
        if(frame.equals("iframeYes")){
            lp.switchToIframe();
        }
    }
}
