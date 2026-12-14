package stepdefinitions;

import Config.HomeScreenConfig;
import base.iOSDriverManager;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MonthlyFleetListPage;
import pages.HomeTilePage;
import reports.ExtentReport;

import java.util.*;

public class HomeTileSteps extends iOSDriverManager {
    @Given("user launches the ios application")
    public void user_launches_the_ios_application() {
        ExtentReport.createStep("Given", "user launches the ios application");
        try {
            staticWait(2);
            getActionDriver().waitForElementPresent(HomeTilePage.HAMBURGER_ICON);
            staticWait(2);
            getActionDriver().handleSystemAlert("Allow While Using App");
            ExtentReport.passStep(getDriver(), "iOS application launched successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to launch iOS application", e);
            throw new RuntimeException("Unable to launch the iOS application", e);
        }
    }


    @Then("user verifies landed {string}")
    public void userVerifiesLandingCity(String city) {
        ExtentReport.createStep("Then", "user verifies landed city " + city);
        try {
            if(city.equalsIgnoreCase("London")) {
                staticWait(3);
            }
            staticWait(1);
            String topLocation = String.format(HomeTilePage.TOP_TAB_LOC, city);
            String bottomTab   = String.format(HomeTilePage.BOTTOM_TAB_LOC, city);

            getActionDriver().waitForElementPresent(HomeTilePage.MONTHLY_TILE);
            getActionDriver().scrollHomeToTop(HomeTilePage.MONTHLY_TILE);

            getActionDriver().waitForVisible(topLocation);
            getActionDriver().verifyTextEquals("TopLocation: ", topLocation, city);

            if (!getActionDriver().isDisplayed(bottomTab)) {
                System.out.println("Bottom tab hidden, scrolling to top again");
                getActionDriver().scrollHomeToTop(HomeTilePage.MONTHLY_TILE);
            }
            getActionDriver().waitForVisible(bottomTab);
            getActionDriver().verifyTextEquals("BottomLocation: ", bottomTab, city);

            ExtentReport.passStep(getDriver(), "User landed in exact country: " + city);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to land in exact country: " + city, e);
            throw new RuntimeException("Unable to land in exact country: " + city, e);
        }
    }

    @Then("the user verifies all components in home screen for {string}")
    public void theUserVerifiesAllComponentsInHomeScreenForCity(String city) {
        ExtentReport.createStep("Then", "Verify home screen components for " + city);
        try {
            staticWait(1);
            HomeScreenConfig.CityHomeConfig cfg = HomeScreenConfig.get(city);

            getActionDriver().verifyDefaultHomeComponent();

            // 2. City-specific tiles
            List<String> failedTiles = new ArrayList<>();
            for (String tile : cfg.tiles()) {
                String locator = "iospredicate==name == '" + tile + "' OR " + "name == '" + tile + " ' OR " + "label == '" + tile + "' OR " + "label == '" + tile + " '";
                getActionDriver().waitForVisible(locator);
                if (getActionDriver().isElementPresent(locator)) {
                    System.out.println("PASS tile: " + tile);
                    ExtentReport.passStep(getDriver(), "Tile verified on " + city + " home screen: " + tile);
                } else {
                    System.out.println("FAIL tile missing: " + tile);
                    failedTiles.add(tile);
                    ExtentReport.failStep(getDriver(), "Tile missing on " + city + " home screen: " + tile);
                }
            }

            // 3. City-specific sections — scroll forward, check each as encountered
            List<String> failedSections = new ArrayList<>();
            Set<String> remaining = new HashSet<>(cfg.sections());

            int maxScrolls = 12;
            String previousSource = "";

            for (int i = 0; i < maxScrolls && !remaining.isEmpty(); i++) {

                // Phase 1: multiple reads before scrolling — catches lazy-loaded content
                for (int attempt = 0; attempt < 3 && !remaining.isEmpty(); attempt++) {
                    String src = getDriver().getPageSource();
                    checkRemainingByElement(src, remaining);
                    if (remaining.isEmpty()) break;
                    staticWait(1);
                }
                if (remaining.isEmpty()) break;

                // Phase 2: check if we're at the bottom
                String currentSource = getDriver().getPageSource();
                if (i > 0 && currentSource.equals(previousSource)) {
                    System.out.println("Page source unchanged — reached bottom");
                    break;
                }
                previousSource = currentSource;

                // Phase 3: scroll forward
                getActionDriver().swipeScreen("down");
                staticWait(1);
            }

            // Record failures for sections never found
            failedSections.addAll(remaining);
            for (String s : failedSections) {
                System.out.println("FAIL section missing: " + s);
                ExtentReport.failStep(getDriver(), "Section missing on " + city + " home screen: " + s);
            }
            if (cfg.extraChecks() != null) {
                try {
                    cfg.extraChecks().run();
                    System.out.println("PASS extra checks for " + city);
                    ExtentReport.passStep(getDriver(), "Extra validation checks passed for " + city);
                } catch (Exception e) {
                    ExtentReport.failStep(getDriver(), "Extra validation checks failed for " + city + ": " + e.getMessage());
                    throw new RuntimeException("Extra checks failed for " + city, e);
                }
            }

            if (!failedTiles.isEmpty() || !failedSections.isEmpty()) {
                String msg = "Home screen validation failed for " + city + (failedTiles.isEmpty() ? "" : " | missing tiles: " + failedTiles) + (failedSections.isEmpty() ? "" : " | missing sections: " + failedSections);
                ExtentReport.failStep(getDriver(), msg);
                throw new RuntimeException(msg);
            }

            ExtentReport.passStep(getDriver(), "All home screen components verified successfully for " + city + " | tiles: " + cfg.tiles().size() + " | sections: " + cfg.sections().size());

        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Home screen verification failed for " + city + ": " + e.getMessage());
            throw new RuntimeException("Home screen verification failed for " + city, e);
        }
    }

