
package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static Properties prop = new Properties();

    // properties file path
    private static final String path =
            "C:\\Users\\bhava\\eclipse-workspace\\java_new\\customerRelationshipManagement\\src\\main\\java\\data.properties";


    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver driver1) {
        driver.set(driver1);
    }

    public static void unloadDriver() {
        driver.remove();
    }

   

    static {
        try {
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public String getProperty(String key) {
        return prop.getProperty(key);
    }

   
    public String getUrl() {
        return getProperty("url");
    }

    public String getFrameworkUrl() {
        return getProperty("frameworkUrl");
    }

    public String getBrowser() {
        return getProperty("browser");
    }

    public String getUsername() {
        return getProperty("username");
    }

    public String getPassword() {
        return getProperty("password");
    }}
