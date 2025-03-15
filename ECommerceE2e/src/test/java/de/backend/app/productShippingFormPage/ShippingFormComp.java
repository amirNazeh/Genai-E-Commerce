package de.backend.app.productShippingFormPage;

import de.backend.app.utility.RandomMethods;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ShippingFormComp extends ShippingFormWebElement {

    public void checkShippingFormPageExists() {
        logger.info("checkShippingFormPageExists");
        WebElement shippingFormPage = getShippingFormPage();
        CheckIfNotNull(shippingFormPage, "shippingFormPage");
    }

    public void enterValidCompanyName() {
        logger.info("enterValidCompanyName");
        WebElement companyNameInputElement = getCompanyNameInputElement();
        CheckIfNotNull(companyNameInputElement, "companyNameInputElement");
        companyNameInputElement.sendKeys(RandomMethods.generateRandomText(5) + "Express");
    }
    public void enterValidCompanyName(String compName) {
        logger.info("enterValidCompanyName");
        WebElement companyNameInputElement = getCompanyNameInputElement();
        CheckIfNotNull(companyNameInputElement, "companyNameInputElement");
        companyNameInputElement.sendKeys(compName);
    }

    public void fillGovernorateCost() {
        logger.info("fillGovernorateCost");
        List<WebElement> cost = getGovernorateCost();
        CheckIfNotNull(cost.get(0), "cost");
        for (int i = 0; i < 27; i++) {
            cost.get(i).sendKeys((RandomMethods.generateRandomNumber(19) + 1) * 10 + "");
        }
    }

    public void fillGovernorateCostWithNegativeValue() {
        logger.info("fillGovernorateCostWithNegativeValue");
        List<WebElement> cost = getGovernorateCost();
        CheckIfNotNull(cost.get(0), "cost");
        for (int i = 0; i < 27; i++) {
            cost.get(i).sendKeys("-"+ (RandomMethods.generateRandomNumber(19) + 1) * 10);
        }
    }

    public void fillGovernorateCostWithStringValue() {
        logger.info("fillGovernorateCostWithStringValue");
        List<WebElement> cost = getGovernorateCost();
        CheckIfNotNull(cost.get(0), "cost");
        for (int i = 0; i < 27; i++) {
            cost.get(i).sendKeys((RandomMethods.generateRandomText(5)));
        }
    }

    public void fillGovernorateDeliveryTime() {
        logger.info("fillGovernorateDeliveryTime");
        List<WebElement> deliveryTime = getGovernorateDeliveryTime();
        CheckIfNotNull(deliveryTime.get(0), "deliveryTime");
        for (int i = 0; i < 27; i++) {
            deliveryTime.get(i).sendKeys(RandomMethods.generateRandomNumber(9) + 1 + "");
        }
    }

    public void fillGovernorateDeliveryTimeWithStringValue() {
        logger.info("fillGovernorateDeliveryTimeWithStringValue");
        List<WebElement> deliveryTime = getGovernorateDeliveryTime();
        CheckIfNotNull(deliveryTime.get(0), "deliveryTime");
        for (int i = 0; i < 27; i++) {
            deliveryTime.get(i).sendKeys((RandomMethods.generateRandomText(5)));
        }
    }

    public void fillGovernorateDeliveryTimeWithNegativeValue() {
        logger.info("fillGovernorateDeliveryTimeWithNegativeValue");
        List<WebElement> deliveryTime = getGovernorateDeliveryTime();
        CheckIfNotNull(deliveryTime.get(0), "deliveryTime");
        for (int i = 0; i < 27; i++) {
            deliveryTime.get(i).sendKeys("-"+ (RandomMethods.generateRandomNumber(19) + 1) * 10);
        }
    }

    public void clickAddShippingButton() {
        logger.info("clickAddShippingButton");
        WebElement addButton = getAddShippingFormDataButton();
        CheckIfNotNull(addButton, "addButton");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(addButton);
        actions.click(addButton).perform();
    }

    public void enterInValidCompanyName() {
        logger.info("enterInValidCompanyName");
        WebElement companyNameInputElement = getCompanyNameInputElement();
        CheckIfNotNull(companyNameInputElement, "companyNameInputElement");
        companyNameInputElement.sendKeys(RandomMethods.generateRandomNumber(10000) + "");
    }

    public void enterEmptyCompanyName() {
        logger.info("enterEmptyCompanyName");
        WebElement companyNameInputElement = getCompanyNameInputElement();
        CheckIfNotNull(companyNameInputElement, "companyNameInputElement");
        companyNameInputElement.sendKeys("");
    }
    
    public void displayCompanyNameErrorMessage(){
        logger.info("displayCompanyNameErrorMessage");
        WebElement errorMessage = getCompanyNameErrorMessage();
        CheckIfNotNull(errorMessage, "errorMessage");
    }

    public void checkShippingDataAddedSuccessfully(){
        logger.info("checkShippingDataAddedSuccessfully");
        WebElement AdditionMessage = getAdditionMessage();
        CheckIfNotNull(AdditionMessage, "Addition Message");
    }

    public void checkShippingDataNotAdded(){
        logger.info("checkShippingDataNotAdded");
        waitForAFixedPeriod(2);
        WebElement AdditionMessage = getAdditionMessage();
        CheckIfNull(AdditionMessage, "Addition Message");
    }
}
