package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testData.TestDataContext;
import utils.GenericUtils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.*;

public class Components {
    public WebDriver driver;
    Boolean enableDropdownCheck;
    public Components(WebDriver driver){
        this.driver = driver;
    }
    String getProduct(String product){
        return "//li[contains(text(),'"+product+"')]";
    }
    String getButton(String label){
        return "//button[contains(text(),'"+label+"')] | //button/descendant::*[contains(text(),'"+label+"')]";
    }
    String getPageHeader(String label){
        return "//span[contains(text(),\"" + label + "\")]";
    }
    String getCheckBox(String label){
        return "//span[contains(text(),'"+label+"')]/ancestor::span/preceding-sibling::span";
    }
    String getChecks(String label){
        return "//span[contains(text(),'"+label+"')]/ancestor::div[contains(@class,'horizontalbreak__column')]/descendant::span[contains(@class,'mat-checkbox-inner-container')]";
    }
    String getCard(String title,String label){

        return "//span[contains(text(),'"+title+"')]/parent::div/descendant::div[contains(text(),'"+label+"')]";
    }
    String getRadioOption(String title,String label){

        return "//span[contains(text(),'"+title+"')]/ancestor::p/following-sibling::div/descendant::label[contains(text(),'"+label+"')]";
    }
    String getGridCheckBox(String label){
        return "//span/b[contains(text(),'"+label+"')]/ancestor::span/preceding-sibling::span";
    }
    String getRadio(String label){
        return "//label[contains(text(),'"+label+"')]";
    }
    String getTextBox(String label){
        return "(//span[starts-with(text(),'"+label+"')]/ancestor::span/preceding-sibling::input)";
    }
    String getTableBox(String label, int n){
        return "(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])["+n+"]/descendant::span[starts-with(text(),'"+label+"')]/ancestor::span/preceding-sibling::input";
    }
    String getRowBox(String label, int n){

        return "(//span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')]/descendant::input[contains(@class,'mat-input-element')])["+n+"]";
    }
    By tableBox = By.xpath("(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])");
    By knob = By.xpath("(//*[contains(text(),'How many dependents')]/following-sibling::*/child::input)");
    By uploadHere = By.xpath("//span[contains(text(),'Upload here')]");
    By uploadFile = By.xpath("//input[@type='file']");
    private String getMultiTextBox(int index){
        return "(//mat-form-field/descendant::input)["+index+"]";
    }
    String getDropDown(String label){
        return "//span[contains(text(),'"+label+"')]/ancestor::div[contains(@class,'mat-form-field-infix')]";
    }
    String getTableDrop(String label, int n){
        return "(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])["+n+"]/descendant::span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'mat-form-field-infix')]";
    }
    String getRowDrop(String label, int n){
        return "(//span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')]/descendant::mat-select)["+n+"]";
    }
    String getDropDownValue(String value){
        return "//span[contains(text(),'"+value+"')]/ancestor::mat-option";
    }



