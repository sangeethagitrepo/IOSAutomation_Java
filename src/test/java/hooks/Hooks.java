package hooks;

import actiondriver.iOSActionDriver;
import base.iOSDriverManager;
import io.cucumber.java.*;
import reports.ExtentReport;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Hooks extends iOSDriverManager {

    // ================= BEFORE ALL =================
    @BeforeAll
    public static void beforeAll() {
        loadFrameworkConfig();
    }

    // ================= BEFORE EACH SCENARIO =================
    @Before
    public void setUp(Scenario scenario) {
        setupDriver();

        getDriver().terminateApp(iOSActionDriver.getProperty("bundleId"));
        getDriver().activateApp(iOSActionDriver.getProperty("bundleId"));

        ExtentReport.initReport();

        String featureName = getFeatureName(scenario);

        ExtentReport.startFeature(featureName);
        ExtentReport.startScenario(scenario.getName());
        ExtentReport.addTags(scenario.getSourceTagNames().toArray(new String[0]));
    }

    // ================= AFTER EACH SCENARIO =================
    @After
    public void tearDown(Scenario scenario) throws IOException {
        if (scenario.isFailed()) {
            ExtentReport.failScenario(new Exception("Scenario Failed"));
        } else {
            ExtentReport.passScenario();
        }
        quitDriver();
        ExtentReport.flush();
    }

    // ================= AFTER ALL =================
    @AfterAll
    public static void afterAll(){
        ExtentReport.flush();
    }

    private String getFeatureName(Scenario scenario) {
        try {
            String uri = scenario.getUri().toString();
            String path = uri.replace("file:", "");
            return Files.lines(Paths.get(path))
                    .filter(line -> line.trim().startsWith("Feature:"))
                    .findFirst()
                    .orElse("Feature")
                    .replace("Feature:", "")
                    .trim();

        } catch (Exception e) {
            return "Feature";
        }
    }

}