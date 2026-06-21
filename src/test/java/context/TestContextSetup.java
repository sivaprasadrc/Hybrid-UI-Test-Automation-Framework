package context;

import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.WebDriver;
import managers.PageObjectManager;
import utils.GenericUtils;
import services.ReportService;
import managers.UtilityManager;

public class TestContextSetup {
    private WebDriver driver;
    private PageObjectManager pageObjectManager;
    private GenericUtils genericUtils;
    private String reportFilePath;
    private String templateFilePath;
    private UtilityManager utilityManager;
    private Workbook workbook;
    private ReportService reportService;
    private Workbook template;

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

    public String getTemplateFilePath(){return templateFilePath;}
    public void setTemplateFilePath(String templateFilePath){this.templateFilePath=templateFilePath;}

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
    public ReportService getReportService(){
        return reportService;
    }
    public void setReportService(ReportService reportService){
        this.reportService = reportService;
    }
    public Workbook getTemplate(){return template;}
    public void setTemplate(Workbook template){this.template=template;}

}