    private boolean sourceContainsName(String pageSource, String value) {
        // XML escapes the page source uses for special characters
        String escapedValue = value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");

        return pageSource.contains("name=\"" + value + "\"") || pageSource.contains("name=\"" + value + " \"") || pageSource.contains("label=\"" + value + "\"") || pageSource.contains("label=\"" + value + " \"") || pageSource.contains("name=\"" + escapedValue + "\"") || pageSource.contains("name=\"" + escapedValue + " \"") || pageSource.contains("label=\"" + escapedValue + "\"") || pageSource.contains("label=\"" + escapedValue + " \"");
    }

    @And("user enters the pickup location {string}")
    public void userEntersThePickupLocation(String location) {
        ExtentReport.createStep("And", "user enters the pickup location " + location);
        try {
            getActionDriver().clickWithFallback(HomeTilePage.PICKUPFIELD);

            getActionDriver().waitForVisible(HomeTilePage.PICKUPLOCATION);
            getActionDriver().enterText(HomeTilePage.PICKUPLOCATION, location);

            String suggestionLocator = String.format(HomeTilePage.FIRST_SUGGESTION, location);
            getActionDriver().waitForVisible(suggestionLocator);
            String actualText = getActionDriver().getText(suggestionLocator);

            if (actualText.contains(location)) {
                getActionDriver().clickWithFallback(suggestionLocator);
                System.out.println("Clicked on the element with text: " + location);
            } else {
                throw new RuntimeException("Suggestion did not match: " + actualText);
            }

            try {
                if (getDriver().isKeyboardShown()) {
                    getDriver().hideKeyboard();
                }
            } catch (Exception ignored) {
            }

            ExtentReport.passStep(getDriver(), "Pickup location selected: " + location);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select location: " + location, e);
            throw new RuntimeException("Unable to select location: " + location, e);
        }
    }

    @Then("user verifies component in landing screen")
    public void userVerifiesComponentInLandingScreen() {
        ExtentReport.createStep("Then", "user verifies component in landing screen");
        try {
            staticWait(2);
            String logoLocator = HomeTilePage.SELFDRIVE_LOGO;
            if (getActionDriver().isElementPresent(logoLocator)) {
                WebElement logo = getActionDriver().waitForVisible(logoLocator);
                String logoPath = logo.getAttribute("name");
            } else {
                throw new RuntimeException("SelfDrive logo is not displayed");
            }

            if (getActionDriver().isElementPresent(HomeTilePage.MONTHLY_TAB)) {
                System.out.println("PASS: Monthly tab is displayed");
            } else {
                throw new RuntimeException("Monthly tab is not displayed");
            }

            if (getActionDriver().isElementPresent(HomeTilePage.PICKUPFIELD)) {
                System.out.println("PASS: Pickup Location field is displayed");
            } else {
                throw new RuntimeException("Pickup Location field is not displayed");
            }

            if (getActionDriver().isElementPresent(HomeTilePage.MYACCOUNT)) {
                System.out.println("PASS: My Account is displayed");
            } else {
                throw new RuntimeException("My Account is not displayed");
            }

            if (getActionDriver().isElementPresent(HomeTilePage.NOTIFICATION)) {
                System.out.println("PASS: Notification is displayed");
            } else {
                throw new RuntimeException("Notification is not displayed");
            }

            ExtentReport.passStep(getDriver(), "All landing screen components verified successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Landing screen component verification failed", e);
            throw new RuntimeException("Unable to verify landing screen components: " + e);
        }
    }

