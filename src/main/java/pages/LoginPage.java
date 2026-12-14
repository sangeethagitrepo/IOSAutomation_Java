package pages;

import actiondriver.iOSActionDriver;
import io.appium.java_client.ios.IOSDriver;

public class LoginPage {

    private IOSDriver driver;
    private iOSActionDriver actionDriver;

    public LoginPage(IOSDriver driver, iOSActionDriver actionDriver) {
        this.driver = driver;
    }

    public static final String SELFDRIVE_APP = "accessibilityid==SelfDrive";
    // OTP screen
    public static final String OTP_TITLE = "accessibilityid==Mobile Authentication";
    public static final String OTP_SUBTITLE = "accessibilityid==Enter OTP sent on your whatsapp number";
    public static final String OTP_CLOSE_ICON = "accessibilityid==cross";
    public static final String OTP_EDIT_PENCIL = "accessibilityid==pencil";
    public static final String OTP_VERIFY_BTN = "accessibilityid==Verify";

    public static final String OTP_NUMBER_LABEL = "xpath==//XCUIElementTypeStaticText[contains(@name,'Enter OTP sent on your')]/following::XCUIElementTypeStaticText[1]";
    public static final String OTP_LABEL = "accessibilityid==Enter the OTP Sent on your mobile number";
    public static final String OTP_INPUT = "xpath==//XCUIElementTypeStaticText[@name='Mobile Authentication']/following::XCUIElementTypeTextField[1]";
    public static final String OTP_TIMER = "xpath==//XCUIElementTypeButton[@name='Verify']/preceding::XCUIElementTypeStaticText[1]";

    public static final String LOGIN_TITLE = "accessibilityid==User Login";
    public static final String CODE_FIELD = "accessibilityid==Code";
    public static final String MOBILE_FIELD = "accessibilityid==Mobile Number";
    public static final String WHATSAPP_BTN = "xpath==//XCUIElementTypeButton[@name='Whatsapp']";
    public static final String SMS_BTN = "accessibilityid==SMS";
    public static final String LOGIN_SUBTITLE = "accessibilityid==Login with your registered mobile number";
    public static final String WHATSAPP_SMS_CONTENT = "iospredicate==name CONTAINS 'OTP will be sent on WhatsApp number'";
    public static final String SMS_CONTENT = "xpath==//XCUIElementTypeStaticText[@name='Verification OTP will be sent on Mobile number Kindly check and confirm mobile number before proceeding for verification']";
    public static final String NXT_BTN="accessibilityid==Next";
    public static final String REGISTER_MOBILE_FIELD = "xpath==//XCUIElementTypeStaticText[@name='To ensure a smooth booking experience, we require some basic personal information.']/following::XCUIElementTypeTextField[4]";

    public static final String LOGIN_BTN = "xpath==//XCUIElementTypeButton[@name='Login']";

}