package services;

import enums.WorkbookType;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import testData.TestDataContext;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//SIMPLE RULE 1 workbook object = 1 xlsx file
// who opened resource
//who owns resource
//who saves
//who closes
public class ReportService {
    String reportName;
    String previousReportName;
    String sourcePath = "src/test/resources/interestRateCheck/ReportieTemplate.xlsx";
    Workbook templateWorkbook;
    String filePath;
    String previousFilePath;
    Workbook currentWorkbook;
    Workbook previousWorkbook;


    public ReportService() throws IOException {

    }

    public void initializeTemplate() throws IOException {
        if (templateWorkbook == null) {
            this.templateWorkbook = openWorkbook(sourcePath);
        }
    }

    public Workbook initializeReport(String reportName) throws IOException {
        this.reportName = reportName;
        filePath = "test-output/Excel Reports/" + reportName;
        if (templateWorkbook == null) {
            this.templateWorkbook = openWorkbook(sourcePath);
        }

        copyTemplate(sourcePath, filePath);
        updateReportLogs(templateWorkbook, reportName);

        return currentWorkbook;//Hooked Very Important
    }

    public String filePath() {//Hooked, very Important
        return "test-output/Excel Reports/" + reportName;
    }

    public String templatePath() {//Hooked, very Important
        return sourcePath;
    }