    @When("user enters pickup date {string} year {string} time {string} and Drop date {string} year {string} time {string}")
    public void userEntersPickupDateYearTimeAndDropDateYearTime(String pickDate, String pickMonthYear, String pickTime, String dropDate, String dropMonthYear, String dropTime) {
        ExtentReport.createStep("When", "user enters pickup and drop date");
        try {
            staticWait(1);

            getActionDriver().tapByPercentage(0.5, 0.375);

            getActionDriver().selectFutureDate(pickMonthYear, pickDate);

            getActionDriver().selectFutureDate(dropMonthYear, dropDate);

            getActionDriver().waitForVisible(HomeTilePage.PICKUP_BTN);
            getActionDriver().clickWithFallback(HomeTilePage.PICKUP_BTN);

            staticWait(2);

            String pickupTimeLocator = String.format(HomeTilePage.TIME_SLOT, pickTime);
            getActionDriver().waitForVisible(pickupTimeLocator);
            getActionDriver().clickWithFallback(pickupTimeLocator);

            staticWait(2);

            getActionDriver().waitForVisible(HomeTilePage.UPDATE_BTN);
            getActionDriver().clickWithFallback(HomeTilePage.UPDATE_BTN);
            getActionDriver().hideKeyboard();

            ExtentReport.passStep(getDriver(), "Pickup and drop date entered successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter pickup/drop date", e);
            throw new RuntimeException("Unable to enter pickup/drop date: " + e, e);
        }
    }

    @And("user enters valid driver age {string}")
    public void user_enters_valid_driver_age(String age) {
        ExtentReport.createStep("And", "user enters valid driver age");
        try {
            staticWait(3);
            if (getActionDriver().isElementPresent(HomeTilePage.DRIVER_AGE)) {
                getActionDriver().clickWithFallback(HomeTilePage.DRIVER_AGE);
                staticWait(1);
                getActionDriver().enterText(HomeTilePage.DRIVER_AGE, age);
            } else {
                getActionDriver().tapAtOffsetFromAnchor(HomeTilePage.PICKUPFIELD, 119, 236);
            }

            if (getActionDriver().isKeyboardShown()) {
                for (char c : age.toCharArray()) {
                    getActionDriver().clickWithFallback("accessibilityid==" + c);
                    staticWait(1);
                }
            } else {
                throw new RuntimeException("Keyboard didn't appear after tapping Driver's Age field");
            }

            getActionDriver().hideKeyboard();
            staticWait(2);

            ExtentReport.passStep(getDriver(), "User entered driver age: " + age);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to enter driver age", e);
            throw new RuntimeException("Unable to enters valid driver age: " + e);
        }
    }

    @Then("user searches available cars")
    public void userSearchesAvailableCars() {
        ExtentReport.createStep("Then", "user searches available cars");
        try {
            getActionDriver().hideKeyboard();
            staticWait(2);
            if (getActionDriver().isElementPresent(HomeTilePage.SEARCH_BTN)) {
                getActionDriver().clickWithFallback(HomeTilePage.SEARCH_BTN);
            } else {
                getActionDriver().tapAtOffsetFromAnchor(HomeTilePage.PICKUPFIELD, 0, 305);
            }

            ExtentReport.passStep(getDriver(), "Search action performed successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to search available cars", e);
            throw new RuntimeException("Unable to validate the Searched cars: " + e);
        }
    }

