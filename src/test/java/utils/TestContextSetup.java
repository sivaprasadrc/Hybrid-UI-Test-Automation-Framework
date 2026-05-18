package utils;

import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.page.Page;
import pageObjects.PageObjectManager;

public class TestContextSetup {
    private WebDriver driver;
    private PageObjectManager pageObjectManager;
    private GenericUtils genericUtils;
    private String reportFilePath;
    private UtilityManager utilityManager;
    private Workbook workbook;


    public WebDriver getDriver(){
        return driver;
    }
    public void setDriver(WebDriver driver){
        this.driver = driver;
    }

    public PageObjectManager getPageObjectManager(){
        return pageObjectManager;
    }
    public void setPageObjectManager(PageObjectManager pageObjectManager){
        this.pageObjectManager = pageObjectManager;
    }
    public GenericUtils getGenericUtils(){
        return genericUtils;
    }
    public void setGenericUtils(GenericUtils genericUtils){
        this.genericUtils = genericUtils;
    }

    public String getReportFilePath(){
        return reportFilePath;
    }
    public void setReportFilePath(String reportFilePath){
        this.reportFilePath = reportFilePath;
    }
    public UtilityManager getUtilityManager(){
        return utilityManager;
    }
    public void setUtilityManager(UtilityManager utilityManager){
        this.utilityManager = utilityManager;
    }
    public Workbook getWorkbook(){
        return workbook;
    }
    public void setWorkbook(Workbook workbook){
        this.workbook = workbook;
    }

}
