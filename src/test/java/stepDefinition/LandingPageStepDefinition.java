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

import java.io.IOException;

public class LandingPageStepDefinition {
    PageObjectManager pageObjectManager;
    LandingPage lp;
    GenericUtils gu;



    public LandingPageStepDefinition(PageObjectManager pageObjectManager) {
        this.pageObjectManager = pageObjectManager;
    }




    @Given("User is in the Landing page")
    public void userIsInTheLandingPage() {
        String baseUrl = EnvConfigReader.get("base.url");
        lp = pageObjectManager.getLandingPage();
        gu = pageObjectManager.getUtils();
        gu.logStatus("User is in the landing page"+lp.goToLandingPage(baseUrl));
    }

    @Then("add application will be displayed")
    public void addApplicationWillBeDisplayed() {
    }
}
