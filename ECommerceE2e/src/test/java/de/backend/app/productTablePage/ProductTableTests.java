package de.backend.app.productTablePage;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTableTests extends ProductTableComp {
    @BeforeMethod
    public void setUp() {
        setUpTheDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void CheckProductTablePageLoaded(){
        logger.debug("Product Table Page Loaded");
        checkProductFormPageExists();
        System.out.println("The drive is running");
    }


}