    public void copyTemplate(String sourcePath, String targetPath) throws IOException {
        Files.copy(Paths.get(sourcePath), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
        this.currentWorkbook = openWorkbook(targetPath);
        int index = currentWorkbook.getSheetIndex("Report Logs");

        if (index != -1) {
            currentWorkbook.removeSheetAt(index);
        }
        //saveWorkbook(currentWorkbook,targetPath);
    }

    public void updateReportLogs(Workbook workbook, String reportName) throws IOException {
        //Excel modification
        Sheet sheet = workbook.getSheet("Report Logs");
        Row secondRow = sheet.getRow(1);
        try {
            Cell cell = secondRow.getCell(3);
            this.previousReportName = cell.getStringCellValue();
            this.previousFilePath = previousFilePath();
            this.previousWorkbook = openWorkbook(previousFilePath);
        } catch (Exception e) {
            System.out.println("Previous report not available");
        }


        sheet.shiftRows(1, sheet.getLastRowNum(), 1);
        secondRow = sheet.createRow(1);

        //Sheet manipulation
        Map<String, String> excelLogs = new LinkedHashMap<>();
        excelLogs.put("Sno", "1");
        excelLogs.put("Date", String.valueOf(LocalDate.now()));
        excelLogs.put("Time", LocalTime.now().toString().substring(0, 8));
        excelLogs.put("Report Name", reportName);
        Row headerRow = sheet.getRow(0);
        for (Cell headerCell : headerRow) {
            String columnName = headerCell.getStringCellValue();
            if (excelLogs.containsKey(columnName)) {
                int columnIndex = headerCell.getColumnIndex();

                secondRow.createCell(columnIndex)
                        .setCellValue(excelLogs.get(columnName));
            }
        }
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) {
                row = sheet.createRow(i);
            }
            Cell snoCell = row.getCell(0);
            if (snoCell == null) {
                snoCell = row.createCell(0);
            }
            snoCell.setCellValue(i);
        }
        saveWorkbook(workbook, sourcePath);
    }

    public int columnHeaderPick(String columnName, String sheetName, Workbook workbook) {
        Sheet sheet = workbook.getSheet(sheetName);

        int col = 0;
        Row rowHeader = sheet.getRow(0);

        for (int i = 0; i < rowHeader.getLastCellNum(); i++) {
            if (rowHeader.getCell(i).getStringCellValue().equals(columnName)) {
                col = i;

                break;
            }


        }
        return col;
    }

    public void copyColumn(String sheetName, String columnName) throws IOException {
        List<String> list = new ArrayList<>();
        int col = columnHeaderPick(columnName, sheetName, previousWorkbook);
        list = columnContent(col, sheetName);
        System.out.println("Here is the list");
        System.out.println(list);
        Sheet sheet = currentWorkbook.getSheet(sheetName);
        int rowSize = sheet.getLastRowNum();
        for (int j = 0; j <= rowSize; j++) {
            Row row = sheet.getRow(j);
            if (row == null) {
                row = sheet.createRow(j);
            }
            Cell cell = row.getCell(col);
            if (cell == null) {
                cell = row.createCell(col);
            }
            if (list.get(j) == null) {
                cell.setCellValue("");
            } else {
                cell.setCellValue(list.get(j));
            }
            if (j >= list.size()) {
                break;
            }
        }
        saveWorkbook(currentWorkbook, filePath());
        closeWorkbook(previousWorkbook);


    }

    public List<String> columnContent(int col, String sheetName) throws IOException {
        List<String> list = new ArrayList<>();
        Sheet sheet = previousWorkbook.getSheet(sheetName);
        int lastRowIndex = sheet.getLastRowNum();
        for (int i = 0; i <= lastRowIndex; i++) {
            try {
                list.add((sheet.getRow(i).getCell(col).getStringCellValue()));
            } catch (NullPointerException e) {
                list.add(null);
            }
        }
        return list;
    }
    public List<String> columnContent(int col, String sheetName, Workbook workbook) throws IOException {
        List<String> list = new ArrayList<>();
        Sheet sheet = workbook.getSheet(sheetName);
        int lastRowIndex = sheet.getLastRowNum();
        for (int i = 0; i <= lastRowIndex; i++) {
            try {
                if(sheet.getRow(i).getCell(col).getCellType()==CellType.STRING){
                    list.add((sheet.getRow(i).getCell(col).getStringCellValue()));
                } else if (sheet.getRow(i).getCell(col).getCellType()==CellType.NUMERIC) {
                    list.add(String.valueOf(sheet.getRow(i).getCell(col).getNumericCellValue()));
                }

            } catch (NullPointerException e) {
                list.add(null);
            }
        }
        return list;
    }

    public String previousFilePath() {
        return "test-output/Excel Reports/" + previousReportName;
    }

    public Workbook openWorkbook(String path) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        return new XSSFWorkbook(fis);
    }

    public void saveWorkbook(Workbook workbook, String path) throws IOException {

        try (FileOutputStream fos = new FileOutputStream(path)) {
            workbook.write(fos);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public void closeWorkbook(Workbook workbook) throws IOException {
        if (workbook != null) {
            workbook.close();
        }
    }

    public void finalizeReport(Workbook workbook, String path) throws IOException {
        saveWorkbook(workbook, path);
        closeWorkbook(workbook);
    }

    public Workbook getWorkbook(WorkbookType workbookType) {
        switch (workbookType) {
            case TEMPLATE:
                return templateWorkbook;

            case CURRENT_REPORT:
                return currentWorkbook;
            default:
                throw new IllegalArgumentException(
                        "Unknown workbook type: " + workbookType);
        }
    }

    public void addValueInExcel(Workbook workbook, String workbookFilePath, String sheetName, String columnName, int rowIndex, String value) throws IOException {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowIndex);
        int columnIndex = columnHeaderPick(columnName, sheetName, workbook);
        Cell cell = row.getCell(columnIndex);
        if (cell == null) {
            cell = row.createCell(columnIndex);
        }
        cell.setCellValue(value);
        saveWorkbook(workbook, workbookFilePath);
    }

    public Serializable ReadValueInExcel(Workbook workbook, String workbookFilePath, String sheetName, String columnName, int rowIndex) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowIndex);
        int columnIndex = columnHeaderPick(columnName, sheetName, workbook);
        Cell cell = row.getCell(columnIndex);
        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return cell.getNumericCellValue();
            case FORMULA:
                CellValue value = evaluator.evaluate(cell);
                if (value.getCellType() == CellType.NUMERIC) {
                    return value.getNumberValue();
                }
                if (value.getCellType() == CellType.STRING) {
                    return value.getStringValue();
                }
            default:
                return "";
        }
    }

    public void readTestData(String sheetName, String columnHeader) throws IOException {
        initializeTemplate();
        System.out.println("column number - "+columnHeaderPick("Fields",sheetName,templateWorkbook));
        keyColumnValueRowColumn(columnHeaderPick("Fields",sheetName,templateWorkbook),columnHeaderPick(columnHeader,sheetName,templateWorkbook),sheetName);
        addValueInExcel(templateWorkbook,sourcePath,"Report Logs", "Scenario",1,sheetName);
        addValueInExcel(templateWorkbook,sourcePath,"Report Logs", "Testcase",1,columnHeader);
        addValueInExcel(currentWorkbook,filePath(),"Metric", "Scenario",1,sheetName);
        addValueInExcel(currentWorkbook,filePath(),"Metric", "Testcase",1,columnHeader);
    }

    private void keyColumnValueRowColumn(int k, int v, String sheetName) throws IOException {
        List<String> keyList = new ArrayList<>();
        List<String> valueList = new ArrayList<>();
        keyList = columnContent(k,sheetName,templateWorkbook);
        valueList = columnContent(v,sheetName,templateWorkbook);
        for(int i = 0; i<keyList.size();i++){
            TestDataContext.put(keyList.get(i),valueList.get(i));
        }

    }
}


