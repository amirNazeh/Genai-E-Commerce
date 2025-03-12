package de.backend.app.shippingPage;

import org.openqa.selenium.WebElement;

public class ShippingComp extends ShippingWebElement {

    public void checkProductShippingPageExist() {
        logger.info("checkProductShippingPageExist");
        WebElement productShippingCont = getAppProductFormElement();
        CheckIfNotNull(productShippingCont, "Shipping page");
    }
    
    public void clickOnAddShippingButton(){
     logger.info("clickOnAddShippingButton");
     WebElement addButton = getAddShippingButton();
     CheckIfNotNull(addButton, "addButton");
     addButton.click();
    }
    
    public void checkNavigationToShippingFormPage(){
     logger.info("checkNavigationToShippingFormPage");
        String expectedUrl = getDashboardDomian() + "shippingForm";
        String actualUrl = getDriver().getCurrentUrl();
        if (!actualUrl.equals(expectedUrl)) {
            System.out.println("Navigation failed");
            String errorMessage = "Navigation failed";
            logger.error(errorMessage);
            throw new AssertionError(errorMessage);
        }
    }
}
