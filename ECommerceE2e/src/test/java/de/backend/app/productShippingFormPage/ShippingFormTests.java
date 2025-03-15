package de.backend.app.productShippingFormPage;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShippingFormTests extends ShippingFormComp {

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("shippingForm");
    } //4200 instead of 4300

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void checkProductShippingPageLoaded() {
        logger.info("Product shipping Form Page Loaded");
        checkShippingFormPageExists();
        System.out.println("The drive is running");
    }

    @Test(priority = 2)
    public void checkAddValidShippingData() {
        logger.info("Check Add Valid Shipping Data");
        enterValidCompanyName();
        fillGovernorateCost();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        checkShippingDataAddedSuccessfully();
    }

    public void checkAddValidShippingData(String companyName) {
        logger.info("Check Add Valid Shipping Data");
        enterValidCompanyName(companyName);
        fillGovernorateCost();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        checkShippingDataAddedSuccessfully();
    }

    public void checkUpdateAllShippingData(String companyName) {
        logger.info("Check Update All Shipping Data");
        enterValidCompanyName(companyName);
        fillGovernorateCost();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        checkShippingDataAddedSuccessfully();
    }

    @Test(priority = 3)
    public void checkAddInValidCompanyName() {
        logger.info("Check Add Invalid Company Name");
        enterInValidCompanyName();
        fillGovernorateCost();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        displayCompanyNameErrorMessage();
        checkShippingDataNotAdded();
    }

    @Test(priority = 4)
    public void checkAddEmptyCompanyName() {
        logger.info("Check Add Empty Company Name");
        enterEmptyCompanyName();
        fillGovernorateCost();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        displayCompanyNameErrorMessage();
        checkShippingDataNotAdded();
    }

    @Test(priority = 5)
    public void checkAddValidCompanyNameWithoutShippingData(){
        logger.info("Check Add Valid Company Name Without Shipping Data");
        enterValidCompanyName();
        clickAddShippingButton();
        checkShippingDataNotAdded();
    }

    @Test(priority = 6)
    public void checkAddStringValueToShippingCost() {
        logger.info("Check Add String Value To Shipping Cost");
        enterValidCompanyName();
        fillGovernorateCostWithStringValue();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        checkShippingDataNotAdded();
    }

    @Test(priority = 7)
    public void checkAddNegativeValueToShippingCost() {
        logger.info("Check Add Negative Value To Shipping Cost");
        enterValidCompanyName();
        fillGovernorateCostWithNegativeValue();
        fillGovernorateDeliveryTime();
        clickAddShippingButton();
        checkShippingDataNotAdded();
    }

    @Test(priority = 8)
    public void checkAddStringValueToShippingDeliveryTime() {
        logger.info("Check Add String Value To Shipping Delivery Time");
        enterValidCompanyName();
        fillGovernorateCost();
        fillGovernorateDeliveryTimeWithStringValue();
        clickAddShippingButton();
        checkShippingDataNotAdded();
    }

    @Test(priority = 9)
    public void checkAddNegativeValueToShippingDeliveryTime() {
        logger.info("Check Add Negative Value To ShippingDeliveryTime");
        enterValidCompanyName();
        fillGovernorateCost();
        fillGovernorateDeliveryTimeWithNegativeValue();
        clickAddShippingButton();
        checkShippingDataNotAdded();
    }
    
}
