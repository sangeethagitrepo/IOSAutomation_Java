package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class FilterPage {

    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    public FilterPage(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
    }

    public static final String FILTERS_HEADER = "accessibilityid==Filters";
    public static final String PRICE_RANGE_TXT = "accessibilityid==Price Range";
    public static final String CATEGORIES_TXT = "accessibilityid==Categories";
    public static final String DEPOSIT_TXT = "accessibilityid==Deposit";
    public static final String SORT_TXT = "accessibilityid==Sort";
    public static final String BRAND_TXT = "accessibilityid==Brands";
    public static final String PRICE = "accessibilityid==%s";
    public static final String CATEGORY_OPTION = "accessibilityid==%s";
    public static final String DESPOSIT_OPTION = "accessibilityid==%s";
    public static final String SORT_OPTION = "accessibilityid==%s";
    public static final String BRAND_OPTION = "accessibilityid==%s";
    public static final String SEARCHED_TEXT = "accessibilityid==%s";
    public static final String SELECTED_BRAND = "xpath==(//XCUIElementTypeStaticText[@name='Audi'])[1]";
    // Filter locators
    public static final String CLEAR_FILTER_BTN = "accessibilityid==Clear Filter";
    public static final String APPLY_FILTER_BTN = "accessibilityid==Apply";

    public static final String BRAND_SEARCH_FIELD = "xpath==//XCUIElementTypeTextField[@value='Search Brands']";
    public static final String MIN_PRICE_FIELD = "xpath==//XCUIElementTypeTextField[@value=\"1149\"]";
    public static final String MAX_PRICE_FIELD = "xpath==//XCUIElementTypeTextField[@value=\"33349\"]";
    public static final String BRAND_CLOSE_ICON_= "accessibilityid==icon-x";
    public static final String CATEGORY_STRIP = "xpath==//XCUIElementTypeStaticText[@name=\"Categories\"]/following::XCUIElementTypeScrollView[1]";
    public static final String APPLIED_FILTER_STRIP = "xpath==//XCUIElementTypeImage[@name=\"filter-search\"]/following::XCUIElementTypeScrollView[1]";
    public static final String FILTER_CLOSE_ICONS = "xpath==//XCUIElementTypeImage[@name='icon-x']";

}