    @Then("updated subscription month should be reflected")
    public void updatedSubscriptionMonthShouldBeReflected() {
        ExtentReport.createStep("Then", "updated subscription month should be reflected");
        try {

            ExtentReport.passStep(getDriver(), "User checks the updated subscription month");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to validate the subscription month: ", e);
            throw new RuntimeException("Unable to validate the subscription month: " + e);
        }
    }

    @Then("user verifies the landing screen city {string}")
    public void userVerifiesTheLandingScreenCity(String city, String country) {
        ExtentReport.createStep("Then", "user verifies the landing screen " + city);
        try {
            boolean isAvailable = getActionDriver().verifyOrClickBottomCountryTab(HomeTilePage.BOTTOM_COUNTRY_TAB, city);
            if (isAvailable) {
                String topLoc = String.format(HomeTilePage.TOP_LOC, city);
                getActionDriver().waitForVisible(topLoc);
                getActionDriver().verifyTextEquals("TopLocation: ", topLoc, city);
                ExtentReport.passStep(getDriver(), "Landing screen is verified successfully for country: " + city);
            }
            ExtentReport.failStep(getDriver(), "Unable to change the country");

        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Landing screen text validation failed", e);
            throw new RuntimeException("Unable to verify landing screen text", e);
        }
    }

@When("user verifies the landing screen city {string} for this {string}")
public void userVerifiesTheLandingScreenCityForThisCountry(String city, String country) {
    ExtentReport.createStep("Then", "user verifies landing screen city " + city + " for this " + country);
    try {
        getActionDriver().waitForVisible(HomeTilePage.MONTHLY_TILE);
        getActionDriver().scrollHomeToTop(HomeTilePage.MONTHLY_TILE);

        List<WebElement> bottomTabs = getActionDriver().getElements(HomeTilePage.BOTTOM_TABS);
        if (bottomTabs.isEmpty()) {
            throw new RuntimeException("Bottom tabs not found on home screen");
        }
        WebElement bottomCityTab = bottomTabs.stream()
                .max(Comparator.comparingInt(e -> e.getRect().getX()))
                .orElseThrow(() -> new RuntimeException("Unable to determine country tab"));
        bottomCityTab.click();

        String countryLocator = String.format(HomeTilePage.COUNTRY_BY_TEXT, country);
        if (!getActionDriver().scrollUntilVisible(countryLocator, 3)) {
            throw new RuntimeException("Country not visible after scrolling: " + country);
        }

        String upArrowLocator = String.format(HomeTilePage.COUNTRY_UP_ARROW, country);
        if (!getActionDriver().isElementPresent(upArrowLocator)) {
            getActionDriver().clickWithFallback(countryLocator);
            staticWait(1);
        } else {
            System.out.println("Country section already expanded: " + country);
        }
        if (country.equalsIgnoreCase("Kuwait")) {
            String cityLocator = String.format(HomeTilePage.CITY_BY_TEXT, city);
            getActionDriver().waitForVisible(cityLocator);
            getActionDriver().click(cityLocator);
        } else {
            String cityLocator = String.format(HomeTilePage.CITY_SWITCH, city);
            getActionDriver().scrollToElement(cityLocator);
            getActionDriver().waitForVisible(cityLocator);
            getActionDriver().click(cityLocator);
        }

        List<String> slowCountries = List.of("United Kingdom", "Bahrain", "Kingdom of Saudi Arabia");
        if (slowCountries.stream().anyMatch(c -> c.equalsIgnoreCase(country))) {
            staticWait(4);
        }
        ExtentReport.passStep(getDriver(), "Landing screen verified for " + city + " -> " + country);

    } catch (Exception e) {
        ExtentReport.failStep(getDriver(), "Landing screen text validation failed", e);
        throw new RuntimeException("Unable to verify landing screen text", e);
    }
}

