package pageObjects;

import org.openqa.selenium.WebDriver;

public class LandingPage {
    public WebDriver driver;
    public LandingPage(WebDriver driver){
        this.driver = driver;
    }

    public String goToLandingPage(String url){
        driver.get(url);
        return driver.getCurrentUrl();
    }
}
