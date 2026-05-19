package pageObjects;

import org.apache.commons.math3.analysis.function.Exp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage {
    public WebDriver driver;
    public LandingPage(WebDriver driver){
        this.driver = driver;
    }
    //Locators
    By userName = By.id("username");
    By password = By.id("password");
    By login = By.className("login__container__form--button");
    By home__addnew = By.className("home__addnew");
    String getProduct(String product){
        return "//li[starts-with(text(),'"+product+"')]";
    }
    By confirm = By.xpath("//button[contains(text(),'CONFIRM')]");
    By iframe = By.xpath("//iframe");
    private String getHomeScreenElement(String element){
        return "//div[contains(@class,'"+element+"')]";
    }
    private String getTheCell(int row, int col){
        return "//tr["+row+"]/td["+col+"]";
    }

    public String goToLandingPage(){
       
        return driver.getCurrentUrl();
    }

    public void sendKeys(String element, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30,1));
        switch (element){
            case "username":
                wait.until(ExpectedConditions.visibilityOfElementLocated(userName));
                driver.findElement(userName).sendKeys(text);
                break;
            case "password":
                wait.until(ExpectedConditions.visibilityOfElementLocated(password));
                driver.findElement(password).sendKeys(text);
                break;
            default:
                break;
        }
    }

    public void click(String element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30,1));
        switch(element){
            case "login":
                wait.until(ExpectedConditions.elementToBeClickable(login));
                driver.findElement(login).click();
                break;
            case "home__addnew":
                wait.until(ExpectedConditions.elementToBeClickable(home__addnew));
                driver.findElement(home__addnew).click();
                break;
            case "CONFIRM":
                wait.until(ExpectedConditions.elementToBeClickable(confirm));
                driver.findElement(confirm).click();
                break;
            default:
                break;

        }

    }
    public void click(String element,String label) {
    }

    public void switchToIframe() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30,1));
        wait.until(ExpectedConditions.visibilityOfElementLocated(iframe));
        driver.switchTo().frame(driver.findElement(iframe));

    }
}
