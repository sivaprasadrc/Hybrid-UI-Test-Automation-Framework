package stepDefinition;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.apache.poi.ss.usermodel.Workbook;
import pageObjects.Components;
import managers.PageObjectManager;
import services.ScreenshotService;
import testData.TestDataContext;
import utils.GenericUtils;
import services.ReportService;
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
    ReportService reportService;
    Workbook template;
    String templateFilePath;
    Boolean enableColorPallete;
    Boolean takeScreenshot;
    ScreenshotService screenshotService;

    //constructor
    public ComponentFunctionalityStepDefinition(TestContextSetup tc) {
        //object getting life
        this.tc = tc;
        this.pageObjectManager = tc.getPageObjectManager();
        this.utilityManager = tc.getUtilityManager();
        this.reportService = tc.getReportService();
        this.template = tc.getTemplate();
        this.templateFilePath = tc.getTemplateFilePath();
        this.screenshotService = tc.getScreenshotService();

    }

    private String fetch(String label, String key) {
        if (label.equals("<fetch>")) {
            label = TestDataContext.get(key);
        }
        return label;
    }

    @And("Check header: {string}")
    public void checkHeader(String header) throws IOException {
        enableColorPallete = Boolean.valueOf(TestDataContext.get("enableColorPallete"));
        takeScreenshot = Boolean.valueOf(TestDataContext.get("takeScreenshot"));
        if (!header.isEmpty()) {
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            co.explicitWait("header", header);
            if (takeScreenshot) {
                screenshotService.takeScreenSHot(tc.getScreenshotFolderPath());
            }
            String actualHeader = co.getText("actualHeader");
            String flowTitle = co.getText("flowTitle");
            String flowStep = co.getText("flowStep");
            gu.excelDriver(header, "PageHeader", "writeCell", 0, "Page Names");
            gu.excelDriver(actualHeader, "actualHeader", "writeCell", 0, "Page Names");
            gu.excelDriver(flowTitle, "flowTitle", "writeCell", 0, "Page Names");
            gu.excelDriver(flowStep, "flowStep", "writeCell", 0, "Page Names");

            if (enableColorPallete) {
                co.colorPalette(header, gu);
                gu.excelDriver(header, "PageHeaderConfirm", "writeCell", 0, "ColorPalette");
            }


        }

    }

    @And("User Fills Textboxes: {string} for {string}")
    public void userFillsTextboxes(String pattern,String key) throws InterruptedException, IOException {
        pattern = fetch(pattern,key);
        if (!pattern.isEmpty()) {
            String value;
            gu = utilityManager.getUtils();
            co = pageObjectManager.getComponents();
            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
            List<String> keys = new ArrayList<>(keyValues.keySet());
            for (int i = 0; i < keyValues.size(); i++) {
                value = keyValues.get(keys.get(i));

                if (keys.get(i).equalsIgnoreCase("First name") && value.contains("timeInWords")) {
                    value = value.contains("timeInWords") ? value.replaceAll("timeInWords", gu.timeInWords()) : value;
                    reportService.addValueInExcel(template, templateFilePath, "Report Logs", "First Name", 1, gu.stringToTitleCase(value));
                }

                co.fillTextBox(keys.get(i), value);

            }
        }

    }

    @And("User selects Dropdowns: {string} for {string}")
    public void userSelectsDropdowns(String pattern, String key) throws IOException, InterruptedException {
        pattern = fetch(pattern,key);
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


    @And("Click radio: {string} for {string}")
    public void clickRadio(String label, String key) {
        label = fetch(label,key);
        if (!label.isEmpty()) {
            co = pageObjectManager.getComponents();
            co.click("radio", label);
        }

    }

    @And("Click radios: {string} for {string}")
    public void clickRadios(String pattern, String key) {
        pattern = fetch(pattern,key);
        if (!pattern.isEmpty()) {
            co = pageObjectManager.getComponents();
            gu = utilityManager.getUtils();
            List<String> labels = gu.keyLabels(pattern);

            for (String label : labels) {
                co.click("radio", label);
            }
        }

    }

    @And("Click radioOptions: {string} for {string}")
    public void clickRadioOptions(String pattern, String key) {
        pattern = fetch(pattern,key);
        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        Map<String, String> keyValues = gu.keyValuedPairs(pattern);
        List<String> keys = new ArrayList<>(keyValues.keySet());
        for (int i = 0; i < keyValues.size(); i++) {
            co.click("radioOption", keys.get(i), keyValues.get(keys.get(i)));

        }
    }

    @And("Click the checkbox {string}")
    public void clickTheCheckbox(String statement) {
        co = pageObjectManager.getComponents();
        co.explicitWait("checkbox", statement);
        co.click("checkbox", statement);
    }

    @And("User selects the checks the {string}")
    public void userSelectsTheChecksThe(String pattern) {
        co = pageObjectManager.getComponents();
        gu = utilityManager.getUtils();
        List<String> labels = gu.keyLabels(pattern);

        for (String label : labels) {
            co.click("checks", label);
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

    @And("Click the card {string} and click on {string}")
    public void clickTheCardAndClickOn(String card, String label) {
        if (!card.isEmpty()) {
            co = pageObjectManager.getComponents();
            co.click("SelectCard", card, label);
        }

    }

    @And("RowSet: {string} for {string}")
    public void rowset(String pattern,String key) {
        pattern = fetch(pattern,key);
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
    public void rowsetdrop(String pattern) throws IOException, InterruptedException {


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
                    co.fillRowDrop(keys.get(i), value, n + 1, gu);
                    n++;
                }

            } else {
                co.fillRowDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1, gu);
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
    public void tablesetdrop(String pattern) throws IOException, InterruptedException {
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
                    co.fillTableDrop(keys.get(i), value, n + 1, gu);
                    n++;
                }

            } else {
                co.fillTableDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1, gu);
            }

        }


    }


    @And("Close the Flow")
    public void closeTheFlow() {
        co = pageObjectManager.getComponents();
        co.click("cross", "");
    }


    @And("Knob the Ion: {string} for {string} {string} for {string}")
    public void knobTheIon(String value, String key1, String pattern, String key2) {
        value = fetch(value,key1);
        pattern = fetch(pattern,key2);
        co = pageObjectManager.getComponents();
        gu = utilityManager.getUtils();
        List<String> labels = gu.keyLabels(pattern);
        co.fillTheKnob(value, labels);
    }

    @And("ActionKeys: {string}")
    public void actionkeys(String pattern) {
        co = pageObjectManager.getComponents();
        gu = utilityManager.getUtils();
        List<String> labels = gu.keyLabels(pattern);

        for (String label : labels) {
            co.actionKeys(label);
        }
    }

    @And("User Fills Suggestion Boxes: {string} for {string}")
    public void userFillsSuggestionBoxes(String pattern, String key) throws InterruptedException {
        pattern = fetch(pattern,key);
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

    @And("Upload the document {string}")
    public void uploadTheDocument(String filePath) throws InterruptedException {
        gu = utilityManager.getUtils();
        co = pageObjectManager.getComponents();
        co.explicitWait("Upload Here", "");
        co.click("Upload Here", "");
        co.explicitWait("header", "Drag and drop the file or upload the file form the library");
        co.fileUpload(filePath);

    }

    @Given("PreRequisites Switches:")
    public void prerequisitesSwitches(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        data.forEach(TestDataContext::put);
    }

    @Given("Test Data Preparation for the scenario: {string} and {string}")
    public void testDataPreparationForTheScenarioAnd(String scenario, String testcase) throws IOException {
        reportService.readTestData(scenario,testcase);
    }
}


