package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class EnvConfigReader {
    private static Properties props = new Properties();
    //above static object, Loaded once and shared all test classes, no need to reload config repeatedly
    static{
        try{
            String env = System.getProperty("env","impl"); //Reads from terminal, -Denv
            if (!env.matches("impl|uat|prod|ucc|udb|uoc|upc")) {
                throw new IllegalArgumentException("Unsupported environment: " + env);
            }

            String path = "src/test/java/envConfig/"+env+".properties"; //File Path
            FileInputStream fis = new FileInputStream(path); //opens file and prepares to read
            props.load(fis); //loads and stored as key value pairs
            String baseUrl = props.getProperty("base.url");
            if (baseUrl == null || baseUrl.trim().isEmpty()) {
                throw new IllegalStateException("Missing baseUrl in " + env + ".properties");
            }
            if (env.matches("uat|ucc|udb|uoc|upc") && !baseUrl.toLowerCase().contains("uat")) {
                throw new IllegalStateException("Invalid UAT URL");
            }
            if (env.equals("impl") && !baseUrl.toLowerCase().contains("implementation")) {
                throw new IllegalStateException("Invalid implementation URL");
            }

            if (env.equals("prod") &&
                    ! "true".equalsIgnoreCase(System.getProperty("confirmProd"))) {
                throw new IllegalStateException(
                        "PRODUCTION execution blocked. Use -DconfirmProd=true at the end of your command to proceed."
                );
            }

        }catch (Exception e){
            throw new RuntimeException("Failed to load config for environment", e);
        }
    }
    //Static Block runs automatically when class is loaded, Executes before any method

    public static String get(String key){//Getter Method
        return props.getProperty(key);
    }
}