//getLastRowNum() returns the index of the last row that exists in the sheet, not the count of rows.


//package services;
//
//import enums.WorkbookType;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.LinkedHashMap;
//import java.util.List;
//import java.util.Map;
//
/// /SIMPLE RULE 1 workbook object = 1 xlsx file
/// /who opened resource
/// /who owns resource
/// /who saves
/// /who closes
//public class ReportService {
//    String reportName;
//    String previousReportName;
//    String sourcePath = "src/test/resources/interestRateCheck/ReportieTemplate.xlsx";
//    Workbook templateWorkbook;
//    String filePath;
//    String previousFilePath;
//    Workbook currentWorkbook;
//    Workbook previousWorkbook;
//
//
//    public ReportService(){
//
//    }
//    public void initializeTemplate() throws IOException {
//        if(templateWorkbook==null){
//            this.templateWorkbook=openWorkbook(sourcePath);
//        }
//    }
//    public Workbook initializeReport(String reportName) throws IOException {
//        this.reportName = reportName;
//        filePath = "test-output/Excel Report/"+reportName;
//        if(templateWorkbook==null){
//            this.templateWorkbook = openWorkbook(sourcePath);
//        }
//
//        copyTemplate(sourcePath,filePath);
//        updateReportLogs(templateWorkbook,reportName);
//        //closeWorkbook(templateWorkbook);
//        return currentWorkbook;//Hooke Very Important
//    }
//
//    public String filePath() {
//        return "test-output/Excel Report/"+reportName;
//    }
//    public String templatePath(){
//        return sourcePath;
//    }
//
//    public void copyTemplate(String sourcePath, String targetPath) throws IOException {
//        Files.copy(Paths.get(sourcePath), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
//        this.currentWorkbook = openWorkbook(targetPath);
//        int index = currentWorkbook.getSheetIndex("Report Logs");
//
//        if(index!=-1){
//            currentWorkbook.removeSheetAt(index);
//        }
//
//    }
//
//    public void updateReportLogs(Workbook workbook, String reportName) throws IOException {
//        //Excel modification
//        Sheet sheet = workbook.getSheet("Report Logs");
//        Row secondRow = sheet.getRow(1);
//        try{
//            Cell cell = secondRow.getCell(3);
//            this.previousReportName = cell.getStringCellValue();
//            this.previousFilePath = previousFilePath();
//            this.previousWorkbook = openWorkbook(previousFilePath);
//        }catch (Exception e){
//            System.out.println("Previous report not available");
//        }
//
//
//        sheet.shiftRows(1,sheet.getLastRowNum(),1);
//        secondRow=sheet.createRow(1);
//
//        //Sheet manipulation
//        Map<String,String> excelLogs = new LinkedHashMap<>();
//        excelLogs.put("Sno","1");
//        excelLogs.put("Date",String.valueOf(LocalDate.now()));
//        excelLogs.put("Time", LocalTime.now().toString().substring(0,8));
//        excelLogs.put("Report Name",reportName);
//        Row headerRow = sheet.getRow(0);
//        for(Cell headerCell:headerRow){
//            String columnName = headerCell.getStringCellValue();
//            if(excelLogs.containsKey(columnName)){
//                int columnIndex = headerCell.getColumnIndex();
//
//                secondRow.createCell(columnIndex).setCellValue(excelLogs.get(columnName));
//
//            }
//        }
//        for(int i=1;i<=sheet.getLastRowNum();i++){
//            Row row = sheet.getRow(i);
//            if(row==null){
//                row=sheet.createRow(i);
//            }
//            Cell snoCell = row.getCell(0);
//            if(snoCell==null){
//                snoCell=row.createCell(0);
//            }
//            snoCell.setCellValue(i);
//        }
//        saveWorkbook(workbook,sourcePath);
//    }
//    public int columnHeaderPick(String columnName, String sheetName, Workbook workbook){
//        Sheet sheet = workbook.getSheet(sheetName);
//
//        int col = 0;
//        Row rowHeader = sheet.getRow(0);
//
//        for(int i=0;i<rowHeader.getLastCellNum();i++){
//            if(rowHeader.getCell(i).getStringCellValue().equals(columnName)){
//                col=i;
//
//                break;
//            }
//
//
//        }
//        return col;
//    }
//    public void copyColumn(String sheetName, String columnName) throws IOException {
//        List<String> list = new ArrayList<>();
//        int col = columnHeaderPick(columnName,sheetName,previousWorkbook);
//        list = columnContent(col,sheetName);
//        System.out.println("Here is the list");
//        System.out.println(list);
//        Sheet sheet = currentWorkbook.getSheet(sheetName);
//        int rowSize = sheet.getLastRowNum();
//        for(int j = 0; j<=rowSize;j++){
//            Row row = sheet.getRow(j);
//            if(row==null){
//                row = sheet.createRow(j);
//            }
//            Cell cell = row.getCell(col);
//            if(cell==null){
//                cell = row.createCell(col);
//            }
//            if(list.get(j)==null){
//                cell.setCellValue("");
//            }else {
//                cell.setCellValue(list.get(j));
//            }
//            if(j>=list.size()){
//                break;
//            }
//        }
//        saveWorkbook(currentWorkbook,filePath());
//        closeWorkbook(previousWorkbook);
//
//
//    }
//
//    public List<String> columnContent(int col, String sheetName) {
//        List<String> list = new ArrayList<>();
//        Sheet sheet = previousWorkbook.getSheet(sheetName);
//        int lastRowIndex = sheet.getLastRowNum();
//        for(int i = 0; i<=lastRowIndex; i++){
//            try{
//                list.add(sheet.getRow(i).getCell(col).getStringCellValue());
//            }catch (NullPointerException e){
//                list.add(null);
//            }
//        }
//        return list;
//    }
//
//    public String previousFilePath() {
//        return "test-output/Excel Report/"+previousReportName;
//    }
//
//    public Workbook openWorkbook(String path) throws IOException {
//        FileInputStream fis = new FileInputStream(path);
//        return new XSSFWorkbook(fis);
//    }
//
//    public void saveWorkbook(Workbook workbook, String path) throws IOException {
//
//        try(FileOutputStream fos = new FileOutputStream(path)){
//            workbook.write(fos);
//        }catch (IOException e){
//            throw new RuntimeException(e);
//        }
//
//    }
//
//    public void closeWorkbook(Workbook workbook) throws IOException {
//        if(workbook!=null){
//            workbook.close();
//        }
//    }
//
//
//
//    public void finalizeReport(Workbook workbook, String path) throws IOException {
//        saveWorkbook(workbook,path);
//        closeWorkbook(workbook);
//    }
//
//    public Workbook getWorkbook(WorkbookType workbookType) {
//        switch (workbookType){
//            case TEMPLATE:
//                return templateWorkbook;
//            case CURRENT_REPORT:
//                return currentWorkbook;
//            default:
//                throw new IllegalArgumentException(
//                        "Unknown workbook type "+workbookType
//                );
//        }
//
//    }
//
//    public void addValueInExcel(Workbook workbook,String workbookFilePath, String sheetName, String columnName, int rowIndex, String value) throws IOException {
//        Sheet sheet = workbook.getSheet(sheetName);
//        Row row = sheet.getRow(rowIndex);
//        int columnIndex = columnHeaderPick(columnName,sheetName,workbook);
//        Cell cell = row.getCell(columnIndex);
//        if(cell==null){
//            cell=row.createCell(columnIndex);
//        }
//        cell.setCellValue(value);
//        saveWorkbook(workbook,workbookFilePath);
//    }
//
//    public String ReadValueInExcel(Workbook workbook,String workbookFilePath, String sheetName, String columnName, int rowIndex){
//        Sheet sheet = workbook.getSheet(sheetName);
//        Row row = sheet.getRow(rowIndex);
//        int columnIndex = columnHeaderPick(columnName,sheetName,workbook);
//        Cell cell = row.getCell(columnIndex);
//
//
//        return cell.getStringCellValue();
//    }
//
//
//}
