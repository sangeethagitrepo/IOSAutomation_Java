package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class HomeTilePage {


    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    public HomeTilePage(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
    }

    public static final String SELFDRIVE_LOGO = "xpath==//XCUIElementTypeImage[contains(@name,'logoWhiteSelfrive')]";
    public static final String TOP_LOC = "xpath==(//XCUIElementTypeStaticText[@name='%s'])[1]";
    public static final String BOTTOM_LOC = "xpath==(//XCUIElementTypeStaticText[@name='%s'])[2]";
    public static final String BOTTOM_TABS = "iosclasschain==**/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther";
    public static final String BOTTOM_COUNTRY_TAB = "iosclasschain==**/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[3]";
    public static final String BOTTOM_COUNTRY_TAB1 = "iosclasschain==**/XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[4]";
    public static final String COUNTRY_BY_TEXT = "iospredicate==name == '%s'";
    public static final String CITY_SWITCH = "iospredicate==name == '%s'";
    public static final String CITY_BY_TEXT = "xpath==//XCUIElementTypeStaticText[@value='%s'][following-sibling::XCUIElementTypeImage[1][contains(@name,'Circle')]]";
    public static final String TOP_TAB_LOC = "xpath==(//XCUIElementTypeStaticText[@name='%s'])[1]";
    public static final String BOTTOM_TAB_LOC = "xpath==(//XCUIElementTypeStaticText[@name='%s'])[2]";
    public static final String COUNTRY_UP_ARROW = "iosclasschain==**/XCUIElementTypeButton[`name == \"%s\"`]/XCUIElementTypeImage[`name == \"upArrow\"`]";
    public static final String CITY_DOWN_ARROW = "accessibilityid==down_arrow";
    public static final String BOTTOM_CITY_TITLE = "accessibilityid==Where will you pick up your car?";
    public static final String PICKER_CITY = "iosclasschain==**/XCUIElementTypeStaticText[`name == \"%s\"`]";
    public static final String HAMBURGER_ICON = "accessibilityid==hamburger";
    public static final String HOME_ICON = "iosclasschain==**/XCUIElementTypeStaticText[`name == \"Home\"`]";
    public static final String CHANGECOUNTRY_ICON = "iosclasschain==**/XCUIElementTypeStaticText[`name == \"Change Country\"`]";
    //UK
    public static final String PICKUPFIELD = "accessibilityid==Pickup Location";
    public static final String PICKUPLOCATION = "class name==XCUIElementTypeSearchField";
    public static final String FIRST_SUGGESTION = "xpath==//XCUIElementTypeStaticText[contains(@name,'%s')]";
    public static final String DROP_TOGGLE  = "iosclasschain==**/XCUIElementTypeSwitch[`label CONTAINS 'Drop-off car at different location'`]";
    public static final String DROP_SEARCH_FIELD = "accessibilityid==Enter an airport";
    public static final String EXACT_SUGGESTION = "xpath==//XCUIElementTypeStaticText[@name='%s']";
    public static final String DROP_LOCATION = "accessibilityid==Drop-Off Location";
    public static final String PICKUP_CALENDER = "accessibilityid==Pick-Up Date";
    public static final String DROP_CALENDER = "accessibilityid==Drop-Off Date";
    public static final String DRIVER_AGE = "iospredicate==name == \"Driver's Age\"";
    public static final String SEARCH_BTN= "accessibilityid==Search Car";
    public static final String MYACCOUNT = "accessibilityid==My Account";
    public static final String NOTIFICATION = "accessibilityid==Notification";
    public static final String PICKUP_BTN = "xpath==//XCUIElementTypeButton[contains(@name,'Pickup,')]";
    public static final String RETURN_BTN = "xpath==//XCUIElementTypeButton[contains(@name,'Return,')]";
    public static final String TIME_SLOT = "xpath==//XCUIElementTypeButton[@name='%s']";
    public static final String PICKUP_TIME_SHEET_TITLE = "accessibilityid==Select Pick-up Time";
    public static final String RETURN_TIME_SHEET_TITLE = "accessibilityid==Select Drop-off Time";
    public static final String UPDATE_BTN = "accessibilityid==Update";

    public static final String DAILY_WEEKLY_TAB = "accessibilityid==Daily-Weekly";
    public static final String MONTHLY_TAB = "accessibilityid==Monthly";

    //menu as guest
    public static final String HI_GUEST = "accessibilityid==Hi Guest";
    public static final String LOGIN_BTN = "accessibilityid==Login";
    public static final String BACK_BTN = "accessibilityid==Back";
    public static final String BACK_CIRCLE_BTN = "accessibilityid==topHalfCircleImg";
    public static final String BACK_BTN_NOTIF = "iosclasschain==**/XCUIElementTypeButton[`name == 'back arrow3'`]";
    public static final String CHEVRON_BACK_BTN = "accessibilityid==chevron.backward";
    public static final String BACK_BTN_LOWER = "accessibilityid==back";

    //myaccount as guest
    public static final String HELLO_TXT = "accessibilityid==Hello";

    //Home tile
    public static final String HOME_TILE = "iospredicate==type == 'XCUIElementTypeStaticText' AND name BEGINSWITH '%s'";
    public static final String MONTHLY_TILE = "iospredicate==type == 'XCUIElementTypeStaticText' AND name BEGINSWITH 'Monthly'";
}
