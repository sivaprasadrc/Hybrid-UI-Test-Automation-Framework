package pageObjects;

import io.cucumber.java.jv.Lan;
import org.openqa.selenium.WebDriver;
import utils.GenericUtils;
import utils.TestContextSetup;

public class PageObjectManager {
    public WebDriver driver;
    public LandingPage lp;
    public Components co;
    public GenericUtils gu;
    public GNCInterestRate gir;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }

    public LandingPage getLandingPage(){
        lp = (lp==null)?new LandingPage(driver):lp;
        return lp;
    }
    public Components getComponents(){
        co = (co==null)?new Components(driver):co;
        return co;
    }
    public GNCInterestRate getGNCInterestRate(){
        gir = (gir==null)?new GNCInterestRate(driver,getComponents()):gir;
        return gir;
    }

}
