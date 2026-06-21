package managers;

import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.WebDriver;
import utils.GenericUtils;

public class UtilityManager {
    WebDriver driver;
    String reportFilePath;
    GenericUtils gu;
    Workbook workbook;
    public UtilityManager(WebDriver driver,String reportFilePath, Workbook workbook){
        this.driver = driver;
        this.reportFilePath = reportFilePath;
        this.workbook = workbook;
    }
    public GenericUtils getUtils(){
        gu= (gu==null)?new GenericUtils(driver,reportFilePath,workbook):gu;
        return gu;
    }
}
