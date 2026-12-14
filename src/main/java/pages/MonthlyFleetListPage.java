package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class MonthlyFleetListPage {

    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    public MonthlyFleetListPage(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
    }
    //filter
    public static final String FILTER = "accessibilityid==filter-search";
    public static final String SEARCH_CAR_ICON = "xpath==//XCUIElementTypeImage[@name='FL-search']";
    public static final String SEARCH_CAR_INPUT = "xpath==//XCUIElementTypeStaticText[@name='Search Car By ']/following::XCUIElementTypeTextField[1]";
    public static final String BACK_ARROW= "accessibilityid==chevron.backward";

    //Fleet
    public static final String SELECT_BTN = "xpath==(//XCUIElementTypeStaticText[@name='SELECT'])[1]";
    public static final String SIMILAR_TXT = "xpath==(//XCUIElementTypeStaticText[@name='Or Similar'])[1]";
    public static final String DEPOSIT_APP_TXT = "xpath==(//XCUIElementTypeStaticText[@name='Deposit Applicable'])[1]";
    public static final String DELIVERY_AVA = "xpath==(//XCUIElementTypeStaticText[@name='Delivery Available'])[1]";
    public static final String MIN_AGE_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@value,'Min Age')])[1]";
    public static final String PRICE_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@value,'/mo') or contains(@value,'/day')])[1]";
    public static final String PRICE_ENDS_MONTH = "xpath==(//XCUIElementTypeStaticText[@name='.00/mo'])[1]";
    public static final String PRICE_ENDS_DAYS = "xpath==(//XCUIElementTypeStaticText[@name='.00/day'])[1]";
    public static final String COUNTER_PICKUP_TXT = "xpath==(//XCUIElementTypeStaticText[@name='Counter Pickup'])[1]";
    public static final String KM_PER_MON_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'km/mo')])[1]";
    public static final String KM_PER_DAY_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'km/day')])[1]";
    public static final String KM_PER_YR_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'km/yr')])[1]";
    public static final String AED_TXT = "xpath==(//XCUIElementTypeStaticText[@name='AED '])[2]";
    public static final String AIRPORT_PICKP_TXT = "xpath==(//XCUIElementTypeStaticText[@name='Airport Pickup'])[1]";
    public static final String GEELY_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'Geely')])[1]";
    public static final String JETOUR_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'JETOUR')])[1]";
    public static final String ZERO_DEPOSIT_TXT = "xpath==(//XCUIElementTypeStaticText[@name='Zero Deposit'])[1]";
    public static final String AUDI_TXT = "xpath==(//XCUIElementTypeStaticText[contains(@name,'Audi')])[1]";
    public static final String NO_CAR_AVA_TXT = "xpath==//XCUIElementTypeStaticText[@name='No Cars Available']";
    public static final String SIMILAR_TITLE_TXT = "xpath==//XCUIElementTypeStaticText[@name='Fleet']";
    public static final String SIMILAR_SUBTITLE_TXT = "xpath==//XCUIElementTypeStaticText[@name='Technically best hand-picked cars out of the lot']";
    public static final String SIMILAR_SUB_TXT = "accessibilityid==The term 'Or Similar' indicates that the vehicle you rent may not be the exact make and model as displayed. The car models shown are for representation purposes only and may vary to the actual car model reserved by you at the time of booking.";
    public static final String SIMILAR_LAST_TXT = "accessibilityid==In case we are unable to provide the reserved vehicle, we will provide a vehicle upgrade at no extra charge.";
}