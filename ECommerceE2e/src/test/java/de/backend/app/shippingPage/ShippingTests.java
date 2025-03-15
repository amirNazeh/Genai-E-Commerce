package de.backend.app.shippingPage;

import de.backend.app.productShippingFormPage.ShippingFormTests;
import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShippingTests extends ShippingComp {

    ShippingFormTests shippingFormTests = new ShippingFormTests();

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

    @Test(priority = 3)
    public void checkCancelDeletingShippingCompany() {
        checkAddShippingButtonFunctionality();
        String companyName = RandomMethods.generateRandomText(5) + " Express";
        shippingFormTests.checkAddValidShippingData(companyName);
        navigateBackToShippingPage();
        waitForAFixedPeriod(2);

        clickOnDeleteShippingButton(companyName);
        waitForAFixedPeriod(1);
        checkDialogAppears();
        clickOnCancelButton();
        checkDeleteDialogIsClosed();
        checkTheShippingIsExist(companyName);
    }

    @Test(priority = 4)
    public void checkApproveDeletingShippingCompany() {
        checkAddShippingButtonFunctionality();
        String companyName = RandomMethods.generateRandomText(5) + " Express";
        shippingFormTests.checkAddValidShippingData(companyName);
        navigateBackToShippingPage();
        waitForAFixedPeriod(2);

        clickOnDeleteShippingButton(companyName);
        waitForAFixedPeriod(1);
        checkDialogAppears();
        clickOnApproveButton();
        checkDeleteDialogIsClosed();
        waitForAFixedPeriod(2);
        checkTheShippingIsDeleted(companyName);
    }

    @Test(priority = 5)
    public void checkClickOnDetailsButton() {
        checkAddShippingButtonFunctionality();
        String companyName = RandomMethods.generateRandomText(5) + " Express";
        shippingFormTests.checkAddValidShippingData(companyName);
        waitForAFixedPeriod(2);
        navigateBackToShippingPage();

        clickOnDetailsButton(companyName);
        checkNavigationToShippingFormPage();
        shippingFormTests.checkUpdateAllShippingData(companyName);
        navigateBackToShippingPage();
    }
}
