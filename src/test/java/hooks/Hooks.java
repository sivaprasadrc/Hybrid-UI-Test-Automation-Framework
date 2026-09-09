package hooks;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import context.TestContextSetup;
import enums.WorkbookType;
import io.cucumber.java.*;
import managers.UtilityManager;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import managers.PageObjectManager;
import services.ReportService;
import services.ScreenshotService;
import utils.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;

public class Hooks {
    TestContextSetup tc;
    TestBase testBase = new TestBase();
    ReportService reportService = new ReportService();
    ScreenshotService screenshotService;
    Workbook workbook;
    Workbook templateWorkbook;
    LocalDateTime start;
    LocalDateTime stop;
    public static List<Map<String, String>> excelLoginData, excelArrangementData; // ✅ Store Excel data

    public Hooks(TestContextSetup tc) throws IOException {
        this.tc = tc;
    }



    @Before(order = 1,value = "not @ValidationStep")
    public void beforeArrangments() throws IOException {
        start = LocalDateTime.now();
        System.out.println("Always before");

        //Driver setup
        //driver going from base to tc
        tc.setDriver(testBase.WebDriverManager());
        tc.setPageObjectManager(new PageObjectManager(tc.getDriver()));

        tc.setReportService(reportService);
        String timeStampie = String.valueOf(Timestamp.from(Instant.now())).replaceAll("[^0-9]", "").substring(0, 12);
        workbook = reportService.initializeReport("reportie" + timeStampie + ".xlsx");
        tc.setScreennshotFolderPath(Paths.get("test-output/Screenshots","reportie"+timeStampie));
        Files.createDirectories(tc.getScreenshotFolderPath());


    }
    @Before(order = 2,value = "not @ValidationStep")
    public void loadTestData() throws IOException {
        templateWorkbook = reportService.getWorkbook(WorkbookType.TEMPLATE);
        tc.setTemplate(templateWorkbook);
        tc.setReportFilePath(reportService.filePath());
        tc.setTemplateFilePath(reportService.templatePath());
        tc.setWorkbook(workbook);
        tc.setUtilityManager(new UtilityManager(tc.getDriver(),tc.getReportFilePath(),tc.getWorkbook()));
        screenshotService = new ScreenshotService(tc.getDriver(),tc.getUtilityManager().getUtils());
        tc.setScreenshotService(screenshotService);



    }

    @Before(order = 1,value = "@ValidationStep")
    public void beforeArrangmentsForValidationStep() throws IOException {
        start = LocalDateTime.now();
        System.out.println("Always before");

        //Driver setup
        //driver going from base to tc
        tc.setDriver(testBase.WebDriverManager());
        tc.setPageObjectManager(new PageObjectManager(tc.getDriver()));
        tc.setReportService(reportService);
        reportService.initializeTemplate();
//        workbook = reportService.initializeReport("reportie" + String.valueOf(Timestamp.from(Instant.now())).replaceAll("[^0-9]", "").substring(0, 12) + ".xlsx");


    }
    @Before(order = 2,value = "@ValidationStep")
    public void loadTestDataForValidationStep() throws IOException {
        templateWorkbook = reportService.getWorkbook(WorkbookType.TEMPLATE);
        tc.setTemplate(templateWorkbook);
//        tc.setReportFilePath(reportService.filePath());
        tc.setTemplateFilePath(reportService.templatePath());
//        tc.setWorkbook(workbook);
        tc.setUtilityManager(new UtilityManager(tc.getDriver(),tc.getReportFilePath(),tc.getWorkbook()));
//      tc.setGenericUtils(tc.getUtilityManager().getUtils());



        //tc.utilityManager = new UtilityManager(tc.driver,tc.reportFilePath);
//        excelLoginData = ExcelReader.readExcelData("LoginData"); // ✅ Read from Excel sheet "LoginData"
//        excelArrangementData = ExcelReader.readExcelData("ArrangementData");


    }



//    @Before(order = 3)
//    public void beforeScenario(Scenario scenario) throws IOException {
//        if (extent == null) {
//            extent = new ExtentReports();
//            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentSpark.html");
//            extent.attachReporter(spark);
//        }
//        scenarioTest = extent.createTest(scenario.getName());
//        //gu = pageObjectManager.getUtils();
//        //gu.loadReport();
//    }





//    @After(order = 1,value = "not @ValidationStep")
//    public void afterScenario(Scenario scenario) {
//        if (scenario.isFailed()) {
//            scenarioTest.log(Status.FAIL, "Scenario failed: " + scenario.getName());
//        } else {
//            scenarioTest.log(Status.PASS, "Scenario passed: " + scenario.getName());
//        }
//        extent.flush();
//    }

