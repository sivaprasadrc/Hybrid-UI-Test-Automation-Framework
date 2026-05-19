package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.GenericUtils;

import java.time.Duration;
import java.util.List;

public class Components {
    public WebDriver driver;

    public Components(WebDriver driver) {
        this.driver = driver;
    }

    String getProduct(String product) {
        return "//li[contains(text(),'" + product + "')]";
    }

    String getButton(String label) {
        return "//button[contains(text(),'" + label + "')]|//button/descendant::*[contains(text(),'" + label + "')]";
    }

    String getPageHeader(String label) {
        return "//span[contains(text(),'" + label + "')]";
    }

    String getCheckBox(String label) {
        return "//span[contains(text(),'" + label + "')]/ancestor::span/preceding-sibling::span";
    }

    String getChecks(String label) {
        return "//span[contains(text(),'" + label + "')]/ancestor::div[contains(@class,'horizontalbreak__column')]/descendant::span[contains(@class,'mat-checkbox-inner-container')]";
    }

    String getCard(String title, String label) {
        return "//span[contains(text(),'" + title + "')]/parent::div[contains(text(),'" + label + "')]";
    }

    String getRadioOption(String title, String label) {
        return "//span[contains(text(),'" + title + "')]/ancestor::p/following-sibling::div/descendant::label[contains(text(),'" + label + "')]";
    }

    String getGridCheckBox(String label) {
        return "//span/b[contains(text(),'" + label + "')]/ancestor::span/preceding-sibling::span";
    }

    String getRadio(String label) {
        return "//label[contains(text(),'" + label + "')]";
    }

    public void explicitWait(String element, String index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
        switch (element) {
            case "header":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getPageHeader(index))));
                break;
            case "button":
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getButton(index))));
                break;
            default:
                break;
        }
    }

    public void click(String element, String index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
        switch (element) {
            case "button":
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getButton(index))));
                driver.findElement(By.xpath(getButton(index))).click();
                break;
            default:
                break;
        }
    }

    public void click(String radio, String card, String label) {
    }

    public void fillTextBox(String s, String value) {
    }

    public void fillSuggestionBox(String s, String value) {
    }

    public void selectDropDown(String s, String s1, GenericUtils gu) {
    }

    public void fillRowBox(String s, String value, int i) {
    }

    public void fillRowDrop(String s, String value, int i, GenericUtils gu) {
    }

    public void fillTableBox(String s, String value, int i) {
    }

    public void fillTableDrop(String s, String value, int i, GenericUtils gu) {
    }

    public void fillTheKnob(String value, List<String> labels) {
    }
}
