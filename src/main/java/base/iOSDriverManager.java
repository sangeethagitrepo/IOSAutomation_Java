package base;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import pages.PageManager;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;


public class iOSDriverManager {

    private static IOSDriver driver;
    protected static iOSActionDriver actionDriver;
    protected PageManager pageManager;

    public static void loadFrameworkConfig() {
        iOSActionDriver.loadConfig();
    }

    public void setupDriver() {
        try {

            if (driver != null) {
                try {
                    driver.terminateApp("com.selfdrive.ios");
                    driver.activateApp("com.selfdrive.ios");
                } catch (Exception e) {
                    System.out.println("Warning: failed to quit existing driver: " + e.getMessage());
                } finally {
                    driver = null;
                }
            }

            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", iOSActionDriver.getProperty("platformName"));
            caps.setCapability("appium:automationName", iOSActionDriver.getProperty("automationName"));
            caps.setCapability("appium:deviceName", iOSActionDriver.getProperty("deviceName"));
            caps.setCapability("appium:platformVersion", iOSActionDriver.getProperty("platformVersion"));
            caps.setCapability("appium:udid", iOSActionDriver.getProperty("udid"));
            caps.setCapability("appium:bundleId", iOSActionDriver.getProperty("bundleId"));
            caps.setCapability("appium:xcodeOrgId", iOSActionDriver.getProperty("xcodeOrgId"));
            caps.setCapability("appium:xcodeSigningId", iOSActionDriver.getProperty("xcodeSigningId"));
            caps.setCapability("appium:updatedWDABundleId", iOSActionDriver.getProperty("updatedWDABundleId"));
            caps.setCapability("appium:noReset", Boolean.parseBoolean(iOSActionDriver.getProperty("noReset")));
            caps.setCapability("appium:useNewWDA", Boolean.parseBoolean(iOSActionDriver.getProperty("useNewWDA")));
            caps.setCapability("appium:showXcodeLog", Boolean.parseBoolean(iOSActionDriver.getProperty("showXcodeLog")));
            caps.setCapability("appium:newCommandTimeout", Integer.parseInt(iOSActionDriver.getProperty("newCommandTimeout")));
            caps.setCapability("appium:snapshotMaxDepth", 100);
            driver = new IOSDriver(new URL(iOSActionDriver.getProperty("appiumServerURL")), caps);
            actionDriver = new iOSActionDriver(driver);
            pageManager = new PageManager(driver, actionDriver);

        } catch (Exception e) {
            throw new RuntimeException("Driver init failed", e);
        }
        new iOSActionDriver(getDriver()).configureAppiumSettings();
    }


    public static void quitDriver() {
        if (driver != null) driver.quit();
    }

    public static IOSDriver getDriver() {
        return driver;
    }

    public static iOSActionDriver getActionDriver() {
        return actionDriver;
    }

    public PageManager getPageManager() {
        return pageManager;
    }

    public static void staticWait(int seconds) {
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }
}