    public void explicitWait(String element, String index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20, 1));
        switch (element) {
            case "getProduct":
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getProduct(index))));
                break;
            case "Upload Here":
                wait.until(ExpectedConditions.elementToBeClickable(uploadHere));
                break;
            case "You can select a Product":
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='"+index+"']/following-sibling::div[contains(@class,'dropdown')]/descendant::img")));
                break;
            case "button":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getButton(index))));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getButton(index))));
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getButton(index))));
                break;
            case "header":
                wait = new WebDriverWait(driver, Duration.ofSeconds(3600, 1));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getPageHeader(index))));
                break;
            case "checkbox":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getCheckBox(index))));
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getCheckBox(index))));
                break;
            case "gridCheckbox":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getGridCheckBox(index))));
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getGridCheckBox(index))));
                break;
            default:
                break;
        }

    }
    public void click(String element, String index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
        switch (element) {
            case "getProduct":
                driver.findElement(By.xpath(getProduct(index))).click();
                break;
            case "Upload Here":
                driver.findElement(uploadHere).click();
                break;
            case "You can select a Product":
                driver.findElement(By.xpath("//span[text()='"+index+"']/following-sibling::div[contains(@class,'dropdown')]/descendant::img")).click();
                break;
            case "button":
                driver.findElement(By.xpath(getButton(index))).click();
                break;
            case "checkbox":
                driver.findElement(By.xpath(getCheckBox(index))).click();
                break;
            case "checks":
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getChecks(index))));
                driver.findElement(By.xpath(getChecks(index))).click();
                break;
            case "gridCheckbox":
                driver.findElement(By.xpath(getGridCheckBox(index))).click();
                break;

            case "radio":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRadio(index))));
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRadio(index))));
                driver.findElement(By.xpath(getRadio(index))).click();
                break;
            case "cross":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getPageHeader(index))));
                driver.findElement(By.xpath("//span[contains(@class,'close')]")).click();
                break;





            default:
                break;
        }

    }
    public void fillTextBox(String label, String value) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
        WebElement textbox;
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getTextBox(label))));
        int n = driver.findElements(By.xpath(getTextBox(label))).size();
        for(int i = 1;i<=n;i++){
            textbox = driver.findElement(By.xpath(getTextBox(label)+"["+i+"]"));
            if(textbox.isEnabled()){
                textbox.clear();
                textbox.sendKeys(value);
//                String color = textbox.getCssValue("caret-color");
//                System.out.println("Hi Buddy the color is"+color);
//                Thread.sleep(1000);
//                textbox.sendKeys(Keys.ARROW_DOWN);


//                while(!color.equals("rgb(39, 54, 138)")){
//                    List<WebElement> suggestions = driver.findElements(
//                            By.cssSelector("ul[role='listbox'] li"));
//                    for (WebElement suggestion : suggestions) {
//                        System.out.println(suggestion.getText());
//                    }
//                    textbox.sendKeys(Keys.ARROW_DOWN);
//
//
//                }


                break;
            }
        }
    }
    public void fillSuggestionBox(String label, String value) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
        WebElement textbox;
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getTextBox(label))));
        int n = driver.findElements(By.xpath(getTextBox(label))).size();
        for(int i = 1;i<=n;i++){
            textbox = driver.findElement(By.xpath(getTextBox(label)+"["+i+"]"));
            if(textbox.isEnabled()){
                textbox.clear();
                textbox.sendKeys(value);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'pac-item')]")));
                driver.findElement(By.xpath("//div[contains(@class,'pac-item')]")).click();
//                String color = textbox.getCssValue("caret-color");
//                System.out.println("Hi Buddy the color is"+color);
//                Thread.sleep(1000);
//                textbox.sendKeys(Keys.ARROW_DOWN);