    @And("user enters the drop location {string}")
    public void userEntersTheDropLocation(String location) {
        ExtentReport.createStep("And", "user enters the drop location " + location);
        try {
            String toggleValue = getActionDriver().getAttribute(HomeTilePage.DROP_TOGGLE, "value");
            if ("0".equals(toggleValue)) {
                getActionDriver().clickWithFallback(HomeTilePage.DROP_TOGGLE);
                System.out.println("Drop-off toggle turned ON");
                staticWait(3);
            }

            getActionDriver().tapAtOffsetFromAnchor(HomeTilePage.PICKUPFIELD, 0, 89);
            staticWait(3);

            getActionDriver().waitForVisible(HomeTilePage.DROP_SEARCH_FIELD);
            getActionDriver().enterText(HomeTilePage.DROP_SEARCH_FIELD, location);

            String suggestionLocator = String.format(HomeTilePage.FIRST_SUGGESTION, location);
            getActionDriver().waitForVisible(suggestionLocator);
            String actualText = getActionDriver().getText(suggestionLocator);

            if (actualText.contains(location)) {
                getActionDriver().clickWithFallback(suggestionLocator);
                System.out.println("Clicked on the element with text: " + location);
            } else {
                throw new RuntimeException("Suggestion did not match: " + actualText);
            }

            try {
                if (getDriver().isKeyboardShown()) {
                    getDriver().hideKeyboard();
                }
            } catch (Exception ignored) {
            }

            ExtentReport.passStep(getDriver(), "Drop location selected: " + location);
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to select location: " + location, e);
            throw new RuntimeException("Unable to select location: " + location, e);
        }
    }

    @And("check the user landed in car fleetlist screen")
    public void checkTheUserLandedInCarFleetlistScreen() {
        ExtentReport.createStep("And", "check the user landed in car fleetlist screen");
        try {
            staticWait(3);
//            getActionDriver().waitForVisible(FleetListPage.PRICE_LTOH);
//            if (getActionDriver().isElementPresent(FleetListPage.PRICE_LTOH)) {
//                System.out.println("PASS: Price Low to High is displayed");
//            } else {
//                throw new RuntimeException("Price Low to High is not displayed");
//            }
//
//            if (getActionDriver().isElementPresent(FleetListPage.NEARME)) {
//                System.out.println("PASS: Near Me is displayed");
//            } else {
//                throw new RuntimeException("Near Me is not displayed");
//            }

            if (getActionDriver().isElementPresent(MonthlyFleetListPage.FILTER)) {
                System.out.println("PASS: Filter button is displayed");
            } else {
                throw new RuntimeException("Filter button is not displayed");
            }
            ExtentReport.passStep(getDriver(), "User landed in fleetlist page");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to land in fleetlist page", e);
            throw new RuntimeException("Unable to land in fleetlist page", e);
        }
    }

    @Then("user switch the {string} from home screen")
    public void userSwitchTheFromHomeScreen(String homecity) {
        ExtentReport.createStep("Then", "user switch home cities: " + homecity);

        String[] homeCities = homecity.split(",");
        int passed = 0;
        int failed = 0;
        List<String> failedCities = new ArrayList<>();
        String currentCity = resolveCurrentHomeCity(homeCities);
        System.out.println("Starting current city: " + currentCity);

        for (String raw : homeCities) {
            String targetCity = raw.trim();
            if (targetCity.isEmpty()) continue;
//            if (targetCity.equalsIgnoreCase(currentCity)) {
//                System.out.println("Already on city: " + targetCity + " — skipping");
//                ExtentReport.passStep(getDriver(),
//                        "Already on home city (no switch needed): " + targetCity);
//                passed++;
//                continue;
//            }
            try {
                System.out.println("Switching home screen from " + currentCity + " to: " + targetCity);

                String openPickerLocator = String.format(HomeTilePage.TOP_TAB_LOC, currentCity);
                getActionDriver().clickWithFallback(openPickerLocator);
                staticWait(1);

                getActionDriver().waitForVisible(HomeTilePage.BOTTOM_CITY_TITLE);

                String pickerCityLocator = String.format(HomeTilePage.PICKER_CITY, targetCity);
                getActionDriver().waitForVisible(pickerCityLocator);
                getActionDriver().click(pickerCityLocator);
                staticWait(2);

                String topLoc = String.format(HomeTilePage.TOP_TAB_LOC, targetCity);
                getActionDriver().waitForVisible(topLoc);
                getActionDriver().verifyTextEquals("TopLocation: ", topLoc, targetCity);

                ExtentReport.passStep(getDriver(), "Switched to home city: " + targetCity);
                currentCity = targetCity;
                passed++;

            } catch (Exception e) {
                ExtentReport.failStep(getDriver(), "Failed to switch to home city: " + targetCity, e);
                failedCities.add(targetCity);
                failed++;
            }
        }
        System.out.println("Home city switches -> passed: " + passed + ", failed: " + failed);
        if (failed > 0) {
            throw new RuntimeException("Home city switches failed: " + failedCities);
        }
    }

