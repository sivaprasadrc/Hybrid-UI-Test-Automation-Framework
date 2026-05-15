package pageObjects;

import io.cucumber.java.jv.Lan;
import org.openqa.selenium.WebDriver;
import utils.GenericUtils;
import utils.TestContextSetup;

public class PageObjectManager {
    public WebDriver driver;
    public LandingPage lp;
    public GenericUtils gu;

    public PageObjectManager(TestContextSetup tc){
        this.driver = tc.driver;
    }

    public LandingPage getLandingPage(){
        lp = new LandingPage(driver);
        return lp;
    }
    public GenericUtils getUtils(){
        gu = new GenericUtils(driver);
        return gu;
    }
}
