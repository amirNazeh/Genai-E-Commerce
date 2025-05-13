package de.backend.app.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitingMethods extends ScreenShot {

	
	
	public void waitForAFixedPeriod(int periodinSec)  {
		try {
			Thread.sleep(periodinSec * 1000);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	public void waitForElementNotVisible(WebDriver driver, int time, String id){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		WebElement element = driver.findElement(By.id(id));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForElementNotVisible(WebDriver driver, String cssPath){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = driver.findElement(By.cssSelector(cssPath));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForElementNotVisible(WebDriver driver, int time, WebElement element){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public void dynamicWaitForObject(WebElement webelement, boolean isNull) {
		// Call the webelement
	}
	
	
	
}