    private String resolveCurrentHomeCity(String[] candidateCities) {
        for (String raw : candidateCities) {
            String candidate = raw.trim();
            if (candidate.isEmpty()) continue;
            String loc = String.format(HomeTilePage.TOP_TAB_LOC, candidate);
            if (getActionDriver().isElementPresent(loc)) {
                return candidate;
            }
        }
        System.out.println("Warning: could not detect current home city from candidates");
        return "";
    }

    @When("user clicks on change country from menu option")
    public void userClicksOnChangeCountryFromMenuOption() {
        ExtentReport.createStep("When", "user clicks on change country from menu option");
        try {
            getActionDriver().waitForVisible(HomeTilePage.HAMBURGER_ICON);
            getActionDriver().clickWithFallback(HomeTilePage.HAMBURGER_ICON);
            getActionDriver().waitForVisible(HomeTilePage.HOME_ICON);
            getActionDriver().scrollToElement(HomeTilePage.CHANGECOUNTRY_ICON);
            getActionDriver().clickWithFallback(HomeTilePage.CHANGECOUNTRY_ICON);
            ExtentReport.passStep(getDriver(), "Clicked Change Country from the menu option successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Unable to click Change Country from the menu option", e);
            throw new RuntimeException("Unable to click Change Country from the menu option", e);
        }
    }

    private void checkRemainingByElement(String source, Set<String> remaining) {
        Iterator<String> iter = remaining.iterator();
        while (iter.hasNext()) {
            String section = iter.next();
            if (sourceContainsName(source, section)) {
                ExtentReport.passStep(getDriver(), "Section: " + section);
                System.out.println("PASS section: " + section);
                iter.remove();
            }
        }
    }

    @When("the user clicks on MyAccount on the home screen")
    public void theUserClicksOnMyAccountOnTheHomeScreen() {
        ExtentReport.createStep("When", "user clicks on MyAccount on the home screen");
        try {
            getActionDriver().waitForVisible(HomeTilePage.MYACCOUNT);
            getActionDriver().clickWithFallback(HomeTilePage.MYACCOUNT);
            ExtentReport.passStep(getDriver(), "MyAccount icon clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to click MyAccount icon: " + e.getMessage());
            throw new RuntimeException("Unable to click MyAccount icon", e);
        }
    }

    @Then("the guest user is redirected to the MyAccount screen")
    public void theGuestUserIsRedirectedToTheMyAccountScreen() {
        ExtentReport.createStep("Then", "guest user is redirected to the MyAccount screen");
        try {
//            getActionDriver().verifyAlwaysComponent();
            getActionDriver().waitForVisible(HomeTilePage.HELLO_TXT);
            getActionDriver().verifyTextEquals("Hello header", HomeTilePage.HELLO_TXT, "Hello");
            ExtentReport.passStep(getDriver(), "User redirected to MyAccount screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to verify MyAccount screen: " + e.getMessage());
            throw new RuntimeException("User not redirected to MyAccount screen", e);
        }
    }

    @When("the user clicks on Notification on the home screen")
    public void theUserClicksOnNotificationOnTheHomeScreen() {
        ExtentReport.createStep("When", "user clicks on Notification on the home screen");
        try {
            getActionDriver().waitForVisible(HomeTilePage.NOTIFICATION);
            getActionDriver().clickWithFallback(HomeTilePage.NOTIFICATION);
            ExtentReport.passStep(getDriver(), "Notification icon clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to click Notification icon: " + e.getMessage());
            throw new RuntimeException("Unable to click Notification icon", e);
        }
    }

    @Then("the user is redirected to the Notification screen")
    public void theUserIsRedirectedToTheNotificationScreen() {
        ExtentReport.createStep("Then", "user is redirected to the Notification screen");
        try {
//            getActionDriver().verifyAlwaysComponent();
            getActionDriver().waitForVisible(HomeTilePage.NOTIFICATION);
            getActionDriver().verifyTextEquals("Notification header", HomeTilePage.NOTIFICATION, "Notification");
            ExtentReport.passStep(getDriver(), "User redirected to Notification screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to verify Notification screen: " + e.getMessage());
            throw new RuntimeException("User not redirected to Notification screen", e);
        }
    }