    @AfterStep
    public void takeScreenshots(Scenario scenario) throws IOException {
        WebDriver driver = tc.getDriver();
        if(scenario.isFailed()){
            File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(sourcePath, new File("headless_debug.png"));
            byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContent,"image/png", "image");
        }
    }

    @After(order = 2,value = "not @ValidationStep")
    public void afterArrangments() throws InterruptedException, IOException {
        Map<String,String> metric = new HashMap<>();
        stop = LocalDateTime.now();
        System.out.println(Duration.between(start, stop).toSeconds());
        reportService.previousFilePath();
        reportService.initializeTemplate();
        reportService.addValueInExcel(tc.getTemplate(),tc.getTemplateFilePath(),"Report Logs","Execution Time in s",1,String.valueOf(Duration.between(start,stop).toSeconds()));

        reportService.finalizeReport(tc.getWorkbook(),tc.getReportFilePath());
        if(tc.getWorkbook()!=null){
            System.out.println("Metric Values");
            double pass1 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Pass %",1));
            double pass2 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Pass %",2));
            double pass3 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Pass %",3));
            double pass4 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Pass %",4));
            double cover1 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Test Coverage %",1));
            double cover2 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Test Coverage %",2));
            double cover3 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Test Coverage %",3));
            double cover4 = Math.round((Double) reportService.ReadValueInExcel(tc.getWorkbook(),tc.getReportFilePath(),"Metric","Test Coverage %",4));
            metric.put("InterestRate Check",pass1+" | "+cover1);
            metric.put("URL Check",pass2+" | "+cover2);
            metric.put("FeaturesStatus",pass3+" | "+cover3);
            metric.put("DropDowns Check",pass4+" | "+cover4);
        }
        System.out.println("Metric Values "+metric);
        for(Map.Entry<String,String> entry : metric.entrySet()){
            String key =entry.getKey();
            String value = entry.getValue();
            reportService.addValueInExcel(tc.getTemplate(),tc.getTemplateFilePath(),"Report Logs",key,1,value);
        }
        reportService.finalizeReport(tc.getTemplate(),tc.getTemplateFilePath());

    }

    @After(order = 2,value = "@ValidationStep")
    public void afterArrangmentsForValidationStep() throws InterruptedException, IOException {
//        reportService.finalizeReport(tc.getWorkbook(),tc.getReportFilePath());
//        reportService.finalizeReport(tc.getTemplate(),tc.getTemplateFilePath());
        stop = LocalDateTime.now();
        System.out.println(Duration.between(start, stop).toSeconds());;
    }
}



