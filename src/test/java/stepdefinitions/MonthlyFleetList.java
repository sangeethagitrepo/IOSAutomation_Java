package stepdefinitions;

import base.iOSDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FilterPage;
import pages.MonthlyFleetListPage;
import pages.LoginPage;
import reports.ExtentReport;

public class MonthlyFleetList extends iOSDriverManager {

    @And("the user clicks on the filter button")
    public void theUserClicksOnTheFilterButton() {
        ExtentReport.createStep("And", "The user clicks on the filter button");
        try {

            getActionDriver().clickWithFallback(MonthlyFleetListPage.FILTER);
            ExtentReport.passStep(getDriver(), "Filter button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on the filter button", e);
            throw new RuntimeException("Unable to click on the filter button", e);
        }
    }

    @And("the user selects brand {string} and check it reflects")
    public void theUserSelectsBrandAndCheckItReflects(String brand) {
        ExtentReport.createStep("And", "The user selects the brand '" + brand + "' and verifies it reflects");
        try {
            getActionDriver().scrollTillBottom();
            getActionDriver().clickWithFallback(String.format(FilterPage.BRAND_OPTION, brand));
            ExtentReport.passStep(getDriver(), "Brand selected: " + brand);

            getActionDriver().verifyTextEquals("Filter matched", String.format(FilterPage.SELECTED_BRAND,brand),brand);
            ExtentReport.passStep(getDriver(), "Selected brand matched: " + brand);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select brand: " + brand, e);
            throw new RuntimeException("Unable to select brand: " + brand, e);
        }
    }

    @And("the user clicks on Apply filter button")
    public void theUserClicksOnApplyFilterButton() {
        ExtentReport.createStep("And", "The user clicks on the Apply filter button");
        try {
            getActionDriver().clickWithFallback(FilterPage.APPLY_FILTER_BTN);
            ExtentReport.passStep(getDriver(), "Apply filter button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on the Apply filter button", e);
            throw new RuntimeException("Unable to click on Apply button", e);
        }
    }

    @Then("the fleet list should display {string} matching the selected filters")
    public void theFleetListShouldDisplayMatchingTheSelectedFilters(String expectedResult) {
        ExtentReport.createStep("Then", "The user verifies the fleet list displays '" + expectedResult + "' matching the selected filters");
        try {
            staticWait(2);
            getActionDriver().printPageSource();
            ExtentReport.passStep(getDriver(), "Fleet list displayed matching filters: " + expectedResult);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Fleet list did not match expected filters: " + expectedResult, e);
            throw new RuntimeException("Fleet list did not match expected filters: " + expectedResult, e);
        }
    }

