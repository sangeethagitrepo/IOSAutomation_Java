package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class PageManager {

    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    private LoginPage loginPage;
    private HomeTilePage homePage;
    private MonthlyFleetListPage fleetListPage;
    private RegisterPage registerPage;

    public PageManager(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
        this.actionDriver = actionDriver;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver, actionDriver);
        }
        return loginPage;
    }

    public HomeTilePage loginasguestpage() {
        if (homePage == null) {
            homePage = new HomeTilePage(driver, actionDriver);
        }
        return homePage;
    }

    public MonthlyFleetListPage fleetListPage() {
        if (fleetListPage == null) {
            fleetListPage = new MonthlyFleetListPage(driver, actionDriver);
        }
        return fleetListPage;
    }
    public RegisterPage registerPage() {
        if (fleetListPage == null) {
            fleetListPage = new MonthlyFleetListPage(driver, actionDriver);
        }
        return registerPage;
    }
}
