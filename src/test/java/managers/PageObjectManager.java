package managers;

import org.openqa.selenium.WebDriver;
import pageObjects.*;
import utils.GenericUtils;
//Use managers only where lifecycle/state/orchestratration exists
//POM is the core design pattern, it requires to create seperate classes for each web page to store locators and behaviors.
//This is practically essential for any professional automation project. to avoid messy for any professional auomation project
//to avoid messy code.
public class PageObjectManager {
    public WebDriver driver;
    public LandingPage lp;
    public Components co;
    public GenericUtils gu;
    public DocumentPage dp;
    public GNCInterestRate gir;
    public ValidationPage vp;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }
    public ValidationPage getValidationPage(){
        vp = (vp==null)?new ValidationPage(driver):vp;
        return vp;
    }
    public DocumentPage getDocumentPage(){
        dp = (dp==null)?new DocumentPage(driver):dp;
        return dp;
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
