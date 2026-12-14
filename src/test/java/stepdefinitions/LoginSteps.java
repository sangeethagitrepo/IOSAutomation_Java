package stepdefinitions;

import actiondriver.RunTimeData;
import base.iOSDriverManager;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.RegisterPage;
import reports.ExtentReport;

public class LoginSteps extends iOSDriverManager {

    private final RunTimeData runTimeData = RunTimeData.getInstance();
    @And("the user clicks on the Login button from the hamburger menu")
    public void theUserClicksOnTheLoginButtonFromTheHamburgerMenu() {
        ExtentReport.createStep("And", "the user clicks on the Login button from the hamburger menu");
        try {
            staticWait(1);
            getActionDriver().waitForElementPresent(RegisterPage.LOGIN_BTN);
            getActionDriver().waitForClickable(RegisterPage.LOGIN_BTN);
            getActionDriver().clickWithFallback(RegisterPage.LOGIN_BTN);
            ExtentReport.passStep(getDriver(), "Clicked on the Login button from the hamburger menu");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Login button from the hamburger menu", e);
            throw new RuntimeException("Unable to click on the login button from hamburger menu", e);
        }
    }

    @Then("user verifies all component in Login screen")
    public void userVerifiesAllComponentInLoginScreen() {
        ExtentReport.createStep("Then", "the user verifies all components on the Login screen");
        try {
            staticWait(1);
            String[][] filterComponents = {
                    {"Login title Text", LoginPage.LOGIN_TITLE},
                    {"Personal information text", LoginPage.LOGIN_SUBTITLE},
                    {"Newuser Button", RegisterPage.NEWUSER_BTN},
                    {"Login Button", RegisterPage.LOGIN_BTN},
                    {"Whats Button", LoginPage.WHATSAPP_BTN},
                    {"SMS Button", LoginPage.SMS_BTN},
                    {"WhatsApp SMS Content", LoginPage.WHATSAPP_SMS_CONTENT},
                    {"Country code", LoginPage.CODE_FIELD},
                    {"Mobile field", LoginPage.MOBILE_FIELD},
            };
            getActionDriver().verifyAllComponentsVisible("Login screen", filterComponents);
            ExtentReport.passStep(getDriver(), "Verified all components on the Login screen");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the Login screen components", e);
            throw new RuntimeException("Unable to verify the login screen components", e);
        }
    }

    @When("the user enter value in login screen {string} {string}")
    public void theUserEnterValueInLoginScreenCodeMobile(String code, String mobile) {
        ExtentReport.createStep("When", "the user enters country code and mobile number on the Login screen");
        try {
            staticWait(1);
            getActionDriver().verifyTextEquals("Login title visible", RegisterPage.LOGIN_TITLE, "User Login");
            getActionDriver().waitForElementPresent(LoginPage.CODE_FIELD);
            getActionDriver().enterText(LoginPage.CODE_FIELD, code);

            runTimeData.setGivenMobileData(mobile);

            getActionDriver().waitForElementPresent(LoginPage.MOBILE_FIELD);
            getActionDriver().enterText(LoginPage.MOBILE_FIELD, mobile);
            ExtentReport.passStep(getDriver(), "Entered country code '" + code + "' and mobile number on the Login screen");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter values on the Login screen", e);
            throw new RuntimeException("Unable to enter values in login screen", e);
        }
    }

    @And("the user clicks on the SMS for OTP")
    public void theUserClicksOnTheSMSForOTP() {
        ExtentReport.createStep("And", "the user clicks on the SMS option to receive OTP");
        try {
            getActionDriver().waitForElementPresent(LoginPage.SMS_BTN);
            getActionDriver().clickWithFallback(LoginPage.SMS_BTN);
            ExtentReport.passStep(getDriver(), "Clicked on the SMS option to receive OTP");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the SMS option for OTP", e);
            throw new RuntimeException("Unable to click the SMS button for OTP", e);
        }
    }

    @Then("the user should see the same number on the login screen")
    public void theUserShouldSeeTheSameNumberOnTheLoginScreen() {
        ExtentReport.createStep("Then", "The user verifies the same number is shown on the Register screen");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.HELLO_TXT);
            String expectedMobile = runTimeData.getGivenMobileData();
            String displayedNumber = getActionDriver().getText(LoginPage.REGISTER_MOBILE_FIELD);

            boolean numberMatches = displayedNumber.replaceAll("\\s+", "").contains(expectedMobile.trim());

            System.out.println("Displayed: " + displayedNumber + " | Expected contains: " + expectedMobile );
            if (numberMatches) {
                ExtentReport.passStep(getDriver(), "Same number displayed on the Register screen: " + displayedNumber);
            } else {
                ExtentReport.failStep(getDriver(), "Number mismatch on the Register screen. Expected " + expectedMobile + " in " + displayedNumber);
            }
            Assert.assertTrue(numberMatches, "Register screen number mismatch. Expected " + expectedMobile + " in " + displayedNumber);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the number on the Register screen", e);
            throw new RuntimeException("Unable to verify the number on the Register screen", e);
        }
    }
}
