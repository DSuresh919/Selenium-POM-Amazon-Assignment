package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    static Properties prop;

    static{
        try{
            FileInputStream fis = new FileInputStream("src/resources/config.properties");
            prop = new Properties();
            prop.load(fis);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static String getProperty(String key){
        return prop.getProperty(key);
    }
    public static String getUsername(String name) {
        return prop.getProperty(name);
    }

    public static String getPassword(String Password) {
        return prop.getProperty(Password);
    }
}
