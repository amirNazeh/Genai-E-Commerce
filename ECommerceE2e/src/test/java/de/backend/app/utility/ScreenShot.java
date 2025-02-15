package de.backend.app.utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class ScreenShot extends SettingUpWebDriver {

	public static void captureScreenShot(WebDriver driver, String testClassName, String testMethodName) {

		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		// Define the directory path based on the class and method name
		String directoryPath = "target/surefire-reports/screenshots";
		logger.info("directoryPath = " + directoryPath);
		File targetDirectory = new File(directoryPath);
		if (!targetDirectory.exists()) {
			targetDirectory.mkdirs();
		}
		File targetFile = new File(targetDirectory, testClassName + "_" + testMethodName + ".png");
		try {
			FileUtils.copyFile(scrFile, targetFile);
			System.out.println("DEBUG: Screenshot saved at: " + targetFile.getAbsolutePath());
			System.out.println("\n📷 Click to View Screenshot: file://" + targetFile.getAbsolutePath());
			System.out.println("\n<a href='" + targetFile.getAbsolutePath() + "' target='_blank'>📸 View Screenshot</a>");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
