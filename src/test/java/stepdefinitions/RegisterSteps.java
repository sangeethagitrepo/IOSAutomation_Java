package stepdefinitions;

import actiondriver.RunTimeData;
import base.iOSDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.RegisterPage;
import reports.ExtentReport;


public class RegisterSteps extends iOSDriverManager{

    private final RunTimeData runTimeData = RunTimeData.getInstance();

    @Then("user verifies all component in register screen")
    public void userVerifiesAllComponentInRegisterScreen() {
        ExtentReport.createStep("Then", "The user verifies all components on the Register screen");
        try {
            staticWait(1);
            String[][] filterComponents = {
                    {"Hello Text", RegisterPage.HELLO_TXT},
                    {"Personal information text", RegisterPage.PERSONAL_INF_TXT},
                    {"Newuser Button", RegisterPage.NEWUSER_BTN},
                    {"Login Button", RegisterPage.LOGIN_BTN},
                    {"FirstName field", RegisterPage.FIRST_NAME_FIELD},
                    {"LastName field", RegisterPage.LAST_NAME_FIELD},
                    {"Terms checkbox", RegisterPage.TC_CHECK_BOX},
                    {"Country code field", RegisterPage.CODE_FIELD},
                    {"Mobile field", RegisterPage.MOBILE_FIELD},
                    {"Email field", RegisterPage.EMAIL_FIELD},
                    {"DOB field", RegisterPage.DOB_FIELD},
                    {"Terms button", RegisterPage.TC_BTN},
                    {"Register screen title", RegisterPage.REGISTER_TITLE},
                    {"Driver age text", RegisterPage.DRIVER_AGE_TXT},
                    {"Terms Text", RegisterPage.TERMSANDCOND_TXT},
                    {"Next button", RegisterPage.NXT_BTN}
            };
            getActionDriver().verifyAllComponentsVisible("Register screen", filterComponents);
            ExtentReport.passStep(getDriver(), "Verified all components on the Register screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the Register screen components", e);
            throw new RuntimeException("Unable to verify the Register screen components", e);
        }
    }

    @When("the user enter value in register screen {string} {string} {string} {string} {string} {string} {string}")
    public void theUserEnterValueInRegisterScreen(String first, String last, String gender, String code, String mobile, String email, String dob) {
        ExtentReport.createStep("When", "The user enters registration details (with provided mobile number) on the Register screen");
        try {
            staticWait(1);
            getActionDriver().verifyTextEquals("New User button visible",RegisterPage.NEWUSER_BTN,"New User");
            getActionDriver().waitForElementPresent(RegisterPage.FIRST_NAME_FIELD);
            getActionDriver().enterText(RegisterPage.FIRST_NAME_FIELD,first);
            getActionDriver().waitForElementPresent(RegisterPage.LAST_NAME_FIELD);
            getActionDriver().enterText(RegisterPage.LAST_NAME_FIELD,last);
            getActionDriver().waitForElementPresent(String.format(RegisterPage.GENDER,gender));
            getActionDriver().clickWithFallback(String.format(RegisterPage.GENDER,gender));
            getActionDriver().waitForElementPresent(RegisterPage.CODE_FIELD);
            getActionDriver().enterText(RegisterPage.CODE_FIELD,code);
            getActionDriver().waitForElementPresent(RegisterPage.MOBILE_FIELD);

            runTimeData.setGivenMobileData(mobile);
            getActionDriver().enterText(RegisterPage.MOBILE_FIELD, mobile);


            getActionDriver().waitForElementPresent(RegisterPage.EMAIL_FIELD);
            getActionDriver().enterText(RegisterPage.EMAIL_FIELD,email);
            getActionDriver().waitForElementPresent(RegisterPage.DOB_FIELD);
            getActionDriver().enterText(RegisterPage.DOB_FIELD,dob);
            getActionDriver().tapByPercentage(0.5, 0.25);

            ExtentReport.passStep(getDriver(), "Entered registration details on the Register screen (mobile: " + mobile + ")");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter registration details on the Register screen", e);
            throw new RuntimeException("Unable to enter registration details on the Register screen", e);
        }
    }
    @When("the user enter value in register screen {string} {string} {string} {string} {string} {string}")
    public void theUserEnterValueInRegisterScreen(String first, String last, String gender, String code, String email, String dob) {
        ExtentReport.createStep("When", "The user enters registration details (with a random mobile number) on the Register screen");
        try {
            staticWait(1);
            getActionDriver().verifyTextEquals("New User button visible",RegisterPage.NEWUSER_BTN,"New User");
            getActionDriver().waitForElementPresent(RegisterPage.FIRST_NAME_FIELD);
            getActionDriver().enterText(RegisterPage.FIRST_NAME_FIELD,first);
            getActionDriver().waitForElementPresent(RegisterPage.LAST_NAME_FIELD);
            getActionDriver().enterText(RegisterPage.LAST_NAME_FIELD,last);
            getActionDriver().waitForElementPresent(String.format(RegisterPage.GENDER,gender));
            getActionDriver().clickWithFallback(String.format(RegisterPage.GENDER,gender));
            getActionDriver().waitForElementPresent(RegisterPage.CODE_FIELD);
            getActionDriver().enterText(RegisterPage.CODE_FIELD,code);
            getActionDriver().waitForElementPresent(RegisterPage.MOBILE_FIELD);

            String random = getActionDriver().randomPhoneNumber();
            getActionDriver().enterText(RegisterPage.MOBILE_FIELD, random);
            runTimeData.setRandomMobile(random);

            getActionDriver().waitForElementPresent(RegisterPage.EMAIL_FIELD);
            getActionDriver().enterText(RegisterPage.EMAIL_FIELD,email);
            getActionDriver().waitForElementPresent(RegisterPage.DOB_FIELD);
            getActionDriver().enterText(RegisterPage.DOB_FIELD,dob);
            getActionDriver().tapByPercentage(0.5, 0.25);

            ExtentReport.passStep(getDriver(), "Entered registration details on the Register screen (random mobile: " + random + ")");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter registration details on the Register screen", e);
            throw new RuntimeException("Unable to enter registration details on the Register screen", e);
        }
    }
    @And("the user click on TC button and close that")
    public void theUserClickOnTCButtonAndCloseThat() {
        ExtentReport.createStep("And", "The user opens the Terms & Conditions popup and closes it");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.TC_BTN);

