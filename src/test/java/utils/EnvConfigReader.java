package utils;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class EnvConfigReader {
    private static Properties props = new Properties();
    //above static object, loaded once and shared all test clases, no need to reload config repeatedly

    static{
        try {
            String env = System.getProperty("env","uat"); //Reads from terminal, -Denv
            String path = "src/test/java/envConfig/uat.properties"; //File Path

            FileInputStream fis = new FileInputStream(path); //opens file and prepares to read
            props.load(fis); //loads and stored as key value pairs
        } catch (Exception e) {
            throw new RuntimeException("Failed to load the config file");
        }
    }
    //static bloc runs automatically when class is loaded. Executes before any method
    public static String get(String key){
        return props.getProperty(key);
    }
}
