package services;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.GenericUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotService {
    GenericUtils gu;
    WebDriver driver;
    public ScreenshotService(WebDriver driver, GenericUtils gu){
        this.driver = driver;
        this.gu = gu;
    }

    public void takeScreenSHot(Path screenshotFolderPath) throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source = screenshot.getScreenshotAs(OutputType.FILE);
        File destination = new File(screenshotFolderPath+"/"+gu.timeStamp()+".png");
        destination.getParentFile().mkdirs();
        Files.copy(source.toPath(),destination.toPath());
    }

}
