package de.backend.app.utility;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter; // Import TestNG Reporter

public class ScreenShot extends SettingUpWebDriver {

    public static void captureScreenShot(WebDriver driver, String testClassName, String testMethodName) {

        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String directoryPath = "target/surefire-reports/screenshots";
        logger.info("directoryPath = " + directoryPath);

        File targetDirectory = new File(directoryPath);
        if (!targetDirectory.exists()) {
            targetDirectory.mkdirs();
        }

        File targetFile = new File(targetDirectory, testClassName + "_" + testMethodName + ".png");
        try {
            FileUtils.copyFile(scrFile, targetFile);

            // Get relative path clearly (important for Jenkins artifact linking)
            String screenshotPath = "./screenshots/" + targetFile.getName();

            // Explicitly log clickable HTML link to TestNG report (crucial!)
            Reporter.log("<br><a href='" + screenshotPath + "' target='_blank'>📸 View Screenshot</a><br>");

            // Optional: also print the link for quick debugging on console
            System.out.println("📷 Screenshot: " + targetFile.getAbsolutePath());

        } catch (IOException e) {
            Reporter.log("❌ Error saving screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
