package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    Properties prop;

    //loads config file
    public ConfigReader() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    //Get Browser
    public String getBrowser() {
        return prop.getProperty("browser");
    }

    //Get URL
    public String getUrl() {
        return prop.getProperty("url");
    }

    //Get Wait Time
    public int getImplicitWait() {
        return Integer.parseInt(prop.getProperty("implicitWait"));
    }
}