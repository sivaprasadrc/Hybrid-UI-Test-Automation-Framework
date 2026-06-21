package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.Components;
import managers.PageObjectManager;
import utils.GenericUtils;
import context.TestContextSetup;
import managers.UtilityManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ComponentFunctionalityStepDefinition {
    PageObjectManager pageObjectManager;
    UtilityManager utilityManager;
    GenericUtils gu;
    Components co;
    TestContextSetup tc;

    //constructor
    public ComponentFunctionalityStepDefinition(TestContextSetup tc) {
        //Object getting life
        this.pageObjectManager = tc.getPageObjectManager();
        this.utilityManager = tc.getUtilityManager();
        this.tc = tc;
    }

    @And("Check header: {string}")
    public void checkHeader(String header) {
        if (!header.isEmpty()) {
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            co.explicitWait("header", header);
        }
    }

    @And("Click radio: {string}")
    public void clickRadio(String label) {
        if (!label.isEmpty()) {
            co = pageObjectManager.getComponents();
            co.click("radio", label);
        }
    }

    @Then("Click button: {string}")
    public void clickButton(String buttonLabel) {
        if (!buttonLabel.isEmpty()) {
            co = pageObjectManager.getComponents();
            co.explicitWait("button", buttonLabel);
            co.click("button", buttonLabel);
        }
    }

    @And("Click the checkbox {string}")
    public void clickTheCheckbox(String statement) {
        co = pageObjectManager.getComponents();
        co.explicitWait("checkbox", statement);
        co.click("checkbox", statement);
    }

    @And("User Fills Textboxes: {string}")
    public void userFillsTextboxes(String pattern) {
        if (!pattern.isEmpty()) {
            String value;
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
            List<String> keys = new ArrayList<>(keyValues.keySet());
            for (int i = 0; i < keyValues.size(); i++) {
                value = keyValues.get(keys.get(i));
                value = value.contains("timeInWords") ? value.replaceAll("timeInWords", gu.timeInWords()) : value;
                co.fillTextBox(keys.get(i), value);
            }
        }
    }

    @And("User Fills Suggestion Boxes: {string}")
    public void userFillsSuggestionBoxes(String pattern) {
        if (!pattern.isEmpty()) {
            String value;
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
            List<String> keys = new ArrayList<>(keyValues.keySet());
            for (int i = 0; i < keyValues.size(); i++) {
                value = keyValues.get(keys.get(i));
                value = value.contains("timeInWords") ? value.replaceAll("timeInWords", gu.timeInWords()) : value;
                co.fillSuggestionBox(keys.get(i), value);
            }
        }
    }

    @And("User selects Dropdowns: {string}")
    public void userSelectsDropdowns(String pattern) throws IOException {
        if (!pattern.isEmpty()) {

            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
            List<String> keys = new ArrayList<>(keyValues.keySet());
            for (int i = 0; i < keyValues.size(); i++) {

                co.selectDropDown(keys.get(i), keyValues.get(keys.get(i)), gu);
            }
        }
    }

    @And("Click radios: {string}")
    public void clickRadios(String pattern) {
        if (!pattern.isEmpty()) {
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            List<String> labels = gu.keyLabels(pattern);
            for (String label : labels) {
                co.click("radio", label);
            }

        }
    }


    @And("Click the card {string} and click on {string}")
    public void clickTheCardAndClickOn(String card, String label) {
        if (!card.isEmpty()) {
            co = pageObjectManager.getComponents();
            co.click("SelectCard", card, label);
        }
    }

    @And("RowSet: {string}")
    public void rowset(String pattern) {
        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            String values = keyValues.get(keys.get(i));
            int n = 0;
            if (values.contains(",")) {
                String[] valueSet = values.split(",");
                for (String value : valueSet) {
                    co.fillRowBox(keys.get(i), value, n + 1);
                    n++;
                }
            } else {
                co.fillRowBox(keys.get(i), keyValues.get(keys.get(i)), n + 1);
            }

        }


    }

    @And("RowSetDrop: {string}")
    public void rowsetdrop(String pattern) {

        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            String values = keyValues.get(keys.get(i));
            int n = 0;
            if (values.contains(",")) {
                String[] valueSet = values.split(",");
                for (String value : valueSet) {
                    co.fillRowDrop(keys.get(i), value, n + 1,gu);
                    n++;
                }
            } else {
                co.fillRowDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1,gu);
            }

        }

    }

    @And("TableSet: {string}")
    public void tableset(String pattern) {

        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            String values = keyValues.get(keys.get(i));
            int n = 0;
            if (values.contains(",")) {
                String[] valueSet = values.split(",");
                for (String value : valueSet) {
                    co.fillTableBox(keys.get(i), value, n + 1);
                    n++;
                }
            } else {
                co.fillTableBox(keys.get(i), keyValues.get(keys.get(i)), n + 1);
            }

        }
    }

    @And("TableSetDrop: {string}")
    public void tablesetdrop(String pattern) {


        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            String values = keyValues.get(keys.get(i));
            int n = 0;
            if (values.contains(",")) {
                String[] valueSet = values.split(",");
                for (String value : valueSet) {
                    co.fillTableDrop(keys.get(i), value, n + 1,gu);
                    n++;
                }
            } else {
                co.fillTableDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1,gu);
            }

        }
    }

    @And("Knob the Ion: {string} {string}")
    public void knobTheIon(String value, String pattern) {
        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        List<String> labels = gu.keyLabels(pattern);
        co.fillTheKnob(value,labels);
    }


    @And("Click radioOptions: {string}")
    public void clickRadioOptions(String pattern) {
        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedPairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            co.click("radioOption",keys.get(i),keyValues.get(keys.get(i)));
        }
    }
}