//                while(!color.equals("rgb(39, 54, 138)")){
//                    List<WebElement> suggestions = driver.findElements(
//                            By.cssSelector("ul[role='listbox'] li"));
//                    for (WebElement suggestion : suggestions) {
//                        System.out.println(suggestion.getText());
//                    }
//                    textbox.sendKeys(Keys.ARROW_DOWN);
//
//
//                }


                break;
            }
        }
    }
    public void selectDropDown(String label, String value, GenericUtils gu) throws IOException, InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50, 1));
        enableDropdownCheck = Boolean.valueOf(TestDataContext.get("enableDropdownCheck"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getDropDown(label))));
        driver.findElement(By.xpath(getDropDown(label))).click();


        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getDropDownValue(value))));
        if(enableDropdownCheck){
            scrollDrop(gu,label);
        }
        driver.findElement(By.xpath(getDropDownValue(value))).click();
    }

    public void click(String element, String title, String label) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
        switch (element) {
            case "SelectCard":
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(getCard(title,""))));
                if(!driver.findElements(By.xpath(getCard(title, label))).isEmpty()){
                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getCard(title,label))));
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getCard(title,label))));
                    driver.findElement(By.xpath(getCard(title,label))).click();
                }

                break;
            case "radioOption":
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRadioOption(title,label))));
                int n = driver.findElements(By.xpath((getRadioOption(title,label)))).size();
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("("+getRadioOption(title,label)+")["+n+"]")));
                driver.findElement(By.xpath("("+getRadioOption(title,label)+")["+n+"]")).click();
                break;


            default:
                break;
        }
    }
    public void fillTableBox(String label, String value, int index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
        List<WebElement> rows = driver.findElements(tableBox);
        if(index<= rows.size()){
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getTableBox(label,index))));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getTableBox(label,index))));
            driver.findElement(By.xpath(getTableBox(label,index))).clear();
            driver.findElement(By.xpath(getTableBox(label,index))).sendKeys(value);
        }
    }
    public void fillRowBox(String label, String value, int index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000, 1));
        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
        List<WebElement> rows = driver.findElements(tableBox);
        if(index<= rows.size()){
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRowBox(label,index))));
            driver.findElement(By.xpath(getRowBox(label,index))).clear();
            driver.findElement(By.xpath(getRowBox(label,index))).sendKeys(value);
        }
    }
    public void fillTableDrop(String label, String value, int index,GenericUtils gu) throws IOException, InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
        enableDropdownCheck = Boolean.valueOf(TestDataContext.get("enableDropdownCheck"));
        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
        List<WebElement> rows = driver.findElements(tableBox);
        if(index<= rows.size()){
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getTableDrop(label,index))));
            driver.findElement(By.xpath(getTableDrop(label,index))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getTableDrop(label,index))));
            if(enableDropdownCheck){
                scrollDrop(gu,label);
            }
            driver.findElement(By.xpath(getDropDownValue(value))).click();
        }
    }
    public void fillRowDrop(String label, String value, int index,GenericUtils gu) throws IOException, InterruptedException {
        enableDropdownCheck = Boolean.valueOf(TestDataContext.get("enableDropdownCheck"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000, 1));
        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
        List<WebElement> rows = driver.findElements(tableBox);
        if(index<= rows.size()){
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRowDrop(label,index))));
            driver.findElement(By.xpath(getRowDrop(label,index))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRowDrop(label,index))));
            if(enableDropdownCheck){
                scrollDrop(gu,label);
            }
            driver.findElement(By.xpath(getDropDownValue(value))).click();
        }

    }

    public void fillTheKnob(String value,List<String> labels) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000, 1));
        wait.until(ExpectedConditions.presenceOfElementLocated(knob));
        driver.findElement(knob).sendKeys(value);
        if(Integer.parseInt(value)>0){
            for(int i =1; i<=Integer.parseInt(value);i++){
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getMultiTextBox(i))));
                driver.findElement(By.xpath(getMultiTextBox(i))).sendKeys(labels.get(i-1));
            }
        }

    }

    public void actionKeys(String label) {
        Actions actions = new Actions(driver);
        switch (label) {
            case "DownArrow":

                actions.sendKeys(Keys.ARROW_DOWN).perform();
                break;
            case "Enter":
                actions.sendKeys(Keys.ENTER).perform();
                break;
            default:
                break;
        }


    }

    public void colorPalette(String header, GenericUtils gu) throws IOException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String menuColor,borderColor,progressBarColor,headingColor,iconColor,imgSrc, continueBG, continueBorder, continueText, backBG = "", backBorder="", backText = "";
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2, 1));
        WebElement menu,border,progressBar,heading, continueButton;
        menu = driver.findElement(By.xpath("//div[contains(@class,'vg-grid__col--width-25percent ng-star-inserted')]"));
        border = driver.findElement(By.className("theme"));
        heading = driver.findElement(By.xpath(getPageHeader(header)));
        progressBar = driver.findElement(By.xpath("//p[contains(@class,'modern-form__app-form__app-progress__left-to-do__sections__section__label')]"));

        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'vg-grid__col--width-25percent ng-star-inserted')]")));
        //menuColor = driver.findElement(By.xpath("//div[contains(@class,'vg-grid__col--width-25percent ng-star-inserted')]/div")).getCssValue("background-color");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("theme")));
        borderColor = driver.findElement(By.className("theme")).getCssValue("background");


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//ui-image/descendant::img)[1]")));
        imgSrc = driver.findElement((By.xpath("(//ui-image/descendant::img)[1]"))).getAttribute("src");

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Continue')]")));
        continueBG = driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).getCssValue("background-color");
        continueBorder = driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).getCssValue("border-color");
        continueText = driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).getCssValue("color");
        boolean backExists = false;
        try{
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button/p[contains(text(),'back')]")));
            backExists=true;

        } catch (TimeoutException e){

        }
        if(backExists){
            backBG = driver.findElement(By.xpath("//p[contains(text(),'back')]/ancestor::button")).getCssValue("background-color");
            backBorder = driver.findElement(By.xpath("//p[contains(text(),'back')]/ancestor::button")).getCssValue("border-color");
            backText = driver.findElement(By.xpath("//p[contains(text(),'back')]/ancestor::button")).getCssValue("color");
        }
        backBG = backExists==false?"NA":backBG;
        backBorder = backExists==false?"NA":backBorder;
        backText = backExists==false?"NA":backText;



        boolean isRadiosExist=false;
        String radioBeforeBorder,radioBeforeText,radioBeforeBG,radioRadius,radioAfterBG,radioAfterText,radioName;
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//label[contains(@class,'uiradio__content__radio__label')]")));
            isRadiosExist = true;
        }catch (TimeoutException e){

        }
        if(isRadiosExist){
            List<WebElement> radios = driver.findElements(By.xpath("(//label[contains(@class,'uiradio__content__radio__label')])"));
            Map<String, String> excelFeederRadios;

            String radioXpath = "(//label[contains(@class,'uiradio__content__radio__label')])";
            int i = 1;
            int num = radios.size();
            for(WebElement radio:radios){

                radioBeforeBorder = "";
                radioBeforeText="";
                radioBeforeBG="";
                radioRadius="";
                radioAfterBG="";
                radioAfterText="";
                radioName = "";
                boolean isradioClickable = false;
                try{
                    wait.until(ExpectedConditions.elementToBeClickable(radio));
                    isradioClickable = true;
                }catch (TimeoutException e){

                }

                radioName = driver.findElement(By.xpath(radioXpath+"["+i+"]")).getText();
                radioName = radioName.isEmpty()?"Hidden Element":radioName;
                radioBeforeText = (radio.getCssValue("color"));
                radioBeforeBorder = (radio.getCssValue("border-color"));
                radioBeforeBG = (radio.getCssValue("background"));
                radioRadius = (radio.getCssValue("border-radius"));
                if(isradioClickable){
                    radio.click();
                }

                radioAfterText = (radio.getCssValue("color"));
                radioAfterBG = (radio.getCssValue("background"));

                gu.excelDriver(header, "PageHeader", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioName), "radioName", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioBeforeText), "radioBeforeText", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioBeforeBorder), "radioBeforeBorder", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioBeforeBG), "radioBeforeBG", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioRadius), "radioRadius", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioAfterText), "radioAfterText", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(gu.colorCodes(radioAfterBG), "radioAfterBG", "writeCell", 0,"RadiosPalette");
                gu.excelDriver(header, "PageHeaderConfirm", "writeCell", 0,"RadiosPalette");

                i++;
            }
        }


        gu.excelDriver(gu.colorCodes(borderColor), "borderColor", "writeCell", 0,"ColorPalette");
        gu.excelDriver(imgSrc, "imgSrc", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(continueBG) ,"continueBG", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(continueBorder), "continueBorder", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(continueText), "continueText", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(backBG), "backBG", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(backBorder), "backBorder", "writeCell", 0,"ColorPalette");
        gu.excelDriver(gu.colorCodes(backText), "backText", "writeCell", 0,"ColorPalette");