//package hooks;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import context.TestContextSetup;
//import enums.WorkbookType;
//import io.cucumber.java.*;
//import managers.UtilityManager;
//import org.apache.commons.io.FileUtils;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import managers.PageObjectManager;
//import services.ReportService;
//import utils.*;
//
//import java.io.File;
//import java.io.IOException;
//import java.sql.Timestamp;
//import java.time.Duration;
//import java.time.Instant;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//
//
//
//
//
//
//
//
//
//public class Hooks {
//    TestContextSetup tc;
//    TestBase testBase = new TestBase();
//    ReportService reportService = new ReportService();
//    Workbook workbook;
//    LocalDateTime start;
//    LocalDateTime stop;
//    private static ExtentReports extent;
//    private static ExtentTest scenarioTest;
//    Workbook templateWorkbook;
//
//
//    public static List<Map<String,String>> excelLoginData, excelArrangementData; //Stores Excel Test Data
//
//    public Hooks(TestContextSetup tc){
//        this.tc = tc;
//    }
//
//
//
//    @Before(order = 1, value="not @ValidationStep")
//    public void beforeArrangements() throws IOException {
//        start = LocalDateTime.now();
//        System.out.println("Always Before");
//
//        //Driver setup
//        //driver going from base to tc
//        tc.setDriver(testBase.WebDriverManager());
//        tc.setPageObjectManager(new PageObjectManager(tc.getDriver()));
//        tc.setReportService(reportService);
//        workbook = reportService.initializeReport("reportie"+String.valueOf(Timestamp.from(Instant.now())).replaceAll("[^0-9]","").substring(0,12)+".xlsx");
//
//
//
//    }
//    @Before(order=2, value="not @ValidationStep")
//    public void loadTestData() throws IOException {
//        templateWorkbook = reportService.getWorkbook(WorkbookType.TEMPLATE);
//        tc.setTemplate(templateWorkbook);
//        tc.setReportFilePath(reportService.filePath());
//       tc.setTemplateFilePath(reportService.templatePath());
//        tc.setWorkbook(workbook);
//        tc.setUtilityManager(new UtilityManager(tc.getDriver(),tc.getReportFilePath(),tc.getWorkbook()));
//        excelLoginData = ExcelReader.readExcelData("LoginData");
//        excelArrangementData = ExcelReader.readExcelData("ArrangementData");
//    }
//
//    @Before(order = 1, value="@ValidationStep")
//    public void beforeArrangementsForValidationStep() throws IOException {
//        start = LocalDateTime.now();
//        System.out.println("Always Before");
//
//        //Driver setup
//        //driver going from base to tc
//        tc.setDriver(testBase.WebDriverManager());
//        tc.setPageObjectManager(new PageObjectManager(tc.getDriver()));
//        tc.setReportService(reportService);
////        workbook = reportService.initializeReport("reportie"+String.valueOf(Timestamp.from(Instant.now())).replaceAll("[^0-9]","").substring(0,12)+".xlsx");
//
//
//
//    }
//    @Before(order=2, value="@ValidationStep")
//    public void loadTestDataForValidationStep() throws IOException {
//        templateWorkbook = reportService.getWorkbook(WorkbookType.TEMPLATE);
//        tc.setTemplate(templateWorkbook);
////        tc.setReportFilePath(reportService.filePath());
//        tc.setTemplateFilePath(reportService.templatePath());
////        tc.setWorkbook(workbook);
//        tc.setUtilityManager(new UtilityManager(tc.getDriver(),tc.getReportFilePath(),tc.getWorkbook()));
//        excelLoginData = ExcelReader.readExcelData("LoginData");
//        excelArrangementData = ExcelReader.readExcelData("ArrangementData");
//    }
//
//    @Before(order=3)
//    public void beforeScenario(Scenario scenario) throws IOException {
//        if(extent==null){
//            extent=new ExtentReports();
//            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentSpark.html");
//            extent.attachReporter(spark);
//        }
//        scenarioTest = extent.createTest(scenario.getName());
//        //gu = pageOjectManager.getUtils();
//        //gu.loadReport();
//    }
//
//
//
//
//
//    @After(order=1)
//    public void afterScenario(Scenario scenario){
//        if(scenario.isFailed()){
//            scenarioTest.log(Status.FAIL,"Scenario failed"+scenario.getName());
//        }else{
//            scenarioTest.log(Status.PASS,"Scenario failed"+scenario.getName());
//        }
//        extent.flush();
//    }
//
//    @AfterStep
//    public  void takeScreenshots(Scenario scenario) throws IOException{
//        WebDriver driver = tc.getDriver();
//        if(scenario.isFailed()){
//            File sourcePath =  ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//            FileUtils.copyFile(sourcePath,new File("headless_debug.png"));
//            byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
//            scenario.attach(fileContent,"image/png","image");
//        }
//    }
//
//    @After(order=2,value = "not @ValidationStep")
//    public void afterArrangements() throws InterruptedException, IOException {
////        Thread.sleep(5000);
//        //tc.driver(close);
//        reportService.finalizeReport(tc.getWorkbook(),tc.getReportFilePath());
//        reportService.finalizeReport(tc.getTemplate(),tc.getTemplateFilePath());
//        stop = LocalDateTime.now();
//        System.out.println(Duration.between(start,stop).toSeconds());
//
//    }
//    @After(order=2, value = "@ValidationStep")
//    public void afterArrangementsForValidationStep() throws InterruptedException, IOException {
////        Thread.sleep(5000);
//        //tc.driver(close);
////        reportService.finalizeReport(tc.getWorkbook(),tc.getReportFilePath());
//        stop = LocalDateTime.now();
//        System.out.println(Duration.between(start,stop).toSeconds());
//
//    }
//}