            getActionDriver().tapAtElementCenter(RegisterPage.TC_BTN);
            staticWait(2);
            getActionDriver().tapByPercentage(0.5, 0.10);
            staticWait(1);
            ExtentReport.passStep(getDriver(), "Opened and closed the Terms & Conditions popup successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to open/close the Terms & Conditions popup", e);
            throw new RuntimeException("Unable to open/close T&C popup", e);
        }
    }

    @And("the user click on TC checkbox")
    public void theUserClickOnTCCheckbox() {
        ExtentReport.createStep("And", "The user clicks on the Terms & Conditions checkbox");
        try {
            staticWait(1);
            getActionDriver().waitForElementPresent(RegisterPage.TC_CHECK_BOX);
            getActionDriver().clickWithFallback(RegisterPage.TC_CHECK_BOX);
            ExtentReport.passStep(getDriver(), "Clicked on the Terms & Conditions checkbox successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Terms & Conditions checkbox", e);
            throw new RuntimeException("Unable to click the Terms & Conditions checkbox", e);
        }
    }

    @Then("the user click on Next button")
    public void theUserClickOnNextButton() {
        ExtentReport.createStep("Then", "The user clicks on the Next button on the Register screen");
        try {
            staticWait(1);
            getActionDriver().scrollToElement(RegisterPage.NXT_BTN);
            getActionDriver().waitForElementPresent(RegisterPage.NXT_BTN);
            getActionDriver().clickWithFallback(RegisterPage.NXT_BTN);
            ExtentReport.passStep(getDriver(), "Clicked on the Next button successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Next button on the Register screen", e);
            throw new RuntimeException("Unable to click the Next button on the Register screen", e);
        }
    }

    @Then("the user sees the error message {string}")
    public void theUserSeesTheErrorMessage(String expectedError) {
        ExtentReport.createStep("Then", "The user verifies the error message is shown: " + expectedError);
        staticWait(1);
        String locator = String.format(RegisterPage.ERR_MESSAGE, expectedError);
        boolean found = false;
        long deadline = System.currentTimeMillis() + 3000;
        try {
            while (System.currentTimeMillis() < deadline) {
                if (getActionDriver().isElementPresent(locator)) {
                    found = true;
                    break;
                }
            }
            if (found) {
                System.out.println("Error message shown: " + expectedError);
                ExtentReport.passStep(getDriver(), "Error message shown as expected: " + expectedError);
            } else {
                System.out.println("Expected error not shown: " + expectedError);
                throw new RuntimeException("Expected error not shown: " + expectedError);
            }
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Expected error message not shown: " + expectedError, e);
            throw new RuntimeException("Expected error not shown: " + expectedError, e);
        }
    }

    @When("the user clicks on the Login button on the register screen")
    public void theUserClicksOnTheLoginButtonOnTheRegisterScreen() {
        ExtentReport.createStep("When", "The user clicks on the Login button on the Register screen");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.LOGIN_BTN);
            getActionDriver().waitForClickable(RegisterPage.LOGIN_BTN);
            getActionDriver().clickWithFallback(RegisterPage.LOGIN_BTN);
            ExtentReport.passStep(getDriver(), "Clicked on the Login button on the Register screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Login button on the Register screen", e);
            throw new RuntimeException("Unable to click the Login button on the Register screen", e);
        }
    }

    @Then("the user is redirected to the Login screen")
    public void theUserIsRedirectedToTheLoginScreen() {
        ExtentReport.createStep("Then", "The user verifies redirection to the Login screen");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.LOGIN_TITLE);
            getActionDriver().verifyTextEquals(RegisterPage.LOGIN_TITLE,"User Login");
            ExtentReport.passStep(getDriver(), "User is redirected to the Login screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "User was not redirected to the Login screen", e);
            throw new RuntimeException("User was not redirected to the Login screen", e);
        }
    }

    @And("the user clicks on the New User button")
    public void theUserClicksOnTheNewUserButton() {
        ExtentReport.createStep("And", "The user clicks on the New User button");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.NEWUSER_BTN);
            getActionDriver().clickWithFallback(RegisterPage.NEWUSER_BTN);
            ExtentReport.passStep(getDriver(), "Clicked on the New User button successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the New User button", e);
            throw new RuntimeException("Unable to click the New User button", e);
        }
    }

    @Then("the user should see the same registered number on the login screen")
    public void theUserShouldSeeTheSameRegisteredNumberOnTheLoginScreen() {
        ExtentReport.createStep("Then", "The user verifies the same registered number is shown on the Login screen");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.LOGIN_TITLE);
            String expectedMobile = runTimeData.getRandomMobile();
            String actualMobile = getActionDriver().getAttribute(RegisterPage.LOGIN_MOBILE_FIELD, "value");
            System.out.println("Expected: " + expectedMobile + " | Actual: " + actualMobile);

            boolean match = actualMobile.trim().equals(expectedMobile.trim());
            if (match) {
                ExtentReport.passStep(getDriver(), "Registered number matches on the Login screen: " + actualMobile);
            } else {
                ExtentReport.failStep(getDriver(),
                        "Registered number mismatch on the Login screen. Expected=" + expectedMobile + " Actual=" + actualMobile);
            }
            Assert.assertEquals(actualMobile.trim(), expectedMobile.trim(), "Login mobile number mismatch");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the registered number on the Login screen", e);
            throw new RuntimeException("Registered number mismatch on login", e);
        }
    }

    @Then("the OTP screen is displayed for the registered number")
    public void theOTPScreenIsDisplayedForTheRegisteredNumber() {
        ExtentReport.createStep("Then", "The user verifies the OTP screen is displayed for the registered number");
        try {
            staticWait(1);
            getActionDriver().waitForElementPresent(LoginPage.OTP_TITLE);
            String mobile = runTimeData.getGivenMobileData();
            String expectedMobile="+971" + mobile;
            String displayedNumber = getActionDriver().getText(LoginPage.OTP_NUMBER_LABEL);
            boolean numberMatches = displayedNumber.replaceAll("\\s+", "").contains(expectedMobile.trim());
            getActionDriver().waitForElementPresent(LoginPage.OTP_VERIFY_BTN);
            String verifyEnabled = getActionDriver().getAttribute(LoginPage.OTP_VERIFY_BTN, "enabled");
            System.out.println("Displayed: " + displayedNumber + " | Expected contains: " + expectedMobile + " | Verify enabled: " + verifyEnabled);

            if (numberMatches) {
                ExtentReport.passStep(getDriver(), "OTP screen displayed for the registered number: " + displayedNumber+ " (Verify enabled=" + verifyEnabled + ")");
            } else {
                ExtentReport.failStep(getDriver(), "Number mismatch on the OTP screen. Expected " + expectedMobile + " in " + displayedNumber);
            }
            Assert.assertTrue(numberMatches, "OTP screen number mismatch. Expected " + expectedMobile + " in " + displayedNumber);

        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "OTP screen not displayed correctly", e);
            throw new RuntimeException("OTP screen not displayed correctly", e);
        }
    }

    @And("the user verifies the OTP timer is running and closes the popup")
    public void theUserVerifiesTheOTPTimerIsRunningAndClosesThePopup() {
        ExtentReport.createStep("And", "The user verifies the OTP timer is running and closes the popup");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.OTP_TIMER);
            getActionDriver().isElementPresent(RegisterPage.OTP_TIMER);

            getActionDriver().waitForElementPresent(RegisterPage.OTP_CLOSE_ICON);
            getActionDriver().clickWithFallback(RegisterPage.OTP_CLOSE_ICON);
            ExtentReport.passStep(getDriver(), "Verified the OTP timer is running and closed the popup successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the OTP timer or close the popup", e);
            throw new RuntimeException("Unable to verify the OTP timer or close the popup", e);
        }
    }

    @Then("the user should see the same number on the register screen")
    public void theUserShouldSeeTheSameNumberOnTheRegisterScreen() {
        ExtentReport.createStep("Then", "The user verifies the same number is shown on the Register screen");
        try {
            getActionDriver().waitForElementPresent(RegisterPage.REGISTER_MOBILE_FIELD);
            String expectedMobile = runTimeData.getGivenMobileData();
            String displayedNumber =getActionDriver().getText(RegisterPage.REGISTER_MOBILE_FIELD);

            boolean numberMatches = displayedNumber.replaceAll("\\s+", "").contains(expectedMobile.trim());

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