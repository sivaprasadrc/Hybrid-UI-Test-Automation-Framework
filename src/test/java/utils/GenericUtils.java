package utils;
import com.ibm.icu.text.RuleBasedNumberFormat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;

import context.TestContextSetup;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import hooks.Hooks;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class GenericUtils {
    public WebDriver driver;
    public static int statusCount;
    TestContextSetup tc;
    String reportFilePath;
    Workbook workbook;
    public GenericUtils(WebDriver driver, String reportFilePath, Workbook workbook) {
        this.driver = driver;
        this.reportFilePath = reportFilePath;
        this.workbook = workbook;
    }

    JavascriptExecutor js;

    List<Map<String, String>> logintestData, arrangementTestData;

    public void getWindows(String win) {
        Set<String> allWindows = driver.getWindowHandles();

        for (String child : allWindows) {
            driver.switchTo().window(child);
            if (driver.getTitle().contains(win)) {
                System.out.println(driver.getTitle());
                break;
            }
        }
    }
    public String getWindows(int index) {
        String parentWindow = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();
        List<String> windows = new ArrayList<>(allWindows);
        driver.switchTo().window(windows.get(index));
        String childUrl = driver.getCurrentUrl();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                driver.close(); // close child window
            }
        }
        driver.switchTo().window(parentWindow);
        return childUrl;
    }
    public String getWindows() {
        String parentWindow = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();
        //List<String> windows = new ArrayList<>(allWindows);
        //driver.switchTo().window(windows.get(index));
        String childUrl= "";
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                if(Objects.requireNonNull(driver.getCurrentUrl()).contains("https")){
                    childUrl = driver.getCurrentUrl();
                }
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);
        return childUrl;
    }

    public SearchContext shadowLocator(WebElement root) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        SearchContext shadowDom = (SearchContext) js.executeScript("return arguments[0].shadowRoot", root);
        return shadowDom;
    }

    public String timeStamp() {
        Timestamp instant = Timestamp.from(Instant.now());
        return String.valueOf(instant).replaceAll("[^0-9]", "");
    }

    public void scroll(WebElement element) {
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);

    }

    public Set<Integer> searchAndGetWebElement(String element, String text, Set<Integer> indexSet) {

        Set<Integer> revisedSet = new LinkedHashSet<>();


        for (int i : indexSet) {
            String elementName = driver.findElement(By.xpath(element.concat("[" + i + "]"))).getText();
            if (elementName.contains(text)) {
                revisedSet.add(i);

            }
        }
        Assert.assertTrue(revisedSet.size() > 0, "Component not found in searchAndGetWebElement");

        return revisedSet;
    }

    public Set<Integer> indexSetWrapper(String elements) {
        int size = driver.findElements(By.xpath(elements)).size();
        Set<Integer> indexSet = new LinkedHashSet<>();
        for (int i = 1; i <= size; i++) {
            indexSet.add(i);
        }
        return indexSet;
    }

    public Set<Integer> tableRowColumnIndex(String column, String columnValue, String row, String rowValue) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(column)));
        synchronized (this) {
            this.wait(500);
        }
        List<WebElement> columns = driver.findElements(By.xpath(column));


        Set<Integer> indexSet = new LinkedHashSet<>();

        for (WebElement columnHeader : columns) {
            if (columnHeader.getText().contains(columnValue)) {
                indexSet.add(columns.indexOf(columnHeader) + 1);

                break;
            }
        }
        Assert.assertTrue(indexSet.size() > 0, "Component not found in column header");
        row = row.replaceAll("columnIndex", String.valueOf(indexSet.toArray(new Integer[0])[0]));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(row)));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(row)));
        synchronized (this) {
            this.wait(500);
        }
        List<WebElement> rows = driver.findElements(By.xpath(row));
        for (WebElement rowHeader : rows) {
            if (rowHeader.getText().contains(rowValue)) {
                indexSet.add(rows.indexOf(rowHeader) + 1);
                break;
            }
        }
        Assert.assertTrue(indexSet.size() > 1, "Component not found in row header");

        return indexSet;
    }

    public void textValidation(String expected, String element, String message) {

        String actual = driver.findElement(By.xpath(element)).getText();
        Assert.assertEquals(actual, expected, message);

    }

    public void textValidation(String expected, By element, String message) {

        String actual = driver.findElement(element).getText();
        Assert.assertEquals(actual, expected, message);

    }

    public String excelImportAction(String data, String columnHeader, String rowId) {
        arrangementTestData = Hooks.excelArrangementData;

        System.out.println(arrangementTestData.size());
        data = (data.equals("<fetch>")) ? arrangementTestData.get(Integer.parseInt(rowId) - 1).get(columnHeader) : data;
        return data;
    }

    public String todayDate() {
        LocalDate today = LocalDate.now();
        return String.valueOf(today);
    }

    public String presentTime() {

        return LocalTime.now().toString().substring(0,8);
    }
