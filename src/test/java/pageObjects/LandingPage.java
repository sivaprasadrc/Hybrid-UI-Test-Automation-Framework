package pageObjects;

import org.openqa.selenium.WebDriver;

public class LandingPage {
    public WebDriver driver;
    public LandingPage(WebDriver driver){
        this.driver = driver;
    }

    public String goToLandingPage(){
       
        return driver.getCurrentUrl();
    }

    public void sendKeys(String userName, String username) {
    }

    public void click(String login) {
    }
    public void click(String login,String header) {
    }

    public void switchToIframe() {
    }
}
