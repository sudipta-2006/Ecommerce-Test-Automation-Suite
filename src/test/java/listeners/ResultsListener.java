package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.StandardCopyOption;

import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;

public class ResultsListener implements ITestListener {

    private final List<String> testResults = new ArrayList<>();


    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = captureScreenshot(result);

        addResult(result, "FAIL", screenshotPath);

        if (!screenshotPath.isEmpty()) {
            System.out.println("Screenshot saved: " + screenshotPath);
        }
    }


    @Override
    public void onTestSuccess(ITestResult result) {
        addResult(result, "PASS", "");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        addResult(result, "SKIP", "");
    }

    private void addResult(
            ITestResult result,
            String status,
            String screenshotPath
    ) {
        String testName = result.getMethod().getMethodName();

        long duration =
                result.getEndMillis() - result.getStartMillis();

        String failureMessage = "";

        if (result.getThrowable() != null) {
            failureMessage = result.getThrowable().getMessage();

            if (failureMessage == null) {
                failureMessage = "Unknown failure";
            }
        }

        testResults.add(
                "{\"name\":\"" + escapeJson(testName) +
                        "\",\"status\":\"" + status +
                        "\",\"durationMs\":" + duration +
                        ",\"failureMessage\":\"" +
                        escapeJson(failureMessage) +
                        "\",\"screenshotPath\":\"" +
                        escapeJson(screenshotPath) + "\"}"
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        long passed = countStatus("PASS");
        long failed = countStatus("FAIL");
        long skipped = countStatus("SKIP");

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        String testsJson = String.join(",", testResults);

        String latestJson = "{\n" +
                "  \"total\": " + testResults.size() + ",\n" +
                "  \"passed\": " + passed + ",\n" +
                "  \"failed\": " + failed + ",\n" +
                "  \"skipped\": " + skipped + ",\n" +
                "  \"timestamp\": \"" + timestamp + "\",\n" +
                "  \"tests\": [" + testsJson + "]\n" +
                "}\n";

        Path dashboard = Path.of(
                "src/main/resources/dashboard"
        );

        Path latestFile = dashboard.resolve("test-results.json");
        Path historyFile = dashboard.resolve("test-history.json");

        try {
            Files.createDirectories(dashboard);

            // Save the latest test run
            Files.writeString(
                    latestFile,
                    latestJson,
                    StandardCharsets.UTF_8
            );

            // Create the history file if it doesn't exist
            if (Files.notExists(historyFile)) {
                Files.writeString(
                        historyFile,
                        "{\n  \"runs\": []\n}\n",
                        StandardCharsets.UTF_8
                );
            }

            // Read previously saved runs
            String history = Files.readString(
                    historyFile,
                    StandardCharsets.UTF_8
            );

            String runs;

            int start = history.indexOf('[');
            int end = history.lastIndexOf(']');

            if (start >= 0 && end > start) {
                runs = history.substring(start + 1, end).trim();
            } else {
                runs = "";
            }

            // Build a summary of this run
            String runSummary = "{"
                    + "\"timestamp\":\"" + timestamp + "\","
                    + "\"total\":" + testResults.size() + ","
                    + "\"passed\":" + passed + ","
                    + "\"failed\":" + failed + ","
                    + "\"skipped\":" + skipped
                    + "}";

            String updatedRuns = runs.isEmpty()
                    ? runSummary
                    : runs + "," + runSummary;

            String updatedHistory = "{\n"
                    + "  \"runs\": ["
                    + updatedRuns
                    + "]\n"
                    + "}\n";

            Files.writeString(
                    historyFile,
                    updatedHistory,
                    StandardCharsets.UTF_8
            );

            System.out.println(
                    "Latest results saved: "
                            + latestFile.toAbsolutePath()
            );

            System.out.println(
                    "Execution history saved: "
                            + historyFile.toAbsolutePath()
            );

        } catch (IOException e) {
            throw new RuntimeException(
                    "Could not save dashboard results or history",
                    e
            );
        }
    }

    private long countStatus(String status) {
        return testResults.stream()
                .filter(test ->
                        test.contains("\"status\":\"" + status + "\""))
                .count();
    }

    private String escapeJson(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }


    private String captureScreenshot(ITestResult result) {
        Object instance = result.getInstance();

        WebDriver driver = null;

        if (instance instanceof tests.LoginTest) {
            driver = ((tests.LoginTest) instance).getDriver();

        } else if (instance instanceof tests.CartTest) {
            driver = ((tests.CartTest) instance).getDriver();

        } else if (instance instanceof tests.CheckoutTest) {
            driver = ((tests.CheckoutTest) instance).getDriver();
        }

        if (driver == null) {
            return "";
        }

        System.out.println("Screenshot test: "
                + result.getMethod().getMethodName());

        System.out.println("Screenshot URL: "
                + driver.getCurrentUrl());

        try {
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path directory = Path.of(
                    "src/main/resources/dashboard", "screenshots"
            );
            System.out.println("Screenshot captured successfully!");

            Files.createDirectories(directory);

            String filename = result.getMethod().getMethodName()
                    + "_" + System.currentTimeMillis() + ".png";

            Path destination = directory.resolve(filename);

            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return "screenshots/" + filename;

        } catch (Exception e) {
            System.err.println(
                    "Screenshot capture failed: " + e.getMessage()
            );
            return "";
        }
    }

}
