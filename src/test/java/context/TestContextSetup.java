package context;

import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebDriver;
import managers.PageObjectManager;
import services.ScreenshotService;
import utils.GenericUtils;
import services.ReportService;
import managers.UtilityManager;

import java.nio.file.Path;

public class TestContextSetup {
    private WebDriver driver;
    private PageObjectManager pageObjectManager;
    private GenericUtils genericUtils;
    private String reportFilePath;
    private String templateFilePath;
    private UtilityManager utilityManager;
    private Workbook workbook;
    private ReportService reportService;
    private ScreenshotService screenshotService;
    private Workbook template;
    private Path screenshotFolderPath;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public PageObjectManager getPageObjectManager() {
        return pageObjectManager;
    }

    public void setPageObjectManager(PageObjectManager pageObjectManager) {
        this.pageObjectManager = pageObjectManager;
    }

    public GenericUtils getGenericUtils() {
        return genericUtils;
    }

    public void setGenericUtils(GenericUtils genericUtils) {
        this.genericUtils = genericUtils;
    }

    public String getTemplateFilePath() {
        return templateFilePath;
    }

    public void setTemplateFilePath(String templateFilePath) {
        this.templateFilePath = templateFilePath;
    }

    public String getReportFilePath() {
        return reportFilePath;
    }

    public void setReportFilePath(String reportFilePath) {
        this.reportFilePath = reportFilePath;
    }

    public UtilityManager getUtilityManager() {
        return utilityManager;
    }

    public void setUtilityManager(UtilityManager utilityManager) {
        this.utilityManager = utilityManager;
    }

    public Workbook getWorkbook() {
        return workbook;
    }

    public void setWorkbook(Workbook workbook) {
        this.workbook = workbook;
    }

    public ReportService getReportService() {
        return reportService;
    }

    public void setReportService(ReportService reportService) {
        this.reportService = reportService;
    }

    public Workbook getTemplate() {
        return template;
    }

    public void setTemplate(Workbook template) {
        this.template = template;
    }

    public ScreenshotService getScreenshotService(){
        return screenshotService;
    }

    public void setScreenshotService(ScreenshotService screenshotService){
        this.screenshotService = screenshotService;
    }
    public Path getScreenshotFolderPath(){
        return screenshotFolderPath;
    }
    public void setScreennshotFolderPath(Path screenshotFolderpath){
        this.screenshotFolderPath = screenshotFolderpath;
    }

}

//Why it is a POJO?
//it is a normal Java Class, No inheritence required, No framework-specific annotation required
//used to hold and share objects between step definition and page objects
