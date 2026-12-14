package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FilterPage;
import pages.MonthlyFleetListPage;
import reports.ExtentReport;

import static base.iOSDriverManager.*;

public class FilterSteps {

    @Then("user verifies all component in filter screen")
    public void userVerifiesAllComponentInFilterScreen() {
        ExtentReport.createStep("Then", "The user verifies all components on the filter screen");
        try {
            String[][] filterComponents = {
                    {"Filters Header", FilterPage.FILTERS_HEADER},
                    {"Price Range", FilterPage.PRICE_RANGE_TXT},
                    {"Min Price Field", FilterPage.MIN_PRICE_FIELD},
                    {"Max Price Field", FilterPage.MAX_PRICE_FIELD},
                    {"Categories", FilterPage.CATEGORIES_TXT},
                    {"Deposit", FilterPage.DEPOSIT_TXT},
                    {"Sort", FilterPage.SORT_TXT},
                    {"Brands", FilterPage.BRAND_TXT},
                    {"Brand Search Field", FilterPage.BRAND_SEARCH_FIELD},
                    {"Clear Filter", FilterPage.CLEAR_FILTER_BTN},
                    {"Apply", FilterPage.APPLY_FILTER_BTN},
            };
            getActionDriver().verifyAllComponentsVisible("Filter screen", filterComponents);
            ExtentReport.passStep(getDriver(), "Verified all components on the filter screen");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the filter screen components", e);
            throw new RuntimeException("Unable to verify the filter components", e);
        }
    }

    @When("the user enter price range min {string} and max {string}")
    public void theUserEnterPricerangeMinAndMax(String min, String max) {
        ExtentReport.createStep("When", "The user enters the price range min '" + min + "' and max '" + max + "'");
        try {
            getActionDriver().clearText(FilterPage.MIN_PRICE_FIELD);
            getActionDriver().enterText(FilterPage.MIN_PRICE_FIELD, min);
            getActionDriver().clearText(FilterPage.MAX_PRICE_FIELD);
            getActionDriver().enterText(FilterPage.MAX_PRICE_FIELD, max);
            ExtentReport.passStep(getDriver(), "Entered price range min '" + min + "' and max '" + max + "'");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter the price range min '" + min + "' and max '" + max + "'", e);
            throw new RuntimeException("Unable to enter the price range", e);
        }
    }

    @When("the user select the category {string}")
    public void theUserSelectTheCategory(String category) {
        ExtentReport.createStep("When", "The user selects the category '" + category + "'");
        try {
            String target = "accessibilityid==" + category;
            getActionDriver().scrollStripAndClick(
                    FilterPage.CATEGORY_STRIP, target, "left", 3);
            ExtentReport.passStep(getDriver(), "Category selected: " + category);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select category: " + category, e);
            throw new RuntimeException("Unable to select category: " + category, e);
        }
    }

    @When("the user select the deposit {string}")
    public void theUserSelectTheDeposit(String deposit) {
        ExtentReport.createStep("When", "The user selects the deposit option '" + deposit + "'");
        try {
            getActionDriver().clickWithFallback(String.format(FilterPage.DESPOSIT_OPTION, deposit));
            ExtentReport.passStep(getDriver(), "Deposit option selected: " + deposit);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select the deposit option: " + deposit, e);
            throw new RuntimeException("Unable to select the deposit option: " + deposit, e);
        }
    }

    @When("the user select the sort {string}")
    public void theUserSelectTheSort(String sort) {
        ExtentReport.createStep("When", "The user selects the sort option '" + sort + "'");
        try {
            getActionDriver().clickWithFallback(String.format(FilterPage.SORT_OPTION, sort));
            ExtentReport.passStep(getDriver(), "Sort option selected: " + sort);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select the sort option: " + sort, e);
            throw new RuntimeException("Unable to select the sort option: " + sort, e);
        }
    }

    @And("the user enter the brand {string}")
    public void theUserEnterTheBrand(String brand) {
        ExtentReport.createStep("And", "The user enters the brand '" + brand + "'");
        try {
            getActionDriver().enterText(FilterPage.BRAND_SEARCH_FIELD, brand);
            getActionDriver().clearText(FilterPage.BRAND_SEARCH_FIELD);
            ExtentReport.passStep(getDriver(), "Entered the brand: " + brand);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter the brand: " + brand, e);
            throw new RuntimeException("Unable to enter the brand: " + brand, e);
        }
    }

    @Then("the user verifies the selected filter {string} {string} {string} {string} {string} {string} is applied in fleetlist screen")
    public void theUserVerifiesTheSelectedFilterIsAppliedInFleetlistScreen(String min, String max, String category, String deposit, String sort, String brand) {
        ExtentReport.createStep("Then", "The user verifies the selected filters are applied on the fleet list screen");
        try {
            if (getActionDriver().isElementPresent(MonthlyFleetListPage.NO_CAR_AVA_TXT)) {
                ExtentReport.passStep(getDriver(), "No Cars Available for selected filter");
            }else{
                try {
                    String[][] filterComponents = {
                            {"AED " + min + ".00-" + max + ".00", String.format(FilterPage.PRICE, "AED " + min + ".00-" + max + ".00")},
                            {category,        String.format(FilterPage.CATEGORY_OPTION, category)},
                            {deposit,           String.format(FilterPage.DESPOSIT_OPTION, deposit)},
                            {sort,              String.format(FilterPage.SORT_OPTION, sort)},
                            {brand,            String.format(FilterPage.BRAND_OPTION, brand)},
                    };
                    getActionDriver().verifyStripFiltersPresent("Fleetlist screen", filterComponents);
                    ExtentReport.passStep(getDriver(), "Verified the selected filters are applied on the fleet list screen");
                } catch (Exception e) {
                    ExtentReport.failStep(getDriver(), "Unable to verify the applied filters on the fleet list screen", e);
                    throw new RuntimeException("Unable to verify the filter components", e);
                }
            }
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to verify the selected filters on the fleet list screen", e);
            throw new RuntimeException("User was not verify filter in fleetlist screen", e);
        }
    }

    @And("the user all remove filter in fleetlist screen")
    public void theUserAllRemoveFilterInFleetlistScreen() {
        ExtentReport.createStep("And", "The user removes all filters on the fleet list screen");
        try {
            getActionDriver().removeAllFilterChips(FilterPage.FILTER_CLOSE_ICONS, 10);
            ExtentReport.passStep(getDriver(), "All filters removed");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to remove all filters", e);
            throw new RuntimeException("Unable to remove all filters", e);
        }
    }

    @Then("the user validate the filter match {string}")
    public void theUserValidateTheFilterMatch(String brand) {
        ExtentReport.createStep("Then", "The user validates the applied brand filter matches '" + brand + "'");
        try {
            getActionDriver().verifyTextEquals("Filter matched", String.format(FilterPage.BRAND_OPTION,brand),brand);
            ExtentReport.passStep(getDriver(), "Applied filter matched: " + brand);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Applied filter did not match: " + brand, e);
            throw new RuntimeException("Applied filter did not match: " + brand, e);
        }
    }

    @And("the user clicks on Clear filter button")
    public void theUserClicksOnClearFilterButton() {
        ExtentReport.createStep("And", "The user clicks on the Clear filter button");
        try {
            getActionDriver().clickWithFallback(FilterPage.CLEAR_FILTER_BTN);
            ExtentReport.passStep(getDriver(), "Clear filter button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click on the Clear filter button", e);
            throw new RuntimeException("Unable to click on Apply filter button", e);
        }
    }

}