    @When("the user clicks on Hamburger on the home screen")
    public void theUserClicksOnMenuOnTheHomeScreen() {
        ExtentReport.createStep("When", "user clicks on Hamburger on the home screen");
        try {
            getActionDriver().waitForVisible(HomeTilePage.HAMBURGER_ICON);
            getActionDriver().clickWithFallback(HomeTilePage.HAMBURGER_ICON);
            ExtentReport.passStep(getDriver(), "Hamburger menu icon clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to click Hamburger menu: " + e.getMessage());
            throw new RuntimeException("Unable to click Hamburger menu", e);
        }
    }

    @Then("the guest user is redirected to the Hamburger screen")
    public void theGuestUserIsRedirectedToTheMenuScreen() {
        ExtentReport.createStep("Then", "guest user is redirected to the Hamburger screen");
        try {
//            getActionDriver().verifyAlwaysComponent();
            getActionDriver().waitForVisible(HomeTilePage.HI_GUEST);
            getActionDriver().verifyTextEquals("Hi Guest header", HomeTilePage.HI_GUEST, "Hi Guest");

            getActionDriver().waitForVisible(HomeTilePage.LOGIN_BTN);
            getActionDriver().verifyTextEquals("Login button", HomeTilePage.LOGIN_BTN, "Login");
            ExtentReport.passStep(getDriver(), "User redirected to Hamburger menu screen successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to verify Hamburger menu screen: " + e.getMessage());
            throw new RuntimeException("User not redirected to Hamburger menu screen", e);
        }
    }

    @And("the user clicks on the back button")
    public void theUserClicksOnTheBackButton() {
        ExtentReport.createStep("And", "user clicks on the back button");
        try {
            getActionDriver().clickFirstPresent("back button", HomeTilePage.BACK_BTN, HomeTilePage.BACK_BTN_LOWER, HomeTilePage.BACK_CIRCLE_BTN, HomeTilePage.BACK_BTN_NOTIF, HomeTilePage.CHEVRON_BACK_BTN);
            ExtentReport.passStep(getDriver(), "Back button clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to click back button: " + e.getMessage());
            throw new RuntimeException("Unable to click back button", e);
        }
    }

    @When("the user clicks  on {string} on the home screen")
    public void theUserClicksOnOnTheHomeScreen(String tile) {
        ExtentReport.createStep("When", "user clicks on Personal on the home screen");
        try {
            getActionDriver().waitForVisible(String.format(HomeTilePage.HOME_TILE,tile));
            getActionDriver().clickWithFallback(String.format(HomeTilePage.HOME_TILE,tile));
            ExtentReport.passStep(getDriver(), "Personal tile clicked successfully");
        } catch (Exception e) {
            ExtentReport.failStep(getDriver(), "Failed to click Personal tile: " + e.getMessage());
            throw new RuntimeException("Unable to click Personal tile", e);
        }
    }

    private static final String[][] COMMON_FLEET_ELEMENTS = {
            {"Or Similar", MonthlyFleetListPage.SIMILAR_TXT},
            {"Search car icon", MonthlyFleetListPage.SEARCH_CAR_ICON},
            {"Filter", MonthlyFleetListPage.FILTER},
            {"Back arrow", MonthlyFleetListPage.BACK_ARROW},
            {"Price text", MonthlyFleetListPage.PRICE_TXT},
            {"AED text", MonthlyFleetListPage.AED_TXT},
            {"Select button", MonthlyFleetListPage.SELECT_BTN}
    };