//        System.out.println(header+" - "+"Menu Color - "+menuColor+"Border Color - "+borderColor+"Heading Color - "+headingColor);




    }

    public void scrollDrop(GenericUtils gu, String label) throws IOException, InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(4, 1));
        List<WebElement> elements = new ArrayList<>();
        Actions actions = new Actions(driver);
        System.out.println(label);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@role,'list')]")));
        WebElement list = driver.findElement(
                By.xpath("//div[contains(@role,'list')]")
        );
        //Lazy-loaded DOM VirtualList
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(100);
        long scrollHeight = ((Number) Objects.requireNonNull(js.executeScript(
                "return arguments[0].scrollHeight",
                driver.findElement(
                        By.xpath("//div[contains(@role,'list')]")
                )
        ))).longValue();
        Thread.sleep(100);
        long clientHeight = ((Number) Objects.requireNonNull(js.executeScript(
                "return arguments[0].clientHeight",
                driver.findElement(
                        By.xpath("//div[contains(@role,'list')]")
                )
        ))).longValue();

        int i = 0;
        int size = 0;
        Thread.sleep(100);
        if(scrollHeight > clientHeight){
            while (true) {
                i = size;
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//mat-option/span")));
                elements = driver.findElements(By.xpath("//mat-option/span"));
                size= elements.size();
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//mat-option/span)"+"["+size+"]")));


                Thread.sleep(100);
                js.executeScript(
                        "arguments[0].scrollTop += "+scrollHeight,
                        list
                );


                try{
                    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//mat-option/span"),size));
                } catch (Exception e) {
//                    js.executeScript(
//                            "arguments[0].scrollTop -= "+scrollHeight/2,
//                            list
//                    );
                    js.executeScript(
                            "arguments[0].scrollTop += "+scrollHeight,
                            list
                    );
                }

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//mat-option/span)"+"["+size+"]")));
                size= elements.size();

                if(i==size){
                    break;
                }
            }
        }





        elements = driver.findElements(By.xpath("//mat-option/span"));
        String dropValues = "";
        for(WebElement element : elements){
            dropValues = dropValues.concat(element.getText().trim().concat(";"));
        }
        gu.importDropDownLabel(label,dropValues);
        String actualHeader = getText("actualHeader");
        String flowTitle = getText("flowTitle");
        gu.excelDriver(actualHeader, "actualHeader", "writeCell", 0,"Drop Down Values");
        gu.excelDriver(flowTitle, "flowTitle", "writeCell", 0,"Drop Down Values");

    }

    public void fileUpload(String filePath) {
        WebDriverWait wait  = new WebDriverWait(driver,Duration.ofSeconds(20,1));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(uploadFile));
        driver.findElement(uploadFile).sendKeys(filePath);
        driver.findElement(By.xpath("//userportal-button[2]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Successfully uploaded documents')]")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(text(),'Successfully uploaded documents')]")));

    }

    public String getText(String label) {
        String value = "NA";
        switch (label) {
            case "flowTitle":
                value = driver.findElement(By.xpath("(//dynamic-text/descendant::span[contains(@class,'dynamic-text__text ng-star-inserted')])[1]")).getText();
                break;
            case "actualHeader":
                value = driver.findElement(By.xpath("(//dynamic-text/descendant::span[contains(@class,'dynamic-text__text ng-star-inserted')])[2]")).getText();
                break;
            case "flowStep":
                List<WebElement> flowSteps = driver.findElements(By.xpath("//div[contains(@class,'modern-form__app-form__app-progress')]/p"));
                for(WebElement e :flowSteps){
                    if(e.getCssValue("font-weight").equals("600")){
                        value=e.getText();
                        break;
                    }
                }
                break;
            default:
                value = "NA";
                break;
        }
        return !value.isEmpty() ?value:"NA";
    }
}




