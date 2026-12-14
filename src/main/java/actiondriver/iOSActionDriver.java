package actiondriver;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.*;
import pages.MonthlyFleetListPage;
import pages.HomeTilePage;
import reports.ExtentReport;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.*;
import org.testng.Assert;
import static base.iOSDriverManager.*;
import java.util.Collections;

public class iOSActionDriver {

    private IOSDriver driver;
    private WebDriverWait wait;
    private static Properties properties;

    public static final String FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/config.properties";

    public iOSActionDriver(IOSDriver driver) {
        this.driver = driver;
        loadConfig();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= CONFIG =================
    public static void loadConfig() {
        if (properties != null) return;
        try {
            properties = new Properties();
            FileInputStream input = new FileInputStream(FILE_PATH);
            properties.load(input);
            input.close();
        } catch (Exception e) {
            throw new RuntimeException("Unable to load config", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    // ================= LOCATOR =================
    public By getElementBy(String locator) {
        String[] split = locator.split("==", 2);
        if (split.length < 2) {
            throw new IllegalArgumentException("Invalid locator: " + locator);
        }
        String type = split[0].trim().toLowerCase();
        String value = split[1].trim();
//        System.out.println("PARSED LOCATOR VALUE=[" + value + "]");
        switch (type) {
            case "id":
                return By.id(value);
            case "xpath":
                return By.xpath(value);
            case "classname":
            case "class":
            case "class name":
                return By.className(value);
            case "accessibilityid":
                return AppiumBy.accessibilityId(value);
            case "iospredicate":
                return AppiumBy.iOSNsPredicateString(value);
            case "iosclasschain":
                return AppiumBy.iOSClassChain(value);
            default:
                throw new IllegalArgumentException("Invalid locator type: " + locator);
        }
    }

    public WebElement getElement(String locator) {
        return driver.findElement(getElementBy(locator));
    }

    public List<WebElement> getElements(String locator) {
        try {
            return driver.findElements(getElementBy(locator));
        } catch (Exception e) {
            throw new RuntimeException("Elements not found: " + locator, e);
        }
    }

    // ================= ACTIONS =================

    public void click(String locator) {
        wait.until(ExpectedConditions.elementToBeClickable(getElementBy(locator))).click();
    }

    public void clickWithFallback(String locator) {
        try {
            WebElement element = waitForVisible(locator);
            if (element.isDisplayed() && element.isEnabled()) {
                element.click();
            } else {
                throw new RuntimeException("Element is either not displayed or not enabled: " + locator);
            }
        } catch (Exception e1) {
            try {
                WebElement element = waitForVisible(locator);
                Map<String, Object> params = new HashMap<>();
                params.put("elementId", ((org.openqa.selenium.remote.RemoteWebElement) element).getId());
                driver.executeScript("mobile: tap", params);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to click or tap element: " + locator, e2);
            }
        }
    }

    public void clickFirstElementInList(String locator) {
        try {
            List<WebElement> elements = getElements(locator);

            if (elements.size() > 0) {
                elements.get(0).click();
            } else {
                throw new RuntimeException("No elements found for the given locator: " + locator);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to click on the first element in the list", e);
        }
    }

    public void enterText(String locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(getElementBy(locator)));
        el.clear();
        el.sendKeys(value);
        hideKeyboard();
    }

    public void clearText(String locator) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(getElementBy(locator)));
        el.clear();
    }

    public boolean isDisplayed(String locator) {
        try {
            waitForVisible(locator).isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ================= Text Methods =================

    public String getText(String locator) {
        try {
            WebElement element = waitForVisible(locator);
            String text = element.getText();
            if (text != null && !text.trim().isEmpty()) {
                return text.trim();
            }

            String label = element.getAttribute("label");
            if (label != null && !label.trim().isEmpty()) {
                return label.trim();
            }

            String name = element.getAttribute("name");
            if (name != null && !name.trim().isEmpty()) {
                return name.trim();
            }

            String value = element.getAttribute("value");
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
            return "";
        } catch (Exception e) {
            throw new RuntimeException("Unable to get text on: " + locator, e);
        }
    }

    public String getChildTextFromElement(String locator) {
        try {
            WebElement parent = waitForVisible(locator);
            List<WebElement> texts = parent.findElements(By.className("XCUIElementTypeStaticText"));

            for (WebElement textElement : texts) {
                String text = textElement.getText();

                if (text == null || text.trim().isEmpty()) {
                    text = textElement.getAttribute("label");
                }
                if (text == null || text.trim().isEmpty()) {
                    text = textElement.getAttribute("name");
                }
                if (text == null || text.trim().isEmpty()) {
                    text = textElement.getAttribute("value");
                }

                if (text != null && !text.trim().isEmpty()) {
                    return text.trim();
                }
            }

            return "";
        } catch (Exception e) {
            throw new RuntimeException("Unable to get child text from element: " + locator, e);
        }
    }

    public boolean verifyOrClickBottomCountryTab(String locator, String expectedCountry) {
        try {
            String actualCountry = getChildTextFromElement(locator);

            if (actualCountry.equalsIgnoreCase(expectedCountry.trim())) {
                System.out.println("Country already selected: " + actualCountry);
                return true; // Country is already selected
            } else {
                clickWithFallback(locator);
                System.out.println("Country changed. Actual: " + actualCountry + " | Expected: " + expectedCountry);
                return false; // Country changed
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to verify/click bottom country tab", e);
        }
    }

    public void verifyTextEquals(String text, String locator, String expected) {
        try {
            String actual = getText(locator);
            boolean status = actual.trim().equals(expected.trim());
            if (status) {
                System.out.println(text + ": PASS : Expected = " + expected + " | Actual = " + actual);
                ExtentReport.passStep(getDriver(), "Text matched successfully. Expected: " + expected + " | Actual: " + actual);
            } else {
                System.out.println(text + ": FAIL : Expected = " + expected + " | Actual = " + actual);
                ExtentReport.failStep(getDriver(), "Text not matched. Expected: " + expected + " | Actual: " + actual);
            }
            Assert.assertEquals(actual.trim(), expected.trim(), "Compared texts are not same");

        } catch (Exception e) {
            throw new RuntimeException("Compared texts are not same for locator: " + locator, e);
        }
    }

    public void verifyTextContains(String locator, String expectedText) {
        try {
            String actual = getText(locator);
            boolean status = actual.toLowerCase().contains(expectedText.toLowerCase());
            if (status) {
                System.out.println("PASS : Expected text found = " + expectedText + " | Actual = " + actual);
                ExtentReport.passStep(getDriver(),
                        "Text contains validation passed. Expected text: " + expectedText + " | Actual: " + actual);
            } else {
                System.out.println("FAIL : Expected text not found = " + expectedText + " | Actual = " + actual);
                ExtentReport.failStep(getDriver(), "Text contains validation failed. Expected text: " + expectedText + " | Actual: " + actual);
            }
            Assert.assertTrue(actual.toLowerCase().contains(expectedText.toLowerCase()), "Expected text not found in actual text");

        } catch (Exception e) {
            throw new RuntimeException("Text contains validation failed for locator: " + locator, e);
        }
    }

    // ================= Wait Methods =================

    public List<WebElement> waitForVisibleList(String locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for visible elements: " + locator, e);
        }
    }

    public WebElement waitForVisible(String locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for visible element: " + locator, e);
        }
    }


    public WebElement waitForClickable(String locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for clickable element: " + locator, e);
        }
    }

    public void waitForVisibleAttribute(String locator, String attributeName) {
        try {
            wait.until(driver -> {
                WebElement element = getElement(locator);
                String attrValue = element.getAttribute(attributeName);
                return attrValue != null && !attrValue.trim().isEmpty();
            });
        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to wait for visible attribute '" + attributeName + "' on: " + locator, e);
        }
    }

    public void waitForInvisibility(String locator) {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for invisibility of element: " + locator, e);
        }
    }

    public void waitForElementPresent(String locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for presence of element: " + locator, e);
        }
    }

