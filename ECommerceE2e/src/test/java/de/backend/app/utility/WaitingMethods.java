package de.backend.app.utility;

import org.openqa.selenium.WebElement;

public class WaitingMethods extends ScreenShot {

	
	
	public void waitForAFixedPeriod(int periodinSec)  {
		try {
			Thread.sleep(periodinSec * 1000);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void dynamicWaitForObject(WebElement webelement, boolean isNull) {
		// Call the webelement
	}
	
	
	
}