//package pageObjects;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.GenericUtils;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//
//public class Components {
//    public WebDriver driver;
//
//    public Components(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    String getProduct(String product) {
//        return "//li[contains(text(),'" + product + "')]";
//    }
//
//    String getButton(String label) {
//        return "//button[contains(text(),'" + label + "')]|//button/descendant::*[contains(text(),'" + label + "')]";
//    }
//
//    String getPageHeader(String label) {
//        return "//span[contains(text(),\""+label+"\")]";
//    }
//
//    String getCheckBox(String label) {
//        return "//span[contains(text(),'" + label + "')]/ancestor::span/preceding-sibling::span";
//    }
//
//    String getChecks(String label) {
//        return "//span[contains(text(),'" + label + "')]/ancestor::div[contains(@class,'horizontalbreak__column')]/descendant::span[contains(@class,'mat-checkbox-inner-container')]";
//    }
//
//    String getCard(String title, String label) {
//        return "//span[contains(text(),'" + title + "')]/parent::div/descendant::div[contains(text(),'" + label + "')]";
//    }
//
//    String getRadioOption(String title, String label) {
//        return "//span[contains(text(),'" + title + "')]/ancestor::p/following-sibling::div/descendant::label[contains(text(),'" + label + "')]";
//    }
//
//    String getGridCheckBox(String label) {
//        return "//span/b[contains(text(),'" + label + "')]/ancestor::span/preceding-sibling::span";
//    }
//
//    String getRadio(String label) {
//        return "//label[contains(text(),'" + label + "')]";
//    }
//    String getTextBox(String label) {
//        return "(//span[starts-with(text(),'"+label+"')]/ancestor::span/preceding-sibling::input)";
//    }
//    String getTableBox(String label, int n) {
//        return "(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])["+n+"]/descendant::span[starts-with(text(),'"+label+"')]/ancestor::span/preceding-sibling::input";
//    }
//    String getRowBox(String label, int n) {
//        return "(//span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')]/descendant::input[contains(@class,'mat-input-element')])["+n+"]";
//    }
//
//
//
//    By tableBox = By.xpath("(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])");
//    By knob = By.xpath("(//*[contains(text(),'How many dependents')]/following-sibling::*/child::input)");
//    public String getMultiTextBox(int index){
//        return "(//mat-form-field/descendant::input)["+index+"]";
//    }
//    String getDropDown(String label) {
//        return "(//span[contains(text(),'"+label+"')]/ancestor::div[contains(@class,'mat-form-field-infix')])";
//    }
//    String getTableDrop(String label,int n) {
//        return "(//input[contains(@class,'mat-input-element')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')])["+n+"]/descendant::span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'mat-form-field-infix')]";
//    }
//    String getRowDrop(String label,int n) {
//        return "(//span[starts-with(text(),'"+label+"')]/ancestor::div[contains(@class,'horizontalbreak ng-star-inserted')]/descendant::mat-select)["+n+"]";
//         }
//    String getDropDownValue(String value) {
//        return "//span[contains(text(),'"+value+"')]/ancestor::mat-option";
//    }
//
//    public void explicitWait(String element, String index) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
//        switch (element) {
//            case "getProduct":
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getProduct(index))));
//                break;
//
//            case "header":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getPageHeader(index))));
//                break;
//            case "button":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getButton(index))));
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getButton(index))));
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getButton(index))));
//                break;
//            case "checkbox":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getCheckBox(index))));
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getCheckBox(index))));
//
//                break;
//            case "gridCheckbox":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getGridCheckBox(index))));
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getGridCheckBox(index))));
//
//                break;
//            default:
//                break;
//        }
//    }
//
//    public void click(String element, String index) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
//        switch (element) {
//            case "getProduct":
//                driver.findElement(By.xpath(getProduct(index))).click();
//                break;
//            case "button":
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getButton(index))));
//                driver.findElement(By.xpath(getButton(index))).click();
//                break;
//            case "checkbox":
//                driver.findElement(By.xpath(getCheckBox(index))).click();
//                break;
//            case "checks":
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getChecks(index))));
//                driver.findElement(By.xpath(getChecks(index))).click();
//                break;
//            case "gridCheckbox":
//                driver.findElement(By.xpath(getGridCheckBox(index))).click();
//                break;
//            case "radio":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRadio(index))));
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRadio(index))));
//                driver.findElement(By.xpath(getRadio(index))).click();
//                break;
//
//            default:
//                break;
//        }
//    }
//
//    public void click(String element, String title, String label) {
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30,1));
//        switch(element){
//            case "SelectCard":
//                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(getCard(title,""))));
//                if(!driver.findElements(By.xpath(getCard(title,label))).isEmpty()){
//                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getCard(title,label))));
//                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getCard(title,label))));
//                    driver.findElement(By.xpath(getCard(title,label))).click();
//                }
//                break;
//            case "radioOption":
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRadioOption(title,label))));
//                int n = driver.findElements(By.xpath(getRadioOption(title,label))).size();
//                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("("+getRadioOption(title,label)+")["+n+"]")));
//                driver.findElement(By.xpath("("+getRadioOption(title,label)+")["+n+"]")).click();
//                break;
//            default:
//                break;
//        }
//    }
//
//    public void fillTextBox(String label, String value) {
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10,1));
//        WebElement textbox;
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getTextBox(label))));
//        int n = driver.findElements(By.xpath(getTextBox(label))).size();
//        for(int i = 1; i<=n; i++){
//            textbox = driver.findElement(By.xpath(getTextBox(label)+"["+i+"]"));
//            if(textbox.isEnabled()){
//                textbox.clear();
//                textbox.sendKeys(value);
//                break;
//            }
//        }
//    }
//
//    public void fillSuggestionBox(String label, String value) {
//
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10,1));
//        WebElement textbox;
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getTextBox(label))));
//        int n = driver.findElements(By.xpath(getTextBox(label))).size();
//        for(int i = 1; i<=n; i++){
//            textbox = driver.findElement(By.xpath(getTextBox(label)+"["+i+"]"));
//            if(textbox.isEnabled()){
//                textbox.clear();
//                textbox.sendKeys(value);
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'pac-item')]")));
//                driver.findElement(By.xpath("//div[contains(@class,'pac-item')]")).click();
//                break;
//            }
//        }
//    }
//
//    public void selectDropDown(String label, String value, GenericUtils gu) throws IOException {
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50,1));
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getDropDown(label))));
//        driver.findElement(By.xpath(getDropDown(label))).click();
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getDropDownValue(value))));
//        scrollDrop(gu,label);
//        driver.findElement(By.xpath(getDropDownValue(value))).click();
//    }
//
//    private void scrollDrop(GenericUtils gu, String label) throws IOException {
//        //Handling lazy-loaded DOM VirtualList
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(4));
//        List<WebElement> elements = new ArrayList<>();
//        System.out.println(label);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@role,'list')]")));
//        WebElement list = driver.findElement(By.xpath("//div[contains(@role,'list')]"));
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        long scrollHeight = ((Number) Objects.requireNonNull(js.executeScript(
//                "return arguments[0].scrollHeight",driver.findElement(By.xpath("//div[contains(@role,'list')]"))
//        ))).longValue();
//        long clientHeight = ((Number) Objects.requireNonNull(js.executeScript(
//                "return arguments[0].clientHeight",driver.findElement(By.xpath("//div[contains(@role,'list')]"))
//        ))).longValue();
//        int i = 0;
//        int size = 0;
//        if(scrollHeight>clientHeight){
//            while(true){
//                i=size;
//                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//mat-option/span")));
//                elements = driver.findElements(By.xpath("//mat-option/span"));
//                size = elements.size();
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//mat-option/span)"+"["+size+"]")));
//                js.executeScript("arguments[0].scrollTop +="+scrollHeight,list);
//                try{
//                    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//mat-option/span"),size));
//                }catch (Exception e){
//                    js.executeScript(
//                            "arguments[0].scrollTop -="+scrollHeight/2,list
//                    );
//                    js.executeScript(
//                            "arguments[0].scrollTop +="+scrollHeight,list
//                    );
//                }
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//mat-option/span)"+"["+size+"]")));
//                size=elements.size();
//                if(i==size){
//                    break;
//                }
//            }
//
//        }
//        elements = driver.findElements(By.xpath("//mat-option/span"));
//        String dropValues = "";
//        for(WebElement element:elements){
//            dropValues = dropValues.concat(element.getText().trim().concat(";"));
//        }
//        gu.importDropDownLabel(label,dropValues);
//
//
//    }
//
//    public void fillRowBox(String label, String value, int index) {
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10,1));
//        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
//        List<WebElement> rows = driver.findElements(tableBox);
//        if(index<=rows.size()){
//
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getRowBox(label,index))));
//            driver.findElement(By.xpath(getRowBox(label,index))).clear();
//            driver.findElement(By.xpath(getRowBox(label,index))).sendKeys(value);
//        }
//
//
//    }
//
//    public void fillRowDrop(String label, String value, int index, GenericUtils gu) {
//
//
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50,1));
//        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
//        List<WebElement> rows = driver.findElements(tableBox);
//        if(index<=rows.size()){
//
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRowDrop(label,index))));
//            driver.findElement(By.xpath(getRowDrop(label,index))).click();
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getRowDrop(label,index))));
//            driver.findElement(By.xpath(getDropDownValue(value))).click();
//        }
//    }
//
//    public void fillTableBox(String label, String value, int index) {
//
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50,1));
//        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
//        List<WebElement> rows = driver.findElements(tableBox);
//        if(index<=rows.size()){
//
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getTableBox(label,index))));
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getTableBox(label,index))));
//            driver.findElement(By.xpath(getTableBox(label,index))).clear();
//            driver.findElement(By.xpath(getTableBox(label,index))).sendKeys(value);
//        }
//    }
//
//    public void fillTableDrop(String label, String value, int index, GenericUtils gu) {
//
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50,1));
//        wait.until(ExpectedConditions.presenceOfElementLocated(tableBox));
//        List<WebElement> rows = driver.findElements(tableBox);
//        if(index<=rows.size()){
//
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getTableDrop(label,index))));
//            driver.findElement(By.xpath(getTableDrop(label,index))).click();
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getTableDrop(label,index))));
//            driver.findElement(By.xpath(getDropDownValue(value))).click();
//        }
//    }
//
//    public void fillTheKnob(String value, List<String> labels) {
//            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10,1));
//            wait.until(ExpectedConditions.presenceOfElementLocated(knob));
//            driver.findElement(knob).sendKeys(value);
//            if(Integer.parseInt(value)>0){
//                for(int i = 1; i<=Integer.parseInt(value);i++){
//                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getMultiTextBox(i))));
//                    driver.findElement(By.xpath(getMultiTextBox(i))).sendKeys(labels.get(i-1));
//                }
//            }
//    }
//}
