package pageObjects;

import org.openqa.selenium.WebDriver;
import utils.GenericUtils;

import java.util.List;

public class Components {
    public WebDriver driver;
    public Components(WebDriver driver) {
        this.driver = driver;
    }

    public void explicitWait(String header, String header1) {
    }

    public void click(String radio, String label) {
    }
    public void click(String radio, String card,String label) {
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
