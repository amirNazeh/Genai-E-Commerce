package de.backend.app.utility;

import org.openqa.selenium.WebElement;
import java.util.List;

public class TestingMethods extends FindingElements {

	public void CheckIfNotNull(WebElement webElement, String elementName) {
		if (webElement == null) {
			String errorMessage = String.format("Expected " + elementName + " to be exist, but it was not found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfDialogDismissed(WebElement webElement, String elementsName){
		if (webElement.isDisplayed()){
			String errorMessage = String.format("Expected " + elementsName + " to be dismissed, but it still displayed");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void checkTheRightImageIsDisplayed(boolean correctImage, String elementName){
		if (!correctImage){
			String errorMessage = String.format("Expected " + elementName + " to be changed correctly, but it doesn't happen");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfAddButtonIsDisabled(WebElement webElement, String elementsName){
		if (webElement.isEnabled()){
			String errorMessage = String.format("Expected " + elementsName + " to be disabled, but it still enabled");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfAddButtonIsEnabled(WebElement webElement, String elementsName){
		if (!webElement.isEnabled()){
			String errorMessage = String.format("Expected " + elementsName + " to be enabled, but it still disabled");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfTheCategoryOrTagAdded(boolean isFound , String elementsName){
		if (!isFound){
			String errorMessage = String.format("Expected " + elementsName + " to be added, but it was not found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfTheTagAddedNotUpdated(boolean isFound , String elementsName){
		if (isFound){
			String errorMessage = String.format("Expected " + elementsName + " to be not updated, but it was updated");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void checkIfItemIsAdded(boolean isAdded , String elementsName){
		if (!isAdded){
			String errorMessage = String.format("Expected " + elementsName + " to be added, but it was not found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfDuplicationIsExist(boolean isExist , String elementsName){
		if (isExist){
			String errorMessage = String.format("Expected " + elementsName + " isn't exist, but it was exist");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfItemIsExist(boolean isFound , String elementsName){
		if (!isFound){
			String errorMessage = String.format("Expected " + elementsName + " to be exist ,but was not found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfCategoryIsNotExist(boolean isFound , String elementsName){
		if (isFound){
			String errorMessage = String.format("Expected " + elementsName + " to be not exist ,but was found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfItemIsNotExist(boolean isFound , String elementsName){
		if (isFound){
			String errorMessage = String.format("Expected " + elementsName + " to be deleted ,but was found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfNotNullForLists(List<WebElement> webElements, String elementsName) {
		if (webElements == null) {
			String errorMessage = String.format("Expected " + elementsName + " to be exist, but they were not found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}
	public void CheckIfNullForLists(List<WebElement> webElements, String elementsName) {
		if (webElements != null) {
			String errorMessage = String.format("Expected " + elementsName + " to be exist, but they were found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}


	public void CheckIfSameText(String actualValue, String expectedValue) {
		if (!actualValue.equals(expectedValue)) {
			String errorMessage = String.format("The actual value = " + actualValue + " is not the same as the expected value " + expectedValue);
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfContainSomeOfText(String actualValue, String expectedValue) {
		if (!actualValue.contains(expectedValue)) {
			String errorMessage = String.format("The actual value = " + actualValue + " is not the same as the expected value " + expectedValue);
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}
	public void CheckIfNotSameText(String actualValue, String expectedValue){
		if (actualValue.equals(expectedValue) ){
			String errorMessage = String.format("The actual value = " + actualValue + " is the same as the expected value " + expectedValue);
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfNewPageIsLoaded(boolean isLoaded, String pageName) {
		if (!isLoaded) {
			String errorMessage = String.format("The new page is not the same as the expected page " + pageName);
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfContainUrl(String actualValue, String expectedValue) {
		if (!actualValue.contains(expectedValue)) {
			String errorMessage = String.format("The actual value = " + actualValue + " is not the same as the expacted value " + expectedValue);
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

	public void CheckIfNull(WebElement webElement, String elementName) {
		if (webElement != null) {
			String errorMessage = String.format("Expected " + elementName + " not to be exist, but it was found");
			logger.error(errorMessage);
			throw new AssertionError(errorMessage);
		}
	}

}