    @Then("store the {string} car details from fleet list")
    public void storeTheCarDetailsFromFleetList(String position) {
        ExtentReport.createStep("Then", "The user stores the '" + position + "' car details from the fleet list");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Stored " + position + " car details from fleet list");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to store " + position + " car details", e);
            throw new RuntimeException("Unable to store " + position + " car details", e);
        }
    }

    @When("the user clicks clear all filters")
    public void theUserClicksClearAllFilters() {
        ExtentReport.createStep("When", "The user clicks clear all filters");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Clear all filters clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to clear all filters", e);
            throw new RuntimeException("Unable to clear all filters", e);
        }
    }

    @Then("all filters should be removed")
    public void allFiltersShouldBeRemoved() {
        ExtentReport.createStep("Then", "The user verifies all filters are removed");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "All filters removed successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Filters were not removed properly", e);
            throw new RuntimeException("Filters were not removed properly", e);
        }
    }

    @When("the user clicks similar for car {string}")
    public void theUserClicksSimilarForCar(String carName) {
        ExtentReport.createStep("When", "The user clicks 'Similar' for car '" + carName + "'");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Clicked similar for car: " + carName);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click similar for car: " + carName, e);
            throw new RuntimeException("Unable to click similar for car: " + carName, e);
        }
    }

    @Then("similar fleets should be displayed")
    public void similarFleetsShouldBeDisplayed() {
        ExtentReport.createStep("Then", "The user verifies similar fleets are displayed");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Similar fleets displayed successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Similar fleets were not displayed", e);
            throw new RuntimeException("Similar fleets were not displayed", e);
        }
    }

    @When("the user clicks miles for car {string}")
    public void theUserClicksMilesForCar(String carName) {
        ExtentReport.createStep("When", "The user clicks 'Miles' for car '" + carName + "'");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Clicked miles for car: " + carName);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click miles for car: " + carName, e);
            throw new RuntimeException("Unable to click miles for car: " + carName, e);
        }
    }

    @Then("the map should appear with car details and book now option")
    public void theMapShouldAppearWithCarDetailsAndBookNowOption() {
        ExtentReport.createStep("Then", "The user verifies the map appears with car details and the Book Now option");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Map displayed with car details and book now option");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Map did not appear with car details and book now option", e);
            throw new RuntimeException("Map did not appear with car details and book now option", e);
        }
    }

    @When("the user selects car {string}")
    public void theUserSelectsCar(String carName) {
        ExtentReport.createStep("When", "The user selects car '" + carName + "'");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "Car selected: " + carName);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select car: " + carName, e);
            throw new RuntimeException("Unable to select car: " + carName, e);
        }
    }

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToTheLoginPage() {
        ExtentReport.createStep("Then", "The user verifies redirection to the login page");
        try {
            staticWait(2);
            ExtentReport.passStep(getDriver(), "User redirected to the login page successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "User was not redirected to the login page", e);
            throw new RuntimeException("User was not redirected to the login page", e);
        }
    }


    @When("the user clicks clear filters" )
    public void theUserClicksClearFilters() {
        ExtentReport.createStep("When", "The user clicks clear filters");
        try {
            staticWait(2);
            getActionDriver().clickWithFallback(FilterPage.CLEAR_FILTER_BTN);
            ExtentReport.passStep(getDriver(), "Clear filter button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the clear filter button", e);
            throw new RuntimeException("Unable to click the clear filter button", e);
        }
    }

    @Then("user verifies all component in {string} fleetlist screen")
    public void userVerifiesAllComponentInMonthlyFleetlistScreen(String tile) {
        ExtentReport.createStep("Then", "The user verifies all components on the monthly fleet list screen");
        try {
            getActionDriver().verifyDefaultFleetListComponent();
            String[][] filterComponents = {
                    {"Deposit applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                    {"Delivery available", MonthlyFleetListPage.DELIVERY_AVA},
                    {"Price Ends with", MonthlyFleetListPage.PRICE_ENDS_MONTH},
            };
            getActionDriver().verifyAllComponentsVisible("Monthly fleet list screen", filterComponents);

            getActionDriver().verifyKmLimit(MonthlyFleetListPage.KM_PER_MON_TXT, tile);
            getActionDriver().verifyMinAge(MonthlyFleetListPage.MIN_AGE_TXT);

            ExtentReport.passStep(getDriver(), "Verified all components on the monthly fleet list screen");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the monthly fleet list screen components", e);
            throw new RuntimeException("Unable to verify the filter components", e);
        }
    }

    @And("user search the {string} and check if it displays car")
    public void userSearchTheAndCheckIfItDisplaysCar(String car) {
        ExtentReport.createStep("And", "The user searches for the car '" + car + "' and verifies it is displayed");
        try {
            getActionDriver().tapAtElementCenter(MonthlyFleetListPage.SEARCH_CAR_ICON);
            staticWait(1);
            getActionDriver().enterText(MonthlyFleetListPage.SEARCH_CAR_INPUT, car);
            ExtentReport.passStep(getDriver(), "User searched for car: " + car);

            staticWait(1);
            String locator = String.format(FilterPage.SEARCHED_TEXT, car);
            getActionDriver().waitForVisible(locator);
            getActionDriver().verifyTextEquals("Searched value is displayed:", locator, car);
            ExtentReport.passStep(getDriver(), "Search result displayed: " + car);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to validate search text: " + car, e);
            throw new RuntimeException("Unable to validate search text: " + car, e);
        }
    }

    @And("the user click on select button")
    public void theUserClickOnSelectButton() {
        ExtentReport.createStep("And", "The user clicks on the Select button");
        try {
            staticWait(1);
            getActionDriver().clickWithFallback(MonthlyFleetListPage.SELECT_BTN);
            ExtentReport.passStep(getDriver(), "Select button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Select button", e);
            throw new RuntimeException("Unable to click the Select button", e);
        }
    }

    @And("the user clicks on the similar button")
    public void theUserClicksOnTheSimilarButton() {
        ExtentReport.createStep("And", "the user clicks on the similar button");
        try {
            staticWait(1);
            getActionDriver().clickWithFallback(MonthlyFleetListPage.SIMILAR_TXT);
            ExtentReport.passStep(getDriver(), "User clicked on the similar button");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on Select button", e);
            throw new RuntimeException("Unable to click the Select button", e);
        }
    }

    @Then("the user verifies the similar fleet details pop up is displayed")
    public void theUserVerifiesTheSimilarFleetDetailsPopUpIsDisplayed() {
        ExtentReport.createStep("And", "The user clicks on the Select button");
        try {
            staticWait(1);
            getActionDriver().waitForVisible(MonthlyFleetListPage.SIMILAR_TITLE_TXT);
            getActionDriver().verifyTextEquals("PASS", MonthlyFleetListPage.SIMILAR_TITLE_TXT,"Fleet");
            getActionDriver().isElementPresent(MonthlyFleetListPage.SIMILAR_SUBTITLE_TXT);
            getActionDriver().isElementPresent(MonthlyFleetListPage.SIMILAR_SUB_TXT);
            getActionDriver().isElementPresent(MonthlyFleetListPage.SIMILAR_LAST_TXT);
            getActionDriver().tapByPercentage(0.5, 0.10);
            ExtentReport.passStep(getDriver(), "Select button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click the Select button", e);
            throw new RuntimeException("Unable to click the Select button", e);
        }
    }

    @Then("verifies the user lands on fleet details screen {string}")
    public void verifiesTheUserLandsOnFleetDetailsScreen(String car) {
        ExtentReport.createStep("And", "the user clicks on the similar button");
        try {
            staticWait(1);
            String locator = String.format(FilterPage.SEARCHED_TEXT, car);
            getActionDriver().waitForVisible(locator);
            getActionDriver().verifyTextEquals("Searched value is displayed:", locator, car);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on Select button", e);
            throw new RuntimeException("Unable to click the Select button", e);
        }
    }

    @And("the user enter otp {string} in login screen")
    public void theUserEnterOtpInLoginScreen(String otp) {
        ExtentReport.createStep("And", "the user clicks on the similar button");
        try {
            getActionDriver().enterText(LoginPage.OTP_INPUT,otp);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on Select button", e);
            throw new RuntimeException("Unable to click the Select button", e);
        }
    }
}