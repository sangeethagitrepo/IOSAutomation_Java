package reports;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.gherkin.model.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;
import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ExtentReport {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> feature = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> scenario = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> step = new ThreadLocal<>();
    private static ThreadLocal<String> currentFeatureName = new ThreadLocal<>();
    private static List<String> failedScenarios = new ArrayList<>();
    private static boolean isFailed = false;
    private static boolean emailSent = false;
    private static String timestampReport;
    private static String indexReport;

    public static void markTestFailed() {
        isFailed = true;
    }

    public static boolean isTestFailed() {
        return isFailed;
    }

    public static synchronized ExtentReports initReport() {
        if (extent == null) {

            String projectPath = System.getProperty("user.dir");
            String baseDir = projectPath + "/test-output";
            isFailed = false;

            String currentDate = new SimpleDateFormat("dd_MM_yyyy").format(new Date());
            String reportDir = baseDir + "/" + currentDate;

            File dir = new File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String timestamp = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss").format(new Date());
            timestampReport = reportDir + "/SelfDrive_"+ currentDate + "_" + timestamp + ".html";

            indexReport = reportDir + "/jenkins-report.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(timestampReport);
            spark.config().setDocumentTitle("SelfDrive_" + timestamp + " Execution Report");
            spark.config().setReportName("Execution: " + timestamp);
//          spark.config().setOfflineMode(true);
            spark.config().setTheme(Theme.STANDARD);

//            String logoBase64 = getLogoBase64();
//            spark.config().setReportName(
//                    "<div style='display:flex;align-items:center;gap:8px;font-size:14px;font-weight:500'>" +
//                            "<img src='data:image/png;base64," + logoBase64 + "' style='height:18px'/>" +
//                            "</div>");

            spark.viewConfigurer().viewOrder().as(new ViewName[]{
                    ViewName.DASHBOARD,
                    ViewName.TEST,
                    ViewName.CATEGORY,
                    ViewName.EXCEPTION,
                    ViewName.LOG}).apply();

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Selenium + Cucumber + TestNG");
            extent.setSystemInfo("Tester", "Sangeetha Ramachandran");

            extent.setSystemInfo("Environment", "UAT");

        }
        return extent;
    }

    public static synchronized void startFeature(String featureName) {
        if (currentFeatureName.get() == null || !featureName.equals(currentFeatureName.get())) {
            ExtentTest featureNode = initReport().createTest(Feature.class, featureName);
            feature.set(featureNode);
            currentFeatureName.set(featureName);
        }
    }

    public static void startScenario(String scenarioName) {
        ExtentTest scenarioNode = feature.get().createNode(Scenario.class, scenarioName);
        scenario.set(scenarioNode);
    }

    public static void addTags(String[] tags) {
        for (String tag : tags) {
            scenario.get().assignCategory(tag);
        }
    }
    public static void createStep(String keyword, String stepText) {

        String fullStep = keyword + " " + stepText;
        String styledStep = "<span style='font-weight:700;color:#000'>" + fullStep + "</span>";
        switch (keyword) {
            case "Given":
                step.set(scenario.get().createNode(Given.class, styledStep));
                break;
            case "When":
                step.set(scenario.get().createNode(When.class, styledStep));
                break;
            case "Then":
                step.set(scenario.get().createNode(Then.class, styledStep));
                break;
            case "And":
                step.set(scenario.get().createNode(And.class, styledStep));
                break;
            default:
                step.set(scenario.get().createNode(And.class, styledStep));
        }
    }

    public static void passScenario() {
        scenario.get().pass("Scenario Passed");
    }


    public static void passStep(WebDriver driver, String message) {
        try {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            String html =
                    "<div style='padding:8px;border-radius:6px;background:#f6fff6;border-left:4px solid #28a745;margin-bottom:8px'>" +
                            "<div style='font-weight:600;color:#155724;margin-bottom:5px'>" + message + "</div>" +
                            "<a href='data:image/png;base64," + screenshot + "' target='_blank'>" +
                            "<img src='data:image/png;base64," + screenshot + "' " +
                            "style='width:300px;border-radius:6px;border:1px solid #ccc'/>" +
                            "</a>" +
                            "</div>";

            step.get().pass(html);
        } catch (Exception e) {
            step.get().pass(message);
        }
    }

    public static void passStep(WebDriver driver, String label, String expected, String actual) {
        try {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            String html =
                    "<div style='padding:10px;border-radius:8px;background:#f6fff6;" +
                            "border-left:5px solid #28a745;margin-bottom:10px'>" +

                            "<div style='font-weight:700;color:#155724;margin-bottom:6px'>" + label +
                            "</div>" + "<div style='font-size:13px;margin-bottom:6px'>" + "<b style='color:#333'>Expected:</b> " + "<span style='color:#2e7d32'>" + expected + "</span>" + "</div>" +
                            "<div style='font-size:13px;margin-bottom:8px'>" + "<b style='color:#333'>Actual:</b> " + "<span style='color:#1565c0'>" + actual + "</span>" + "</div>" +
                            "<a href='data:image/png;base64," + screenshot + "' target='_blank'>" +
                            "<img src='data:image/png;base64," + screenshot + "' " +
                            "style='width:300px;border-radius:6px;border:1px solid #ccc;cursor:pointer;'/>" +
                            "</a>" +

                            "</div>";

            step.get().pass(html);

        } catch (Exception e) {
            String fallback = "<div style='padding:10px;border-radius:8px;background:#f6fff6;" + "border-left:5px solid #28a745'>" +
                    "<div style='font-weight:700;color:#155724;margin-bottom:6px'>"+ label + "</div>" +
                    "<div><b>Expected:</b> " + expected + "</div>" + "<div><b>Actual:</b> " + actual + "</div>" + "</div>";
            step.get().pass(fallback);
        }
    }

    public static void failScenario(Throwable e) {
        isFailed = true;
        failedScenarios.add(scenario.get().getModel().getName());
        scenario.get().fail("Scenario Failed : " + e.getMessage());
    }

    public static void failStep(WebDriver driver, String message) {
        try {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            isFailed = true;

            String html =
                    "<div style='padding:10px;border-radius:8px;background:#fff5f5;" +
                            "border-left:5px solid #dc3545;margin-bottom:10px'>" +
                            "<div style='font-weight:700;color:#721c24;margin-bottom:6px'>" + message + "</div>" +
                            "<a href='data:image/png;base64," + screenshot + "' target='_blank'>" +
                            "<img src='data:image/png;base64," + screenshot + "' " +
                            "style='width:300px;border-radius:6px;border:2px solid #dc3545;cursor:pointer;'/>" + "</a>" + "</div>";

            step.get().fail(html);

        } catch (Exception e) {
            String fallback =
                    "<div style='padding:10px;border-radius:8px;background:#fff5f5;" +
                            "border-left:5px solid #dc3545'>" +
                            "<div style='font-weight:700;color:#721c24'>"+ message + "</div>" + "</div>";

            step.get().fail(fallback);
        }
    }
    public static void failStep(WebDriver driver, String message, Throwable error) {
        try {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            isFailed = true;
            String html =
                    "<div style='padding:8px;border-radius:6px;background:#fff5f5;border-left:4px solid #dc3545;margin-bottom:8px'>" +
                            "<div style='font-weight:600;color:#721c24;margin-bottom:5px'>0" + message + "</div>" +
                            "<div style='color:#a94442;font-size:13px;margin-bottom:5px'>" +
                            "Exception: " + error.getMessage() +
                            "</div>" +
                            "<a href='data:image/png;base64," + screenshot + "' target='_blank'>" +
                            "<img src='data:image/png;base64," + screenshot + "' " +
                            "style='width:300px;border-radius:6px;border:2px solid #dc3545'/>" +
                            "</a>" +
                            "</div>";

            step.get().fail(html);

        } catch (Exception e) {
            step.get().fail(message);
        }
    }

    public static List<String> getFailedScenarios() {
        return failedScenarios;
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
        try {
            File sourceFile = new File(timestampReport);
            File targetFile = new File(indexReport);

            if (sourceFile.exists()) {
                Files.copy(sourceFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

//        if (isTestFailed() && !emailSent) {
//            String reportPath = getLatestReportPath();
//            EmailUtil.sendEmailWithReport(reportPath);
//            emailSent = true;
//        }
    }

    private static String getLogoBase64() {
        try {
            String path = System.getProperty("user.dir") + "/src/test/resources/logo.png";
            byte[] fileContent = java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(path));
            String base64 = java.util.Base64.getEncoder().encodeToString(fileContent);
            return base64;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}