//package stepDefinition;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import pageObjects.Components;
//import managers.PageObjectManager;
//import utils.GenericUtils;
//import context.TestContextSetup;
//import managers.UtilityManager;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//public class ComponentFunctionalityStepDefinition {
//    PageObjectManager pageObjectManager;
//    UtilityManager utilityManager;
//    GenericUtils gu;
//    Components co;
//    TestContextSetup tc;
//
//    //constructor
//    public ComponentFunctionalityStepDefinition(TestContextSetup tc) {
//        //Object getting life
//        this.pageObjectManager = tc.getPageObjectManager();
//        this.utilityManager = tc.getUtilityManager();
//        this.tc = tc;
//    }
//
//    @And("Check header: {string}")
//    public void checkHeader(String header) {
//        if (!header.isEmpty()) {
//            gu = utilityManager.getUtils();
//            co = pageObjectManager.getComponents();
//            co.explicitWait("header", header);
//        }
//    }
//
//    @And("Click radio: {string}")
//    public void clickRadio(String label) {
//        if (!label.isEmpty()) {
//            co = pageObjectManager.getComponents();
//            co.click("radio", label);
//        }
//    }
//
//    @Then("Click button: {string}")
//    public void clickButton(String buttonLabel) {
//        if (!buttonLabel.isEmpty()) {
//            co = pageObjectManager.getComponents();
//            co.explicitWait("button", buttonLabel);
//            co.click("button", buttonLabel);
//        }
//    }
//
//    @And("Click the checkbox {string}")
//    public void clickTheCheckbox(String statement) {
//        co = pageObjectManager.getComponents();
//        co.explicitWait("checkbox", statement);
//        co.click("checkbox", statement);
//    }
//
//    @And("User Fills Textboxes: {string}")
//    public void userFillsTextboxes(String pattern) {
//        if (!pattern.isEmpty()) {
//            String value;
//            gu = utilityManager.getUtils();
//            co = pageObjectManager.getComponents();
//            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
//            List<String> keys = new ArrayList<>(keyValues.keySet());
//            for (int i = 0; i < keyValues.size(); i++) {
//                value = keyValues.get(keys.get(i));
//                value = value.contains("timeInWords") ? value.replaceAll("timeInWords", gu.timeInWords()) : value;
//                co.fillTextBox(keys.get(i), value);
//            }
//        }
//    }
//
//    @And("User Fills Suggestion Boxes: {string}")
//    public void userFillsSuggestionBoxes(String pattern) {
//        if (!pattern.isEmpty()) {
//            String value;
//            gu = utilityManager.getUtils();
//            co = pageObjectManager.getComponents();
//            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
//            List<String> keys = new ArrayList<>(keyValues.keySet());
//            for (int i = 0; i < keyValues.size(); i++) {
//                value = keyValues.get(keys.get(i));
//                value = value.contains("timeInWords") ? value.replaceAll("timeInWords", gu.timeInWords()) : value;
//                co.fillSuggestionBox(keys.get(i), value);
//            }
//        }
//    }
//
//    @And("User selects Dropdowns: {string}")
//    public void userSelectsDropdowns(String pattern) throws IOException {
//        if (!pattern.isEmpty()) {
//
//            gu = utilityManager.getUtils();
//            co = pageObjectManager.getComponents();
//            Map<String, String> keyValues = gu.keyValuedPairs(pattern);
//            List<String> keys = new ArrayList<>(keyValues.keySet());
//            for (int i = 0; i < keyValues.size(); i++) {
//
//                co.selectDropDown(keys.get(i), keyValues.get(keys.get(i)), gu);
//            }
//        }
//    }
//
//    @And("Click radios: {string}")
//    public void clickRadios(String pattern) {
//        if (!pattern.isEmpty()) {
//            gu = utilityManager.getUtils();
//            co = pageObjectManager.getComponents();
//            List<String> labels = gu.keyLabels(pattern);
//            for (String label : labels) {
//                co.click("radio", label);
//            }
//
//        }
//    }
//
//
//    @And("Click the card {string} and click on {string}")
//    public void clickTheCardAndClickOn(String card, String label) {
//        if (!card.isEmpty()) {
//            co = pageObjectManager.getComponents();
//            co.click("SelectCard", card, label);
//        }
//    }
//
//    @And("RowSet: {string}")
//    public void rowset(String pattern) {
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
//        List<String> keys = new ArrayList<>(keyValues.keySet());
//        for (int i = 0; i < keyValues.size(); i++) {
//            String values = keyValues.get(keys.get(i));
//            int n = 0;
//            if (values.contains(",")) {
//                String[] valueSet = values.split(",");
//                for (String value : valueSet) {
//                    co.fillRowBox(keys.get(i), value, n + 1);
//                    n++;
//                }
//            } else {
//                co.fillRowBox(keys.get(i), keyValues.get(keys.get(i)), n + 1);
//            }
//
//        }
//
//
//    }
//
//    @And("RowSetDrop: {string}")
//    public void rowsetdrop(String pattern) {
//
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
//        List<String> keys = new ArrayList<>(keyValues.keySet());
//        for (int i = 0; i < keyValues.size(); i++) {
//            String values = keyValues.get(keys.get(i));
//            int n = 0;
//            if (values.contains(",")) {
//                String[] valueSet = values.split(",");
//                for (String value : valueSet) {
//                    co.fillRowDrop(keys.get(i), value, n + 1,gu);
//                    n++;
//                }
//            } else {
//                co.fillRowDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1,gu);
//            }
//
//        }
//
//    }
//
//    @And("TableSet: {string}")
//    public void tableset(String pattern) {
//
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
//        List<String> keys = new ArrayList<>(keyValues.keySet());
//        for (int i = 0; i < keyValues.size(); i++) {
//            String values = keyValues.get(keys.get(i));
//            int n = 0;
//            if (values.contains(",")) {
//                String[] valueSet = values.split(",");
//                for (String value : valueSet) {
//                    co.fillTableBox(keys.get(i), value, n + 1);
//                    n++;
//                }
//            } else {
//                co.fillTableBox(keys.get(i), keyValues.get(keys.get(i)), n + 1);
//            }
//
//        }
//    }
//
//    @And("TableSetDrop: {string}")
//    public void tablesetdrop(String pattern) {
//
//
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        Map<String, String> keyValues = gu.keyValuedTablePairs(pattern);
//        List<String> keys = new ArrayList<>(keyValues.keySet());
//        for (int i = 0; i < keyValues.size(); i++) {
//            String values = keyValues.get(keys.get(i));
//            int n = 0;
//            if (values.contains(",")) {
//                String[] valueSet = values.split(",");
//                for (String value : valueSet) {
//                    co.fillTableDrop(keys.get(i), value, n + 1,gu);
//                    n++;
//                }
//            } else {
//                co.fillTableDrop(keys.get(i), keyValues.get(keys.get(i)), n + 1,gu);
//            }
//
//        }
//    }
//
//    @And("Knob the Ion: {string} {string}")
//    public void knobTheIon(String value, String pattern) {
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        List<String> labels = gu.keyLabels(pattern);
//        co.fillTheKnob(value,labels);
//    }
//
//
//    @And("Click radioOptions: {string}")
//    public void clickRadioOptions(String pattern) {
//        gu = utilityManager.getUtils();
//        co = pageObjectManager.getComponents();
//        Map<String, String> keyValues = gu.keyValuedPairs(pattern);
//        List<String> keys = new ArrayList<>(keyValues.keySet());
//        for (int i = 0; i < keyValues.size(); i++) {
//            co.click("radioOption",keys.get(i),keyValues.get(keys.get(i)));
//        }
//    }
//}
