package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class RegisterPage {

    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    public RegisterPage(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
    }
    public static final String HELLO_TXT = "accessibilityid==Hello";
    public static final String PERSONAL_INF_TXT="accessibilityid==Personal Information";
    public static final String NEWUSER_BTN="accessibilityid==New User";
    public static final String LOGIN_BTN="accessibilityid==Login";
    public static final String LOGIN_TITLE="accessibilityid==User Login";
    public static final String FIRST_NAME_FIELD= "xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[1]";
    public static final String LAST_NAME_FIELD="xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[2]";
    public static final String GENDER="xpath==//XCUIElementTypeStaticText[@name='%s']";
    public static final String CODE_FIELD="xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[3]";
    public static final String MOBILE_FIELD="xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[4]";
    public static final String EMAIL_FIELD="xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[5]";
    public static final String DOB_FIELD="xpath==//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[6]";
    public static final String TC_CHECK_BOX="accessibilityid==checkBoxUnselected";
    public static final String TC_BTN="xpath==//XCUIElementTypeLink[@label='Terms & Conditions']";
    public static final String NXT_BTN="accessibilityid==Next";
    public static final String REGISTER_TITLE= "xpath==///XCUIElementTypeStaticText[@name='To ensure a smooth booking experience, we require some basic personal information.']";
    public static final String DRIVER_AGE_TXT= "xpath==///XCUIElementTypeStaticText[@name='Driver age should be in between 23 to 65 Years.']";
    public static final String TERMSANDCOND_TXT= "xpath==///XCUIElementTypeStaticText[@name='I agree Terms & Conditions ']";
    public static final String ERR_MESSAGE="accessibilityid==%s";
    public static final String REGISTER_MOBILE_FIELD =
            "xpath==//XCUIElementTypeStaticText[@name='+']/following-sibling::XCUIElementTypeTextField[2]";
    public static final String LOGIN_MOBILE_FIELD = "xpath==//XCUIElementTypeStaticText[@name='Login with your registered mobile number']/following::XCUIElementTypeTextField[2]";
    public static final String OTP_TIMER = "xpath==//XCUIElementTypeStaticText[contains(@name,'secs')]";
    public static final String OTP_CLOSE_ICON = "accessibilityid==cross";

}