//    public LocalTime presentTime() {
//
//        return LocalTime.now();
//    }

    //for the giver column name and row number, this will pick the element
    public String pickCellValueFromTRtable(String columnName, String rowName) {
        String cellValue = "";


        return cellValue;
    }

    //    public String excelImport(String data, String columnHeader){
//        logintestData = Hooks.excelLoginData;
//        data = (data.equals("<fetch>"))?logintestData.get(0).get(columnHeader):data;
//        return data;
//    }
    public void excelExport(String cellValue) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Data");
        Row row2 = sheet.createRow(1);
        row2.createCell(0).setCellValue(1);
        row2.createCell(1).setCellValue(cellValue);

        FileOutputStream fileOut = new FileOutputStream("src/test/resources/result.xlsx");
        workbook.write(fileOut);
        workbook.close();
        fileOut.close();

        System.out.println("Excel written successfully!");

    }

    public String excelImport(String path, String sheetName, int row, int col) throws IOException {
        FileInputStream fis = new FileInputStream("src/test/resources/result.xlsx");
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet("Data");
        Cell cell = sheet.getRow(1).getCell(1);

        cell.setCellType(CellType.STRING);
        String value = cell.getStringCellValue();

        wb.close();
        fis.close();

        return value;
    }

    public String timeInWords() {
        LocalTime time = LocalTime.now();
        int hour = time.getHour();
        int minute = time.getMinute();
        RuleBasedNumberFormat nf = new RuleBasedNumberFormat(Locale.ENGLISH, RuleBasedNumberFormat.SPELLOUT);
        return nf.format(hour) + " " + nf.format(minute);
    }

    public void logStatus(String statusMessage) {
        statusCount += 1;
        System.out.println("**************************** " + "\uD83D\uDC31" + " Step " + statusCount + " *****************************");
        System.out.println(statusMessage);
        System.out.println("********************************************************************");
    }

    public Map<String, String> keyValuedPairs(String pattern) {
        Map<String, String> keyValues = new LinkedHashMap<>();
        String[] pairs = pattern.split(";");
        List<String> components = new ArrayList<>();

        for (String pair : pairs) {
            components.addAll(Arrays.asList(pair.split(":")));
        }
        for (int i = 0; i < components.size(); i = i + 2) {
            keyValues.put(components.get(i), components.get(i + 1));
        }
        return keyValues;
    }

    public List<String> keyLabels(String pattern) {
        List<String> keylabels = new ArrayList<>();
        String[] pairs = pattern.split(",");
        for (String pair : pairs) {
            keylabels.addAll(Arrays.asList(pair.split(":")));
        }
        return keylabels;
    }

    public Map<String, String> keyValuedTablePairs(String pattern) {
        Map<String, String> keyValues = new LinkedHashMap<>();
        String[] pairs = pattern.split(";");
        List<String> components = new ArrayList<>();

        for (String pair : pairs) {
            components.addAll(Arrays.asList(pair.split(":")));
        }
        for (int i = 0; i < components.size(); i = i + 2) {
            keyValues.put(components.get(i), components.get(i + 1));
        }
        return keyValues;
    }

    public void takeScreenShots() {

    }

    public String gncInterestImport(String cellValue, String header, String query, int num) throws IOException {

//        FileInputStream fis = new FileInputStream(reportFilePath);
//        Workbook workbook = new XSSFWorkbook(fis);

//        Workbook workbook = tc.workbook;
        Sheet sheet = workbook.getSheet("Data");


        Cell cell;
        int col = 0;
        int i = 0;
        String value = "";
        Row headers;
        switch (query) {
            case "rowSize":
                value = String.valueOf(sheet.getPhysicalNumberOfRows());
                break;
            case "rowNum":
                headers = sheet.getRow(0);
                for (Cell collumnName : headers) {
                    if (collumnName.getStringCellValue().equals(header)) {
                        col = i;
                        break;
                    }
                    i++;
                }
                cell = sheet.getRow(num).getCell(col,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                value = cell.getStringCellValue();
                break;
            case "writeCell":
                Row row = sheet.getRow(num);
                headers = sheet.getRow(0);
                for (Cell collumnName : headers) {
                    if (collumnName.getStringCellValue().equals(header)){
                        col = i;
                        break;
                    }
                    i++;
                }
//                cell = sheet.getRow(num).getCell(col);
                cell = row.getCell(col);
                if(cell==null){
                    cell = row.createCell(i);
                }
                cell.setCellValue(cellValue);
                System.out.println(cell.getStringCellValue());
                workbook.setForceFormulaRecalculation(true);

                break;
            default:
                break;
        }




        //fis.close();

        FileOutputStream fos = new FileOutputStream(reportFilePath);
        workbook.write(fos);
//
//        fos.close();
//        workbook.close();


        return value;
    }
    public void excelDriver(String cellValue, String header, String query, int num, String sheetName) throws IOException {
//        String targetPath = reportFilePath;
//
//        FileInputStream fis = new FileInputStream(targetPath);
//        Workbook workbook = new XSSFWorkbook(fis);

//        Workbook workbook = tc.workbook;
        Sheet sheet = workbook.getSheet(sheetName);
        Cell cell = null;
        Row headers = sheet.getRow(0);;
        int col = 0;
        int i = 0;
        int rowIndex = 1;
        String value = "";
        boolean cellStatus = true;

        for (Cell collumnName : headers) {
            if (collumnName.getStringCellValue().equals(header)) {
                col = i;
                break;
            }
            i++;
        }
        while (cellStatus){
            Row row = sheet.getRow(rowIndex);
            //Row row = sheet.createRow(rowIndex);
            if(row==null && query.equals("new row")){
                row = sheet.createRow(rowIndex);
                cell = row.createCell(col);
                if(cell.getStringCellValue()==null|| cell.getStringCellValue().isEmpty()){
                    cell.setCellValue(cellValue);
                    cellStatus = false;
                }
            }else if(row!=null && !query.equals("new row")){
                cell = row.getCell(col);
                if (cell == null){
                    cell = row.createCell(col);
                }
                if(cell.getStringCellValue()==null|| cell.getStringCellValue().isEmpty()){
                    cell.setCellValue(cellValue);
                    cellStatus = false;
                }else{
                    rowIndex++;
                    continue;
                }
            }else if(row==null){
                row = sheet.createRow(rowIndex);
                cell = row.createCell(col);

                if(cell.getStringCellValue()==null|| cell.getStringCellValue().isEmpty()){
                    cell.setCellValue(cellValue);
                    cellStatus = false;
                }
            }
            //System.out.println(cell.getStringCellValue());
            //assert cell != null;

            rowIndex++;
            // cell = null;

        }
//        Row row = sheet.createRow(1);





//        switch (query) {
//            case "rowSize":
//                value = String.valueOf(sheet.getPhysicalNumberOfRows());
//                break;
//            case "rowNum":
//                headers = sheet.getRow(0);
//                for (Cell collumnName : headers) {
//                    if (collumnName.getStringCellValue().equals(header)) {
//                        col = i;
//                        break;
//                    }
//                    i++;
//                }
//                cell = sheet.getRow(num).getCell(col,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//                value = cell.getStringCellValue();
//                break;
//            case "writeCell":
//                boolean cellStatus = true;
//                Row row;
//                int rowIndex = 0;
//
//
//                headers = sheet.getRow(0);
//                for (Cell collumnName : headers) {
//                    if (collumnName.getStringCellValue().equals(header)){
//                        col = i;
//                        break;
//                    }
//                    i++;
//                }
//
//                while (cellStatus){
//
//                  row  = sheet.getRow(rowIndex);
//                    if (row == null) {
//                        row = sheet.createRow(rowIndex);
//                    }
//                  cell = row.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//                  value = cell.getStringCellValue();
//                  if(value==null){
//                      cellStatus=false;
//                      cell.setCellValue(cellValue);
//
//                  }
//                  rowIndex++;
//                }
//
//
//
////                cell = sheet.getRow(num).getCell(col);
////                cell = row.getCell(col);
////                if(cell==null){
////                    cell = row.createCell(i);
////                }
////                cell.setCellValue(cellValue);
////                System.out.println(cell.getStringCellValue());
////                workbook.setForceFormulaRecalculation(true);
//
//                break;
//            default:
//                break;
//        }



        workbook.setForceFormulaRecalculation(true);
        //fis.close();

        FileOutputStream fos = new FileOutputStream(reportFilePath);
        workbook.write(fos);
//
//        fos.close();
//        workbook.close();


        //return value;
    }

    public void gncInterestExport(int rowNum, String header, String cellValue) throws IOException {
        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Data");
        Row row = sheet.getRow(1);


        row.createCell(10).setCellValue(cellValue);
        int col, i = 0;

//        for (Cell collumnName : headers) {
//            if (collumnName.getStringCellValue().equals(header)) {
//                col = i;
//                break;
//            }
//        }
        FileOutputStream fileOut = new FileOutputStream(reportFilePath);
        workbook.write(fileOut);
        workbook.close();
        fileOut.close();

        System.out.println("Excel written successfully!");


    }

    public void colorPalette(String header) {

    }

    public String colorCodes(String value) {
        String code = "";
        value = value==null?"":value;
        code=value.contains("rgb")?"rgb":code;
        code=(value.contains("rgba")?"rgba":code);

        switch (code){
            case "rgb" :
                if(!value.isEmpty()){
                    value = value.substring(value.indexOf('('),value.indexOf(')')+1);
                }

                break;
            case "rgba":
                if(!value.isEmpty()){
                    int i = 0;
                    String rgba = "";
                    for(String s:value.substring(value.indexOf('(')+1,value.indexOf(')')).split(",")){

                        if(i<3) {
                            rgba = i==0?"("+rgba:rgba;
                            rgba = (i<2)?(rgba).concat(s+","):rgba.concat(s+")");
                        }else {
                            break;
                        }
                        i++;
                    }
                    value = rgba;
                }

                break;
            default:
                break;
        }


        return value;
    }



    public void importDropDownLabel(String label, String dropValues) throws IOException {


//        FileInputStream fis = new FileInputStream(reportFilePath);
//        Workbook workbook = new XSSFWorkbook(fis);
        //Workbook workbook = tc.workbook;
        Sheet sheet = workbook.getSheet("Drop Down Values");
        int rowNum = 1;
        while (true){
            Row row  = sheet.getRow(rowNum);


            if (row == null) {
                row = sheet.createRow(rowNum);

                row.createCell(0).setCellValue(label);
                row.createCell(1).setCellValue(dropValues);

                break;
            }
            Cell cell = row.getCell(0);

            // first cell blank
            if (cell == null || cell.getCellType() == CellType.BLANK ||
                    cell.getStringCellValue().trim().isEmpty()) {

                row.createCell(0).setCellValue(label);
                row.createCell(1).setCellValue(dropValues);

                break;
            }


            rowNum++;
        }
        workbook.setForceFormulaRecalculation(true);
        //fis.close();

        FileOutputStream fos = new FileOutputStream(reportFilePath);
//
        workbook.write(fos);
//
//        fos.close();
//        workbook.close();
    }

    public void importDropValues(String label, String dropValues) throws IOException {
        FileInputStream fis = new FileInputStream("test-output/Excel Reports/reportie.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet("Drop Down Values");

        for (int i = 0; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            if (row == null) {
                continue;
            }

            Cell firstCell = row.getCell(0);

            if (firstCell == null) {
                continue;
            }

            String cellValue = firstCell.toString();

            if (cellValue.equals(label)) {

                Cell resultCell = row.getCell(1);

                if (resultCell == null) {
                    resultCell = row.createCell(1);
                }

                resultCell.setCellValue(dropValues);

                break;
            }
        }
        fis.close();

        FileOutputStream fos = new FileOutputStream("test-output/Excel Reports/reportie.xlsx");

        workbook.write(fos);

        fos.close();
        workbook.close();
    }
    public String stringToTitleCase(String value){
        String valueTitle="";
        String[] values = value.toLowerCase().split("");
        for(int i = 0; i<values.length; i++){
            if(i==0){
                valueTitle = valueTitle.concat(values[i].toUpperCase());
            } else if (i>0 && values[i-1].equals(" ")) {
                valueTitle = valueTitle.concat(values[i].toUpperCase());
            }else{
                valueTitle = valueTitle.concat(values[i]);
            }

        }
        return valueTitle;
    }
}

//package utils;
//
//import com.ibm.icu.text.RuleBasedNumberFormat;
//import context.TestContextSetup;
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import hooks.Hooks;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.sql.Timestamp;
//import java.time.Duration;
//import java.time.Instant;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.*;
//
//public class GenericUtils {
//    public WebDriver driver;
//    public static int statusCount;
//    TestContextSetup tc;
//    String reportFilePath;
//    Workbook workbook;
//
//    public GenericUtils(WebDriver driver,String reportFilePath, Workbook workbook) {
//        this.driver = driver;
//        this.reportFilePath = reportFilePath;
//        this.workbook = workbook;
//    }
//
//    JavascriptExecutor js;
//    List<Map<String, String>> logintestData, arrangementTestData;
//
//    ///1
//    public void getWindows(String win) {
//        Set<String> allWindows = driver.getWindowHandles();
//        for (String child : allWindows) {
//            driver.switchTo().window(child);
//            if (driver.getTitle().contains(win)) {
//                System.out.println(driver.getTitle());
//                break;
//            }
//        }
//    }
//
//    ///2
//    public String getWindows(int index) {
//        String parentWindow = driver.getWindowHandle();
//        Set<String> allWindows = driver.getWindowHandles();
//        List<String> windows = new ArrayList<>(allWindows);
//        driver.switchTo().window(windows.get(index));
//        String childUrl = driver.getCurrentUrl();
//        for (String window : windows) {
//            if (!window.equals(parentWindow)) {
//                driver.switchTo().window(window);
//                driver.close();
//            }
//        }
//        driver.switchTo().window(parentWindow);
//        return childUrl;
//    }
//
//    ///3
//    public String getWindows() {
//        String parentWindow = driver.getWindowHandle();
//        Set<String> allWindows = driver.getWindowHandles();
//
//        String childUrl = "";
//        for (String window : driver.getWindowHandles()) {
//            if (!window.equals(parentWindow)) {
//                driver.switchTo().window(window);
//                if (Objects.requireNonNull(driver.getCurrentUrl()).contains("https")) {
//                    childUrl = driver.getCurrentUrl();
//                }
//                driver.close();
//            }
//        }
//        driver.switchTo().window(parentWindow);
//        return childUrl;
//    }
//
//    ///4
//    public SearchContext shadowLocator(WebElement root) {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        SearchContext shadowDom = (SearchContext) js.executeScript("return arguements[0].shadowRoot", root);
//        return shadowDom;
//    }
//
//    ///5
//    public String timeStamp() {
//        Timestamp instant = Timestamp.from(Instant.now());
//        return String.valueOf(instant).replaceAll("[^0-9]", "");
//    }
//
//
//    ///6
//    public void scroll(WebElement element) {
//        js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView();", element);
//    }
//
//    ///7
//    public Set<Integer> searchAndGetWebElement(String element, String text, Set<Integer> indexSet) {
//        Set<Integer> revisedSet = new LinkedHashSet<>();
//        for (int i : indexSet) {
//            String elementName = driver.findElement(By.xpath(element.concat("[" + i + "]"))).getText();
//            if (elementName.contains(text)) {
//                revisedSet.add(i);
//            }
//
//        }
//        Assert.assertTrue(revisedSet.size() > 0, "Components not found in searchAbdGetWebElement");
//        return revisedSet;
//    }
//
//    ///8
//    public Set<Integer> indexSetWrapper(String elements) {
//        int size = driver.findElements(By.xpath(elements)).size();
//        Set<Integer> indexSet = new LinkedHashSet<>();
//        for (int i = 1; i <= size; i++) {
//            indexSet.add(i);
//        }
//        return indexSet;
//    }
//
//    ///9
//    public Set<Integer> tableRowColumnIndex(String column, String columnValue, String row, String rowValue) throws InterruptedException {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30, 1));
//        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(column)));
//        synchronized (this) {
//            this.wait(500);
//        }
//        List<WebElement> columns = driver.findElements(By.xpath(column));
//
//        Set<Integer> indexSet = new LinkedHashSet<>();
//        for (WebElement columnHeader : columns) {
//            if (columnHeader.getText().contains(columnValue)) {
//                indexSet.add(columns.indexOf(columnHeader) + 1);
//                break;
//            }
//        }
//        Assert.assertTrue(indexSet.size() > 0, "Components not found in column header");
//        row = row.replaceAll("columnIndex", String.valueOf(indexSet.toArray(new Integer[0])[0]));
//        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(row)));
//        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(row)));
//        synchronized (this) {
//            this.wait(500);
//        }
//        List<WebElement> rows = driver.findElements(By.xpath(row));
//        for (WebElement rowHeader : rows) {
//            if (rowHeader.getText().contains(rowValue)) {
//                indexSet.add(rows.indexOf(rowHeader) + 1);
//                break;
//            }
//        }
//        Assert.assertTrue(indexSet.size() > 1, "Components not found in column header");
//
//        return indexSet;
//    }
//
//    ///10
//    public void textValidation(String expected, String element, String message) {
//        String actual = driver.findElement(By.xpath(element)).getText();
//        Assert.assertEquals(actual, expected, message);
//    }
//
//
//    ///11
//    public void textValidation(String expected, By element, String message) {
//        String actual = driver.findElement(element).getText();
//        Assert.assertEquals(actual, expected, message);
//    }
//
//    ///12
//    public String excelImportAction(String data, String columnHeader, String rowId) {
//        arrangementTestData = Hooks.excelArrangementData;
//        System.out.println(arrangementTestData.size());
//        data = (data.equals("<fetch")) ? arrangementTestData.get(Integer.parseInt(rowId) - 1).get(columnHeader) : data;
//        return data;
//    }
//
//    ///13
//    public String todayDate() {
//        LocalDate today = LocalDate.now();
//        return String.valueOf(today.getDayOfMonth());
//    }
//
//
//    ///14
//    public LocalTime presentTime() {
//        return LocalTime.now();
//    }
//
//
//    ///15for the given column name and row number, this will pick the element
//    public String pickCellValueFromTRtable(String columnName, String rowName) {
//        String cellValue = "";
//        return cellValue;
//    }
//
//    ///16
////    public String excelImport(String data, String columnHeader){
////        logintestData = Hooks.excelLoginData;
////        data = (data.equals("<fetch>"))?logintestData.get(0).get(columnHeader):data;
////        return data;
////    }
//
//
//    ///17
//    public void excelExport(String cellValue) throws IOException {
//        Workbook workbook = new XSSFWorkbook();
//        Sheet sheet = workbook.createSheet("Data");
//        Row row2 = sheet.createRow(1);
//        row2.createCell(0).setCellValue(1);
//        row2.createCell(1).setCellValue(cellValue);
//
//        FileOutputStream fileOut = new FileOutputStream("src/test/resources/result.xlsx");
//        workbook.write(fileOut);
//        workbook.close();
//        fileOut.close();
//
//        System.out.println("Excel written successfully!");
//    }
//
//
//    ///18
//    public String excelImport(String path, String sheetName, int row, int col) throws IOException {
//        FileInputStream fis = new FileInputStream("src/test/resources/result.xlsx");
//        Workbook wb = new XSSFWorkbook(fis);
//        Sheet sheet = wb.getSheet("Data");
//        Cell cell = sheet.getRow(1).getCell(1);
//
//        cell.setCellType(CellType.STRING);
//        String value = cell.getStringCellValue();
//        wb.close();
//        fis.close();
//
//        return value;
//    }
//
//    ///19
//    public String timeInWords() {
//        LocalTime time = LocalTime.now();
//        int hour = time.getHour();
//        int minute = time.getMinute();
//        RuleBasedNumberFormat nf = new RuleBasedNumberFormat(Locale.ENGLISH, RuleBasedNumberFormat.SPELLOUT);
//        return nf.format(hour) + " " + nf.format(minute);
//    }
//
//    ///20
//    public void logStatus(String statusMesage) {
//        statusCount += 1;
//        System.out.println("*****Step" + statusCount + "*********");
//        System.out.println(statusMesage);
//    }
//
//    ///21
//    public Map<String, String> keyValuedPairs(String pattern) {
//        Map<String, String> keyValues = new LinkedHashMap<>();
//        String[] pairs = pattern.split(";");
//        List<String> components = new ArrayList<>();
//
//        for (String pair : pairs) {
//            components.addAll(Arrays.asList(pair.split(":")));
//        }
//        for (int i = 0; i < components.size(); i = i + 2) {
//            keyValues.put(components.get(i), components.get(i + 1));
//        }
//        return keyValues;
//    }
//
//    ///22
//    public List<String> keyLabels(String pattern) {
//        List<String> keylabels = new ArrayList<>();
//        String[] pairs = pattern.split(",");
//        for (String pair : pairs) {
//            keylabels.addAll(Arrays.asList(pair.split(":")));
//        }
//        return keylabels;
//    }
//
//    ///23
//    public Map<String, String> keyValuedTablePairs(String pattern) {
//        Map<String, String> keyValues = new LinkedHashMap<>();
//        String[] pairs = pattern.split(";");
//        List<String> components = new ArrayList<>();
//        for (String pair : pairs) {
//            components.addAll(Arrays.asList(pair.split(":")));
//        }
//        for (int i = 0; i < components.size(); i = i + 2) {
//            keyValues.put(components.get(i), components.get(i + 1));
//        }
//
//        return keyValues;
//    }
//
//    ///24
//    public void takenScreenShots() {
//    }
//
//    ///25
//    public String gncInterestImport(String cellValue, String header, String query, int num) throws IOException {
////        FileInputStream fis = new FileInputStream("src/test/resources/fsf.xlsx");
////        Workbook workbook = new XSSFWorkbook(fis);
//        Sheet sheet = workbook.getSheet("Data");
//        Cell cell;
//        int col = 0;
//        int i = 0;
//        String value = "";
//        Row headers;
//
//        switch (query) {
//            case "rowSize":
//                value = String.valueOf(sheet.getPhysicalNumberOfRows());
//                break;
//            case "rowNum":
//                headers = sheet.getRow(0);
//                for (Cell columnName : headers) {
//                    if (columnName.getStringCellValue().equals(header)) {
//                        col = i;
//                        break;
//                    }
//                    i++;
//                }
//                cell = sheet.getRow(num).getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//                value = cell.getStringCellValue();
//                break;
//            case "writeCell":
//                Row row = sheet.getRow(num);
//                headers = sheet.getRow(0);
//                for (Cell collumnName : headers) {
//                    if (collumnName.getStringCellValue().equals(header)) {
//                        col = i;
//                        break;
//                    }
//                    i++;
//                }
//                cell = row.getCell(col);
//                if (cell == null) {
//                    cell = row.createCell(i);
//                }
//                cell.setCellValue(cellValue);
//                System.out.println(cell.getStringCellValue());
//                workbook.setForceFormulaRecalculation(true);
//                break;
//
//            default:
//                break;
//
//        }
////        fis.close();
//        FileOutputStream fos = new FileOutputStream(reportFilePath);
//        workbook.write(fos);
////        fos.close();
////        workbook.close();
//        return value;
//    }
//
//    ///26
//    public void excelDriver(String cellValue, String header, String query, int num, String sheetName) throws IOException {
//        FileInputStream fis = new FileInputStream("src/test/resources/fsf.xlsx");
//        Workbook workbook = new XSSFWorkbook(fis);
//        Sheet sheet = workbook.getSheet(sheetName);
//        Cell cell=null;
//        Row headers = sheet.getRow(0);
//        int col = 0;
//        int i = 0;
//        int rowIndex = 1;
//        String value = "";
//        boolean cellStatus = true;
//        for (Cell columnName : headers) {
//            if (columnName.getStringCellValue().equals(header)) {
//                col = i;
//                break;
//            }
//            i++;
//        }
//        while (cellStatus){
//            Row row = sheet.getRow(rowIndex);
//            if(row==null && query.equals("new row")){
//                row = sheet.createRow(rowIndex);
//                cell = row.createCell(col);
//                if(cell.getStringCellValue()==null||cell.getStringCellValue().isEmpty()){
//                    cell.setCellValue(cellValue);
//                    cellStatus=false;
//                }
//            }else if(row!=null && !query.equals("new row")){
//                cell = row.getCell(col);
//                if(cell==null){
//                    cell=row.createCell(col);
//                }
//                if(cell.getStringCellValue()==null||cell.getStringCellValue().isEmpty()){
//                    cell.setCellValue(cellValue);
//                    cellStatus=false;
//                }else {
//                    rowIndex++;
//                    continue;
//                }
//            } else if (row==null) {
//                row = sheet.createRow(rowIndex);
//                cell = row.createCell(col);
//                if(cell.getStringCellValue()==null||cell.getStringCellValue().isEmpty()){
//                    cell.setCellValue(cellValue);
//                    cellStatus=false;
//                }
//
//            }
//            rowIndex++;
//        }
//
//
//
//
//
//        fis.close();
//        FileOutputStream fos = new FileOutputStream("src/test/resources/interestRateCheck/df.xlsx");
//        workbook.write(fos);
//        fos.close();
//        workbook.close();
//
//    }
//
//    public void gncInterstExport(int rowNum, String header, String cellCalue) throws IOException{
//        Workbook workbook = new XSSFWorkbook();
//        Sheet sheet = workbook.createSheet("Data");
//        Row row = sheet.getRow(1);
//        row.createCell(10).setCellValue(cellCalue);
//        int col,i=0;
//        FileOutputStream fileOut = new FileOutputStream("src/test/resources/interestRateCheck/df.xlsx");
//        workbook.write(fileOut);
//
//        workbook.close();
//        fileOut.close();
//        System.out.println("Excel written successully");
//    }
//
//    public void collorPalette(String header){}
//    public String colorCodes(String value){
//
//        return value;
//    }
//
//    public void importDropDownLabel(String label, String dropValues) throws IOException {
//
//        Sheet sheet = workbook.getSheet("Drop Down Values");
//        int rowNum = 1;
//        while(true){
//            Row row = sheet.getRow(rowNum);
//            if(row==null){
//                row = sheet.createRow(rowNum);
//                row.createCell(0).setCellValue(label);
//                row.createCell(1).setCellValue(dropValues);
//                break;
//            }
//            Cell cell = row.getCell(0);
//            //first cell blanck
//            if(cell==null||cell.getCellType()==CellType.BLANK||cell.getStringCellValue().trim().isEmpty()){
//                row.createCell(0).setCellValue(label);
//                row.createCell(1).setCellValue(dropValues);
//                break;
//            }
//            rowNum++;
//        }
//        workbook.setForceFormulaRecalculation(true);
//        FileOutputStream fos = new FileOutputStream(reportFilePath);
//        workbook.write(fos);
//
//    }
//}
