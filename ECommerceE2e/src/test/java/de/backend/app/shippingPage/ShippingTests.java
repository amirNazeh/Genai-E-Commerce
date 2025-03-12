package de.backend.app.shippingPage;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShippingTests extends ShippingComp {

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("shipping");
    } //4200 instead of 4300

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void checkProductShippingPageLoaded() {
        logger.debug("Product Shipping Page Loaded");
        checkProductShippingPageExist();
        System.out.println("The drive is running");
    }

    @Test(priority = 2)
    public void checkAddShippingButtonFunctionality() {
        clickOnAddShippingButton();
        waitForAFixedPeriod(1);
        checkNavigationToShippingFormPage();
    }

}