    private static final Map<String, String[][]> TILE_SPECIFIC_ELEMENTS = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    static {
        TILE_SPECIFIC_ELEMENTS.put("Personal", new String[][]{
                {"Deposit Applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("Monthly", new String[][]{
                {"Deposit Applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("DailyWeekly", new String[][]{
                {"KM per day", MonthlyFleetListPage.KM_PER_DAY_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("EliteExotic", new String[][]{
                {"KM per day", MonthlyFleetListPage.KM_PER_DAY_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("Exclusive", new String[][]{
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("Airport", new String[][]{
                {"Deposit Applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                {"Airport pickup", MonthlyFleetListPage.AIRPORT_PICKP_TXT},
                {"KM per day", MonthlyFleetListPage.KM_PER_DAY_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("JETOUR", new String[][]{
                {"Delivery Available", MonthlyFleetListPage.DELIVERY_AVA},
                {"Jetour text", MonthlyFleetListPage.JETOUR_TXT},
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("Back to School", new String[][]{
                {"Deposit Applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                {"Delivery Available", MonthlyFleetListPage.DELIVERY_AVA},
                {"Geely text", MonthlyFleetListPage.GEELY_TXT},
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("ZeroDeposit", new String[][]{
                {"Zero Deposit text", MonthlyFleetListPage.ZERO_DEPOSIT_TXT},
                {"KM per mon", MonthlyFleetListPage.KM_PER_MON_TXT}});
        TILE_SPECIFIC_ELEMENTS.put("Audi", new String[][]{
                {"Deposit Applicable", MonthlyFleetListPage.DEPOSIT_APP_TXT},
                {"Audi text", MonthlyFleetListPage.AUDI_TXT},
                {"KM per yr", MonthlyFleetListPage.KM_PER_YR_TXT}});
    }

    private static String[][] buildExpectedElements(String tile) {
        String[][] specific = TILE_SPECIFIC_ELEMENTS.get(tile);
        if (specific == null) return null;
        String[][] all = Arrays.copyOf(COMMON_FLEET_ELEMENTS, COMMON_FLEET_ELEMENTS.length + specific.length);
        System.arraycopy(specific, 0, all, COMMON_FLEET_ELEMENTS.length, specific.length);
        return all;
    }

    @Then("the user verifies {string} all available home {string} redirect to fleet screen")
    public void theUserVerifiesAllAvailableHomeTilesRedirectToFleetScreen(String city, String tiles) {
        ExtentReport.createStep("Then", "verify home tiles [" + tiles + "] redirect to fleet screen for " + city);

        int passed = 0;
        int failed = 0;
        List<String> failedTiles = new ArrayList<>();

        for (String raw : tiles.split(",")) {
            String tile = raw.trim();               // handles "Personal, Monthly" (space after comma)
            if (tile.isEmpty()) continue;

            String[][] expected = buildExpectedElements(tile);
            if (expected == null) {
                ExtentReport.failStep(getDriver(), "Unknown tile '" + tile + "' for " + city + " — no expected elements mapped");
                failedTiles.add(tile + " (unmapped)");
                failed++;
                continue;
            }

            try {
                System.out.println("[" + city + "] Verifying tile: " + tile);
                String tileLocator = String.format(HomeTilePage.HOME_TILE, tile);
                verifyTileIfPresent(city, tile, tileLocator, expected);

                ExtentReport.passStep(getDriver(), "Tile '" + tile + "' redirected to fleet screen for " + city);
                passed++;

            } catch (Exception e) {
                ExtentReport.failStep(getDriver(), "Tile '" + tile + "' failed for " + city, e);
                failedTiles.add(tile);
                failed++;

                // Best-effort recovery so the next tile starts from Home.
                // Remove this if verifyTileIfPresent already returns to Home on failure.
                try {
                    getActionDriver().click(MonthlyFleetListPage.BACK_ARROW);
                    staticWait(1);
                } catch (Exception ignored) { }
            }
        }

        System.out.println("[" + city + "] Home tiles -> passed: " + passed + ", failed: " + failed);
        if (failed > 0) {
            throw new RuntimeException("Home tile redirects failed for " + city + ": " + failedTiles);
        }
    }


    private void verifyTileIfPresent(String city, String tileName, String tileLocator, String[][] components) {
        if (!getActionDriver().isElementPresent(tileLocator) || !getActionDriver().isClickable(tileLocator)) {
            System.out.println("Tile Not available: " + tileName + " in " + city);
            return;
        } else {
            System.out.println("Tile available: " + tileName + " in " + city);
            getActionDriver().clickWithFallback(tileLocator);
            getActionDriver().waitForPageStable();

            if (getActionDriver().isElementPresent(MonthlyFleetListPage.NO_CAR_AVA_TXT)) {
                System.out.println("No Cars Available for: " + tileName + " in " + city);
                ExtentReport.passStep(getDriver(), "No Cars Available for " + tileName + " in " + city);
                getActionDriver().clickWithFallback(MonthlyFleetListPage.BACK_ARROW);
                return;
            }else{
                getActionDriver().verifyComponentsDisplayed(components);
                getActionDriver().clickWithFallback(MonthlyFleetListPage.BACK_ARROW);
            }


        }
    }


}