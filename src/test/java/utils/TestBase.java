package utils;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {
    public WebDriver driver;
    public WebDriver WebDriverManager(){
        ChromeOptions chrome = new ChromeOptions();
        Dimension dimension = new Dimension(1920,1080);
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless","false"));
        if(isHeadless){
            System.out.println("Running in Headless mode");
            chrome.addArguments("--headless=new");
        }else {
            System.out.println("Running in Visible Headed mode");
        }
        driver = new ChromeDriver(chrome); //Life
        if(isHeadless){
            driver.manage().window().setSize(dimension);
        }else{
            driver.manage().window().maximize();
        }
        System.out.println("Current widow size: "+driver.manage().window().getSize());
        String baseUrl = EnvConfigReader.get("base.url");//Refer envConfig
        driver.get(baseUrl);
        return driver;
    }
}