    public WebElement waitForScreenToLoad(String locator, int timeout) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return customWait.until(ExpectedConditions.visibilityOfElementLocated(getElementBy(locator)));
        } catch (Exception e) {
            throw new RuntimeException("Unable to wait for screen to load using locator: " + locator, e);
        }
    }

    // ================= MOBILE =================

    public void swipeUp() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "up");
            driver.executeScript("mobile: swipe", params);
        } catch (Exception e) {
            throw new RuntimeException("Unable to swipe up", e);
        }
    }

    public void swipeDown() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            driver.executeScript("mobile: swipe", params);
        } catch (Exception e) {
            throw new RuntimeException("Unable to swipe down", e);
        }
    }

    public void hideKeyboard() {
        try {
            // Method 1: Use native iOS hideKeyboard with multiple key attempts
            driver.hideKeyboard();
        } catch (Exception e1) {
            try {
                // Method 2: Try common iOS keyboard dismiss buttons
                String[] keys = {"Done", "Search", "Go", "Return", "return", "Cancel"};
                for (String key : keys) {
                    try {
                        List<WebElement> btns = driver.findElements(AppiumBy.accessibilityId(key));
                        if (!btns.isEmpty() && btns.get(0).isDisplayed()) {
                            btns.get(0).click();
                            return;
                        }
                    } catch (Exception ignored) {
                    }
                }
            } catch (Exception e2) {
                try {
                    // Method 3: Tap outside the keyboard area
                    Dimension size = driver.manage().window().getSize();
                    Map<String, Object> params = new HashMap<>();
                    params.put("x", size.width / 2);
                    params.put("y", size.height / 8);
                    driver.executeScript("mobile: tap", params);
                } catch (Exception ignored) {
                }
            }
        }
    }

    // ================= Scroll Methods =================
    public WebElement scrollToElement(String locator) {
        By by = getElementBy(locator);
        int maxScrolls = 2;

        for (int i = 0; i < maxScrolls; i++) {
            List<WebElement> elements = driver.findElements(by);

            if (!elements.isEmpty()) {
                WebElement element = elements.get(0);
                try {
                    Rectangle rect = element.getRect();
                    Dimension screenSize = driver.manage().window().getSize();
                    // Check element is within visible viewport (not just in DOM)
                    if (rect.getY() >= 0
                            && rect.getY() + rect.getHeight() <= screenSize.getHeight()
                            && rect.getHeight() > 0) {
                        return element;
                    }
                } catch (Exception e) {
                    if (element.isDisplayed()) return element;
                }
            }

            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            driver.executeScript("mobile: scroll", params);
        }
        throw new RuntimeException("Element not found after " + maxScrolls + " scrolls: " + locator);
    }

    public void scrollAndClick(String locator) {
        WebElement element = scrollToElement(locator);
        element.click();
    }

    public void scrollToVisibleByName(String elementName) {
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "down");
        params.put("predicateString", "name == '" + elementName + "'");
        driver.executeScript("mobile: scroll", params);
    }

    public void scrollToVisibleAndClickByName(String elementName) {
        scrollToVisibleByName(elementName);
        driver.findElement(AppiumBy.iOSNsPredicateString("name == '" + elementName + "'")).click();
    }

    // ================= Scroll Home To Top (shows bottom tabs) =================
    public void scrollHomeToTop(String topAnchorLocator) {
        Dimension size = driver.manage().window().getSize();
        int x     = size.getWidth() / 2;
        int fromY = (int) (size.getHeight() * 0.35);
        int toY   = (int) (size.getHeight() * 0.80);

        for (int i = 0; i < 5; i++) {
            if (isTopAnchorOnScreen(topAnchorLocator)) {
                staticWait(1);   // let the bottom tabs finish showing
                return;
            }
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, fromY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), x, toY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
            staticWait(1);
        }
        throw new RuntimeException("Home screen did not reach top after 5 swipes: " + topAnchorLocator);
    }

    private boolean isTopAnchorOnScreen(String locator) {
        try {
            List<WebElement> els = driver.findElements(getElementBy(locator));
            if (els.isEmpty()) {
                return false;
            }
            Rectangle r = els.get(0).getRect();
            return r.getY() >= 0 && r.getHeight() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    // ================= Scroll Till Bottom =================

    public void scrollTillBottom() {
        try {
            int maxScrolls = 1;
            String previousPageSource = "";
            for (int i = 0; i < maxScrolls; i++) {
                String currentPageSource = driver.getPageSource();

                if (currentPageSource.equals(previousPageSource)) {
                    break;
                }
                previousPageSource = currentPageSource;
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "down");
                driver.executeScript("mobile: scroll", params);
                staticWait(1);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to scroll till bottom", e);
        }
    }

    // ================= Horizontal Strip Scroll =================

    /**
     * Single horizontal swipe confined to a given pixel band (keeps the gesture
     * inside one horizontal strip so it doesn't trigger page vertical scroll).
     */
    private void performHorizontalSwipe(int fromX, int toX, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), fromX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), toX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    /**
     * Present AND on-screen on BOTH axes (correct for a horizontal strip),
     * and not marked visible="false". Returns the element when on-screen, else null.
     * Reuses getElementBy so it supports all locator prefixes (accessibilityid, xpath, etc.).
     *
     * NOTE: This differs from isElementVisibleInViewport, which only checks the Y axis
     * and is intended for vertical scrolling. A horizontal strip needs the X check too.
     */
    private WebElement findOnScreen(String targetLocator) {
        List<WebElement> els = driver.findElements(getElementBy(targetLocator));
        if (els.isEmpty()) return null;

        WebElement el = els.get(0);
        Rectangle r;
        try {
            r = el.getRect();
        } catch (Exception e) {
            return null; // stale / not laid out
        }

        Dimension screen = driver.manage().window().getSize();
        int cx = r.getX() + r.getWidth() / 2;
        int cy = r.getY() + r.getHeight() / 2;

        boolean centreOnScreen = cx >= 0 && cx <= screen.getWidth()
                && cy >= 0 && cy <= screen.getHeight();
        if (!centreOnScreen) return null;

        // XCUITest exposes "visible"; if present and explicitly "false", treat as off-screen.
        String visible = el.getAttribute("visible");
        if ("false".equalsIgnoreCase(visible)) return null;

        return el;
    }

    /**
     * Horizontally scroll inside the strip until the target is on-screen.
     *
     * @param stripLocator  the horizontal scroll container (e.g. the XCUIElementTypeScrollView)
     * @param targetLocator the element to reveal (e.g. accessibilityid==Compact SUV)
     * @param direction     "left"  = drag left  -> reveals items on the RIGHT
     *                      "right" = drag right -> reveals items on the LEFT
     * @param maxSwipes     max swipes before giving up
     * @return the on-screen WebElement, or null if not revealed within maxSwipes
     */
    public WebElement scrollStripToElement(String stripLocator, String targetLocator,
                                           String direction, int maxSwipes) {
        WebElement already = findOnScreen(targetLocator);
        if (already != null) return already;

        WebElement strip = waitForVisible(stripLocator);
        Rectangle r = strip.getRect();

        // Lock Y to the strip's vertical centre; keep X within the strip's width
        int swipeY = r.getY() + r.getHeight() / 2;
        int rightX = r.getX() + (int) (r.getWidth() * 0.90);
        int leftX  = r.getX() + (int) (r.getWidth() * 0.10);

        int fromX, toX;
        if ("left".equalsIgnoreCase(direction)) {
            fromX = rightX; toX = leftX;       // drag left -> reveal right-side items
        } else if ("right".equalsIgnoreCase(direction)) {
            fromX = leftX;  toX = rightX;      // drag right -> reveal left-side items
        } else {
            throw new IllegalArgumentException("direction must be 'left' or 'right': " + direction);
        }

        String lastSource = "";
        for (int i = 0; i < maxSwipes; i++) {
            performHorizontalSwipe(fromX, toX, swipeY);
            staticWait(1);

            WebElement onScreen = findOnScreen(targetLocator);
            System.out.println("[strip] swipe#" + i + " onScreen=" + (onScreen != null));
            if (onScreen != null) return onScreen;

            // stop early if the strip can no longer scroll
            String src = driver.getPageSource();
            if (src.equals(lastSource)) {
                System.out.println("[strip] page source unchanged, stopping at swipe#" + i);
                break;
            }
            lastSource = src;
        }
        return null;
    }

    /**
     * Scroll the strip to the target and tap it.
     * Reuses tapByCoordinates(); no second waitForVisible -> no visibility-disagreement timeout.
     */
    public void scrollStripAndClick(String stripLocator, String targetLocator,
                                    String direction, int maxSwipes) {
        WebElement el = scrollStripToElement(stripLocator, targetLocator, direction, maxSwipes);
        if (el == null) {
            throw new RuntimeException("Element not found in strip after " + maxSwipes
                    + " swipes: " + targetLocator);
        }
        try {
            el.click(); // W3C element click; works once the chip is on-screen
        } catch (Exception clickEx) {
            Rectangle r = el.getRect();
            tapByCoordinates(r.getX() + r.getWidth() / 2, r.getY() + r.getHeight() / 2);
        }
    }


    public void verifyStripComponentsVisible(String screenName, String stripLocator,
                                             String[][] components, int maxSwipes) {
        for (String[] comp : components) {
            String name = comp[0];
            String locator = comp[1];
            WebElement el = scrollStripToElement(stripLocator, locator, "left", maxSwipes);
            if (el != null) {
                System.out.println("PASS: " + name + " on " + screenName);
                ExtentReport.passStep(getDriver(), name + " filter chip is visible on " + screenName);
            } else {
                System.out.println("FAIL: " + name + " missing on " + screenName);
                ExtentReport.failStep(getDriver(), name + " filter chip is NOT visible on " + screenName);
            }
        }
    }
    public long measureLaunchTime(String locator) {
        try {
            driver.terminateApp("com.selfdrive.ios");
            long start = System.currentTimeMillis();
            driver.activateApp("com.selfdrive.ios");
            waitForVisible(locator);
            long end = System.currentTimeMillis();
            long launchTime = end - start;
            System.out.println("Cold Launch Time = " + launchTime + " ms");
            return launchTime;
        } catch (Exception e) {
            throw new RuntimeException("Unable to measure launch time", e);
        }
    }

    // ================= iOS Specific Helpers =================

    public boolean isElementPresent(String locator) {
        try {
            List<WebElement> elements = getElements(locator);
            return !elements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
    // ================= Coordinate-Based Tap Methods =================

    /**
     * Tap at exact pixel coordinates on the screen.
     * Use when an element is not accessible via locators but you know its position.
     *
     * @param x absolute x coordinate
     * @param y absolute y coordinate
     */
    public void tapByCoordinates(int x, int y) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("x", x);
            params.put("y", y);
            driver.executeScript("mobile: tap", params);
        } catch (Exception e) {
            throw new RuntimeException("Unable to tap at coordinates: (" + x + ", " + y + ")", e);
        }
    }


    public void tapByPercentage(double xPercent, double yPercent) {
        try {
            if (xPercent < 0 || xPercent > 1 || yPercent < 0 || yPercent > 1) {
                throw new IllegalArgumentException("Percentages must be between 0.0 and 1.0");
            }
            Dimension size = driver.manage().window().getSize();
            int x = (int) (size.getWidth() * xPercent);
            int y = (int) (size.getHeight() * yPercent);
            tapByCoordinates(x, y);
        } catch (Exception e) {
            throw new RuntimeException("Unable to tap by percentage: (" + xPercent + ", " + yPercent + ")", e);
        }
    }

    public void tapAtElementCenter(String locator) {
        try {
            WebElement element = waitForVisible(locator);
            Rectangle rect = element.getRect();
            int centerX = rect.getX() + rect.getWidth() / 2;
            int centerY = rect.getY() + rect.getHeight() / 2;
            tapByCoordinates(centerX, centerY);
        } catch (Exception e) {
            throw new RuntimeException("Unable to tap at element center: " + locator, e);
        }
    }


    public void tapRelativeToElement(String anchorLocator, int offsetX, int offsetY) {
        try {
            WebElement anchor = waitForVisible(anchorLocator);
            Rectangle rect = anchor.getRect();
            int anchorCenterX = rect.getX() + rect.getWidth() / 2;
            int anchorCenterY = rect.getY() + rect.getHeight() / 2;
            int targetX = anchorCenterX + offsetX;
            int targetY = anchorCenterY + offsetY;
            tapByCoordinates(targetX, targetY);
        } catch (Exception e) {
            throw new RuntimeException("Unable to tap relative to element: " + anchorLocator, e);
        }
    }


    public Dimension getScreenSize() {
        return driver.manage().window().getSize();
    }

    // ================= Calendar/Date Picker Helpers =================
    public void selectFutureDate(String monthYear, String date) {
        if (!isMonthVisibleOnScreen(monthYear)) {
            scrollDownToMonth(monthYear);
        }
        staticWait(1);
        scrollDownToDate(monthYear, date);
        clickDateInMonth(monthYear, date);
    }

    public void scrollDownToMonth(String monthYear) {
        int maxScrolls = 40;

        for (int i = 0; i < maxScrolls; i++) {
            if (isMonthVisibleOnScreen(monthYear)) {
                return;
            }
            scrollCalendarDownSmall();
            staticWait(1);
        }
        throw new RuntimeException("Month not found after " + maxScrolls + " scrolls: " + monthYear);
    }

    public void scrollDownToDate(String monthYear, String date) {
        String xpath = "(//XCUIElementTypeStaticText[@name='" + monthYear + "']"
                + "/following::XCUIElementTypeStaticText[@name='" + date + "'])[1]";
        String locator = "xpath==" + xpath;

        int maxScrolls = 20;
        Dimension screenSize = driver.manage().window().getSize();

        for (int i = 0; i < maxScrolls; i++) {
            List<WebElement> elements = driver.findElements(getElementBy(locator));

            if (!elements.isEmpty()) {
                WebElement dateElement = elements.get(0);
                try {
                    Rectangle rect = dateElement.getRect();
                    int y = rect.getY();

                    int safeTop = (int) (screenSize.getHeight() * 0.20);
                    int safeBottom = (int) (screenSize.getHeight() * 0.80);

                    if (y >= safeTop && y <= safeBottom) {
                        return;
                    }
                } catch (Exception e) {
                }
            }
            scrollCalendarDownSmall();
            staticWait(1);
        }
        throw new RuntimeException("Date " + date + " in " + monthYear + " not visible after " + maxScrolls + " scrolls");
    }
    public boolean scrollUntilVisible(String locator, int maxSwipes) {
        try {
            By by = getElementBy(locator);
            for (int i = 0; i < maxSwipes; i++) {
                List<WebElement> elements = driver.findElements(by);
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0);
                    Rectangle rect = element.getRect();
                    Dimension screen = driver.manage().window().getSize();
                    int elementTop = rect.getY();
                    int elementBottom = rect.getY() + rect.getHeight();
                    int screenTop = 0;
                    int screenBottom = screen.getHeight();
                    boolean visible = elementTop >= screenTop && elementBottom <= screenBottom && rect.getHeight() > 0;
                    if (visible) {
                        System.out.println("Element is visible: " + locator);
                        return true;
                    }
                }
                System.out.println("Element not visible. Swiping down. Attempt: " + (i + 1) + "/" + maxSwipes);
                swipeScreen("down");
                staticWait(1);
            }
            List<WebElement> finalElements = driver.findElements(by);
            if (!finalElements.isEmpty()) {
                WebElement element = finalElements.get(0);
                Rectangle rect = element.getRect();
                Dimension screen = driver.manage().window().getSize();
                boolean visible = rect.getY() >= 0 && rect.getY() + rect.getHeight() <= screen.getHeight() && rect.getHeight() > 0;
                if (visible) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Unable to scroll until element is visible: " + locator, e);
        }
    }

    public void scrollUntilVisibleAndClick(String locator, int maxSwipes) {
        boolean visible = scrollUntilVisible(locator, maxSwipes);
        if (!visible) {
            throw new RuntimeException("Element not visible after " + maxSwipes + " swipes: " + locator);
        }
        click(locator);
    }

    public void scrollCalendarDownSmall() {
        try {
            Dimension size = driver.manage().window().getSize();
            int centerX = size.getWidth() / 2;

            int fromY = (int) (size.getHeight() * 0.70);
            int toY = (int) (size.getHeight() * 0.45);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(), centerX, fromY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(400),
                    PointerInput.Origin.viewport(), centerX, toY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));
        } catch (Exception e) {
            throw new RuntimeException("Unable to scroll calendar", e);
        }
    }

    public boolean isElementVisibleInViewport(String locator) {
        try {
            List<WebElement> elements = driver.findElements(getElementBy(locator));
            if (elements.isEmpty()) return false;
            WebElement el = elements.get(0);
            Rectangle rect = el.getRect();
            Dimension screenSize = driver.manage().window().getSize();
            return rect.getY() >= 0
                    && rect.getY() + rect.getHeight() <= screenSize.getHeight()
                    && rect.getHeight() > 0
                    && rect.getWidth() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickDateInMonth(String monthYear, String date) {
        try {
            String xpath = "(//XCUIElementTypeStaticText[@name='" + monthYear + "']"
                    + "/following::XCUIElementTypeStaticText[@name='" + date + "'])[1]";
            String locator = "xpath==" + xpath;

            waitForVisible(locator);

            tapAtElementCenter(locator);
        } catch (Exception e) {
            throw new RuntimeException("Unable to click date " + date + " in " + monthYear, e);
        }
    }

    public boolean isMonthVisibleOnScreen(String monthYear) {
        try {
            String locator = "xpath==//XCUIElementTypeStaticText[@name='" + monthYear + "']";
            List<WebElement> elements = driver.findElements(getElementBy(locator));

            if (elements.isEmpty()) {
                return false;
            }

            WebElement monthElement = elements.get(0);
            Rectangle rect = monthElement.getRect();
            Dimension screenSize = driver.manage().window().getSize();

            return rect.getY() > 0
                    && rect.getY() < screenSize.getHeight()
                    && rect.getHeight() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    // ================= Text Entry with Coordinate Fallback =================

    public void enterTextWithFallback(String primaryLocator, String anchorLocator,
                                      int offsetX, int offsetY, String text) {
        try {

            if (isElementPresent(primaryLocator)) {
                clickWithFallback(primaryLocator);
                staticWait(1);
                enterText(primaryLocator, text);
                return;
            }

            tapAtOffsetFromAnchor(anchorLocator, offsetX, offsetY);
            staticWait(3);
            if (isElementPresent(primaryLocator)) {
                enterText(primaryLocator, text);
            } else if (isKeyboardShown()) {
                typeViaKeyboardTaps(text);
            } else {
                throw new RuntimeException("Neither keyboard opened nor field became accessible. Tap may have missed.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to enter text '" + text + "' using primary locator: " + primaryLocator, e);
        }
    }

    public void tapAtOffsetFromAnchor(String anchorLocator, int offsetX, int offsetY) {
        try {
            WebElement anchor = waitForVisible(anchorLocator);
            Rectangle rect = anchor.getRect();
            int anchorCenterX = rect.getX() + rect.getWidth() / 2;
            int anchorCenterY = rect.getY() + rect.getHeight() / 2;
            int targetX = anchorCenterX + offsetX;
            int targetY = anchorCenterY + offsetY;
            tapByCoordinates(targetX, targetY);
        } catch (Exception e) {
            throw new RuntimeException("Unable to tap at offset from anchor: " + anchorLocator, e);
        }
    }

    public void typeViaKeyboardTaps(String text) {
        try {
            if (!isKeyboardShown()) {
                throw new RuntimeException("Keyboard is not shown - cannot type via keyboard taps");
            }
            for (char c : text.toCharArray()) {
                String keyLocator = "accessibilityid==" + c;
                if (isElementPresent(keyLocator)) {
                    clickWithFallback(keyLocator);
                    staticWait(1);
                } else {
                    throw new RuntimeException("Keyboard key not found: " + c);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to type via keyboard taps: " + text, e);
        }
    }

    public void clickWithCoordinateFallback(String primaryLocator, String anchorLocator,
                                            int offsetX, int offsetY) {
        try {
            if (isElementPresent(primaryLocator)) {
                clickWithFallback(primaryLocator);
            } else {
                tapAtOffsetFromAnchor(anchorLocator, offsetX, offsetY);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to click with fallback: " + primaryLocator, e);
        }
    }

    public void dismissKeyboardAndOverlays() {
        hideKeyboard();
        try {
            Dimension size = driver.manage().window().getSize();
            tapByCoordinates(size.width / 2, 100);
        } catch (Exception ignored) {
        }
    }

    public void waitForPageStable() {
        try {
            String previousSource = "";
            int stableCount = 0;
            for (int i = 0; i < 10; i++) {
                String currentSource = driver.getPageSource();
                if (currentSource.equals(previousSource)) {
                    stableCount++;
                    if (stableCount >= 2) return;
                } else {
                    stableCount = 0;
                }
                previousSource = currentSource;
                Thread.sleep(500);
            }
        } catch (Exception ignored) {
        }
    }

    public void printPageSource() {
        System.out.println("========== PAGE SOURCE ==========");
        System.out.println(driver.getPageSource());
        System.out.println("=================================");
    }

    public boolean isKeyboardShown() {
        try {
            return driver.isKeyboardShown();
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollInsideElement(String parentLocator, String direction) {
        try {
            WebElement parent = waitForVisible(parentLocator);
            Map<String, Object> params = new HashMap<>();
            params.put("direction", direction);
            params.put("elementId", ((RemoteWebElement) parent).getId());
            driver.executeScript("mobile: scroll", params);
        } catch (Exception e) {
            throw new RuntimeException("Unable to scroll inside element: " + parentLocator, e);
        }
    }

    public void clickByCoordinatesOfElement(String locator) {
        try {
            WebElement element = waitForVisible(locator);
            Rectangle rect = element.getRect();
            int centerX = rect.getX() + rect.getWidth() / 2;
            int centerY = rect.getY() + rect.getHeight() / 2;
            tapByCoordinates(centerX, centerY);
        } catch (Exception e) {
            throw new RuntimeException("Unable to click by coordinates: " + locator, e);
        }
    }

    public String getAttribute(String locator, String attributeName) {
        try {
            WebElement element = waitForVisible(locator);
            return element.getAttribute(attributeName);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to get attribute '" + attributeName + "' from element: " + locator, e);
        }
    }

    public void scrollToTop() {
        try {
            // iOS native: tap the status bar to scroll any scroll view to top
            Dimension size = driver.manage().window().getSize();
            Map<String, Object> params = new HashMap<>();
            params.put("x", size.getWidth() / 2);
            params.put("y", 10);
            driver.executeScript("mobile: tap", params);
            staticWait(1);
        } catch (Exception e) {
            // Fallback: swipe up multiple times
            for (int i = 0; i < 10; i++) {
                try {
                    Map<String, Object> params = new HashMap<>();
                    params.put("direction", "up");
                    driver.executeScript("mobile: swipe", params);
                } catch (Exception ignored) {
                }
            }
        }
    }

    public void configureAppiumSettings() {
        try {
            Map<String, Object> settings = new HashMap<>();
            settings.put("snapshotMaxDepth", 100);
            settings.put("includeInvisibleElements", true);
            driver.executeScript("mobile: updateAppiumSettings", Map.of("settings", settings));
            System.out.println("Appium settings configured: snapshotMaxDepth=100, includeInvisibleElements=true");
        } catch (Exception e) {
            System.out.println("Could not update Appium settings: " + e.getMessage());
        }
    }

    public void verifyTextEquals(String locator, String expected) {
        try {
            waitForVisible(locator);
            String actual = getText(locator);
            boolean status = actual.trim().equals(expected.trim());
            if (status) {
                System.out.println("PASS : " + expected + " " + actual + "");
            } else {
                System.out.println("FAIL :" + expected + " " + actual + "");
            }
            Assert.assertEquals(actual.trim(), expected.trim(), actual);
            ExtentReport.passStep(getDriver(), "PASS : ", expected, actual);
        } catch (Exception e) {
            throw new RuntimeException("Compared Text are not same: " + locator, e);
        }
    }

    public void swipeScreen(String direction) {
        try {
            Dimension size = driver.manage().window().getSize();
            int width = size.getWidth();
            int height = size.getHeight();

            int fromX, fromY, toX, toY;

            switch (direction.toLowerCase()) {
                case "down":
                    fromX = width / 2;
                    fromY = (int) (height * 0.70);
                    toX = width / 2;
                    toY = (int) (height * 0.40);
                    break;
                case "up":
                    fromX = width / 2;
                    fromY = (int) (height * 0.40);
                    toX = width / 2;
                    toY = (int) (height * 0.70);
                    break;
                case "left":
                    fromX = (int) (width * 0.75);
                    fromY = height / 2;
                    toX = (int) (width * 0.25);
                    toY = height / 2;
                    break;
                case "right":
                    fromX = (int) (width * 0.25);
                    fromY = height / 2;
                    toX = (int) (width * 0.75);
                    toY = height / 2;
                    break;
                default:
                    throw new IllegalArgumentException(
                            "Direction must be up/down/left/right: " + direction);
            }

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(), fromX, fromY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(400),
                    PointerInput.Origin.viewport(), toX, toY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } catch (Exception e) {
            throw new RuntimeException("Unable to swipe " + direction, e);
        }
    }

    public void verifyDefaultFleetListComponent() {
        String[][] commonComponents = {
                {"Filter", MonthlyFleetListPage.FILTER},
                {"Search icon", MonthlyFleetListPage.SEARCH_CAR_ICON},
                {"Search car input", MonthlyFleetListPage.SEARCH_CAR_INPUT},
                {"Back arrow", MonthlyFleetListPage.BACK_ARROW},
                {"HomePage", HomeTilePage.HAMBURGER_ICON},
                {"Similar text", MonthlyFleetListPage.SIMILAR_TXT},
                {"KM per month text", MonthlyFleetListPage.KM_PER_MON_TXT},
                {"AED text", MonthlyFleetListPage.AED_TXT},
                {"Select Button", MonthlyFleetListPage.SELECT_BTN},
                {"Minimum Age", MonthlyFleetListPage.MIN_AGE_TXT}
        };
        for (String[] comp : commonComponents) {
            if (getActionDriver().isElementPresent(comp[1])) {
                System.out.println("PASS always-present: " + comp[0]);
                ExtentReport.passStep(getDriver(), "Header component verified for: " + comp[0]);
            } else {
                System.out.println("FAIL always-present missing: " + comp[0]);
                ExtentReport.failStep(getDriver(), "Header component missing for " + comp[0]);
                throw new RuntimeException(comp[0] + " is not displayed on home screen");
            }
        }
    }

    public void verifyDefaultHomeComponent() {
        String[][] components = {
                {"SelfDrive logo", HomeTilePage.SELFDRIVE_LOGO},
                {"Hamburger icon", HomeTilePage.HAMBURGER_ICON},
                {"My Account", HomeTilePage.MYACCOUNT},
                {"Notification", HomeTilePage.NOTIFICATION},
        };
        for (String[] comp : components) {
            if (getActionDriver().isElementPresent(comp[1])) {
                System.out.println("PASS always-present: " + comp[0]);
                ExtentReport.passStep(getDriver(), "Header component verified for: " + comp[0]);
            } else {
                System.out.println("FAIL always-present missing: " + comp[0]);
                ExtentReport.failStep(getDriver(), "Header component missing for " + comp[0]);
                throw new RuntimeException(comp[0] + " is not displayed on home screen");
            }
        }
    }

    public void verifyAlwaysAvailableComponent() {
        String[][] components = {
                {"SelfDrive logo", HomeTilePage.SELFDRIVE_LOGO},
                {"Hamburger icon", HomeTilePage.HAMBURGER_ICON},
        };
        for (String[] comp : components) {
            if (getActionDriver().isElementPresent(comp[1])) {
                System.out.println("PASS always-present: " + comp[0]);
                ExtentReport.passStep(getDriver(), "Header component verified for: " + comp[0]);
            } else {
                System.out.println("FAIL always-present missing: " + comp[0]);
                ExtentReport.failStep(getDriver(), "Header component missing for " + comp[0]);
                throw new RuntimeException(comp[0] + " is not displayed on home screen");
            }
        }
    }

    public void verifyComponentsWithText(String[][] components) {
        for (String[] comp : components) {
            if (getActionDriver().isElementPresent(comp[1])) {
                System.out.println("PASS : " + comp[0]);
                ExtentReport.passStep(getDriver(), comp[0] + " is displayed successfully");

            } else {
                System.out.println("FAIL : " + comp[0]);
                ExtentReport.failStep(getDriver(), comp[0] + " is not displayed");
                throw new RuntimeException(comp[0] + " is not displayed");
            }
        }
    }

    public void verifyComponentsDisplayed(String[][] components) {
        for (String[] comp : components) {
            boolean isDisplayed = getActionDriver().isDisplayed(comp[1]);
            if (isDisplayed) {
                ExtentReport.passStep(getDriver(), comp[0] + " is displayed");
            } else {
                System.out.println("UI component is not available: " + comp[0]);
                ExtentReport.passStep(getDriver(), comp[0] + " is not displayed");
            }
        }
    }

    public void clickFirstPresent(String description, String... locators) {
        for (String locator : locators) {
            if (isElementPresent(locator)) {
                clickWithFallback(locator);
//                System.out.println("Clicked " + description + " using: " + locator);
                return;
            }
        }
        throw new RuntimeException("No visible " + description + " found on current screen");
    }

    public boolean isClickable(String locator) {
        try {
            waitForClickable(locator);   // you already have this — elementToBeClickable, 20s
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isVisibleWithScroll(String locator, int maxSmallScrolls) {
        if (isElementVisibleInViewport(locator)) {
            return true;
        }
        for (int i = 0; i < maxSmallScrolls; i++) {
            swipeScreen("down");
            staticWait(1);
            if (isElementVisibleInViewport(locator)) {
                return true;
            }
        }
        return false;
    }

    public void verifyAllComponentsVisible(String screenName, String[][] components) {
        verifyAllComponentsVisible(screenName, components, 1);
    }

    public void verifyAllComponentsVisible(String screenName, String[][] components, int maxSmallScrolls) {
        List<String> missing = new ArrayList<>();

        for (String[] comp : components) {
            String name = comp[0];
            String locator = comp[1];

            boolean found = isElementPresent(locator);

            if (!found) {
                for (int i = 0; i < maxSmallScrolls && !found; i++) {
                    swipeScreen("down");
                    staticWait(1);
                    found = isElementPresent(locator);
                }
            }
            if (found) {
                System.out.println("PASS: " + name + " on " + screenName);
                ExtentReport.passStep(getDriver(), name + " is visible on " + screenName);
            } else {
                System.out.println("FAIL: " + name + " missing on " + screenName);
                missing.add(name);
                ExtentReport.failStep(getDriver(), name + " is NOT visible on " + screenName);
            }
        }
    }

    public void verifyStripFiltersPresent(String screenName, String[][] components) {
        List<String> missing = new ArrayList<>();
        for (String[] comp : components) {
            if (isElementPresent(comp[1])) {
                System.out.println("PASS: " + comp[0] + " on " + screenName);
                ExtentReport.passStep(getDriver(), comp[0] + " filter chip present on " + screenName);
            } else {
                System.out.println("FAIL: " + comp[0] + " on " + screenName);
                ExtentReport.failStep(getDriver(), comp[0] + " filter chip NOT present on " + screenName);
                missing.add(comp[0]);
            }
        }
        if (!missing.isEmpty()) {
            throw new RuntimeException("Filter chips not present on " + screenName + ": " + missing);
        }
    }

    public void removeAllFilterChips(String closeIconsLocator, int maxToRemove) {
        for (int i = 0; i < maxToRemove; i++) {
            List<WebElement> closeIcons = driver.findElements(getElementBy(closeIconsLocator));
            if (closeIcons.isEmpty()) {
                return;
            }
            WebElement first = closeIcons.get(0);
            try {
                first.click();
            } catch (Exception e) {
                Rectangle r = first.getRect();
                tapByCoordinates(r.getX() + r.getWidth() / 2, r.getY() + r.getHeight() / 2);
            }
            staticWait(1);
        }
        if (!driver.findElements(getElementBy(closeIconsLocator)).isEmpty()) {
            System.out.println("WARNING: chips still present after " + maxToRemove + " removals");
        }
    }

    public static String randomPhoneNumber() {
        Random random = new Random();
        int length = random.nextBoolean() ? 9 : 10;
        StringBuilder sb = new StringBuilder();
        sb.append(random.nextInt(9) + 1);
        for (int i = 1; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // ================= KM Limit Validation =================
    public void verifyKmLimit(String locator, String tile) {
        int minKm = getMinKmForRentalType(tile);
        String kmText = getText(locator);
        int actualKm = extractKm(kmText);

        boolean status = actualKm >= minKm;
        if (status) {
            System.out.println("PASS: " + tile + " KM = " + actualKm + " (min " + minKm + ") | Text: " + kmText);
            ExtentReport.passStep(getDriver(), tile + " KM limit is valid: " + kmText + " (min " + minKm + " km)");
        } else {
            System.out.println("FAIL: " + tile + " KM = " + actualKm + " (min " + minKm + ") | Text: " + kmText);
            ExtentReport.failStep(getDriver(), tile + " KM limit is below minimum: " + kmText + " (min " + minKm + " km)");
        }
        Assert.assertTrue(status, tile + ": expected KM >= " + minKm + " but was " + actualKm + " (" + kmText + ")");
    }
    private int getMinKmForRentalType(String rentalType) {
        String type = rentalType.trim().toLowerCase();

        if (type.contains("monthly") || type.contains("personal") || type.contains("exclusive")) {
            return 3000;
        }
        if (type.contains("daily") || type.contains("weekly")
                || type.contains("elite") || type.contains("exotic")
                || type.contains("airport")) {
            return 200;
        }
        throw new IllegalArgumentException("Unknown rental type for KM check: " + rentalType);
    }
    private int extractKm(String kmText) {
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("([\\d,]+)\\s*km", java.util.regex.Pattern.CASE_INSENSITIVE)
                .matcher(kmText);
        if (!m.find()) {
            throw new RuntimeException("KM value not found in text: " + kmText);
        }
        return Integer.parseInt(m.group(1).replace(",", ""));
    }

    // ================= Min Age Validation =================
    public void verifyMinAge(String locator) {
        String ageText = getText(locator);                       // e.g. "Min Age: 21+"

        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("Min\\s*Age\\D*(\\d+)", java.util.regex.Pattern.CASE_INSENSITIVE)
                .matcher(ageText);
        if (!m.find()) {
            throw new RuntimeException("Age value not found in text: " + ageText);
        }
        boolean status = Integer.parseInt(m.group(1)) >= 21;

        if (status) {
            System.out.println("PASS: " + ageText + " is 21+");
            ExtentReport.passStep(getDriver(), "Min Age is valid: " + ageText);
        } else {
            System.out.println("FAIL: " + ageText + " is below 21+");
            ExtentReport.failStep(getDriver(), "Min Age is below 21+: " + ageText);
        }
        Assert.assertTrue(status, "Expected Min Age 21+ but text was: " + ageText);
    }

    // ================= System Alert (Permission Popups) =================
    public void handleSystemAlert(String buttonLabel) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.alertIsPresent());

            Map<String, Object> params = new HashMap<>();
            params.put("action", "accept");
            params.put("buttonLabel", buttonLabel);
            driver.executeScript("mobile: alert", params);

            System.out.println("System alert handled: clicked '" + buttonLabel + "'");
            staticWait(1);
        } catch (TimeoutException e) {
            System.out.println("No system alert shown - continuing");
        }
    }
}