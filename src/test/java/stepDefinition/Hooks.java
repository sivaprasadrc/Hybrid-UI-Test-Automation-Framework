package stepDefinition;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;
import utils.ExcelReader;
import utils.GenericUtils;
import utils.TestBase;
import utils.TestContextSetup;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;









public class Hooks {
    TestContextSetup tc;
    TestBase testBase;
    private static ExtentReports extent;
    private static ExtentTest scenarioTest;

    GenericUtils gu;
    PageObjectManager pageObjectManager;
    public static List<Map<String,String>> excelLoginData, excelArrangementData; //Stores Excel Test Data

    public Hooks(TestContextSetup tc){
        this.tc = tc;
    }




    @Before(order = 1)
    public void beforeArrangements() throws IOException {
        System.out.println("Always Before");
        testBase = new TestBase();
        tc.driver= testBase.WebDriverManager(); //Life getting from Test Base
        String targetPath = "test-output/Excel Report/reportie.xlsx";
        String sourcePath = "src/test/resources/interestRateCheck/xxx.xlsx";
        Files.copy(Paths.get(sourcePath),Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
    }
    @Before(order=2)
    public void loadTestData() throws IOException {
        excelLoginData = ExcelReader.readExcelData("LoginData");
        excelArrangementData = ExcelReader.readExcelData("ArrangementData");
    }


    @Before(order=3)
    public void beforeScenario(Scenario scenario) throws IOException {
        if(extent==null){
            extent=new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentSpark.html");
            extent.attachReporter(spark);
        }
        scenarioTest = extent.createTest(scenario.getName());
        //gu = pageOjectManager.getUtils();
        //gu.loadReport();
    }





    @After(order=1)
    public void afterScenario(Scenario scenario){
        if(scenario.isFailed()){
            scenarioTest.log(Status.FAIL,"Scenario failed"+scenario.getName());
        }else{
            scenarioTest.log(Status.PASS,"Scenario failed"+scenario.getName());
        }
        extent.flush();
    }

    @AfterStep
    public  void takeScreenshots(Scenario scenario) throws IOException{
        WebDriver driver = tc.driver;
        if(scenario.isFailed()){
            File sourcePath =  ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(sourcePath,new File("headless_debug.png"));
            byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContent,"image/png","image");
        }
    }

    @After(order=2)
    public void afterArrangements() throws InterruptedException{
        Thread.sleep(5000);
        //tc.driver(close);
    }
}
