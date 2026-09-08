package testData;

import java.util.HashMap;
import java.util.Map;

public class TestDataContext {
    private static final Map<String, String> testData = new HashMap<>();
    public static void put(String key, String value){
        testData.put(key,value);
    }
    public static String get(String key){
        System.out.println("These are testdata "+testData);
        System.out.println("key is "+key);
        return testData.get(key);
    }
}
