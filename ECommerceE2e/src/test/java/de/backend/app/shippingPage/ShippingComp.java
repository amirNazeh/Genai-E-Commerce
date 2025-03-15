package de.backend.app.shippingPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ShippingComp extends ShippingWebElement {

    public void checkProductShippingPageExist() {
        logger.info("checkProductShippingPageExist");
        WebElement productShippingCont = getAppProductFormElement();
        CheckIfNotNull(productShippingCont, "Shipping page");
    }

    public void clickOnAddShippingButton() {
        logger.info("clickOnAddShippingButton");
        WebElement addButton = getAddShippingButton();
        CheckIfNotNull(addButton, "addButton");
        addButton.click();
    }

    public void checkNavigationToShippingFormPage() {
        logger.info("checkNavigationToShippingFormPage");
        String expectedUrl = getDashboardDomian() + "shippingForm";
        getDriver().navigate().to(expectedUrl);
        String actualUrl = getDriver().getCurrentUrl();
        if (!actualUrl.equals(expectedUrl)) {
            System.out.println("Navigation failed");
            String errorMessage = "Navigation failed";
            logger.error(errorMessage);
            throw new AssertionError(errorMessage);
        }
    }

    public void navigateBackToShippingPage() {
        logger.info("navigateBackToShippingPage");
        String shippingPageUrl = getDashboardDomian() + "shipping";
        getDriver().get(shippingPageUrl);
        String currentUrl = getDriver().getCurrentUrl();
        if (!currentUrl.equals(shippingPageUrl)) {
            System.out.println("Navigation failed");
            String errorMessage = "Navigation failed";
            logger.error(errorMessage);
            throw new AssertionError(errorMessage);
        }
        waitForAFixedPeriod(2);
    }


    public void clickOnDeleteShippingButton(String shippingCompany) {
        logger.info("clickOnDeleteShippingButton");
        boolean isFound = false;
        List<WebElement> allCompanies = getAllShippingCompanies();
        for (WebElement companies : allCompanies) {
            String value = companies.findElement(By.tagName("h4")).getText();
            if (value.equals(shippingCompany)) {
                isFound = true;
                companies.findElement(By.id("deleteShippingCompany")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, shippingCompany);
    }

    public void clickOnDetailsButton(String shippingCompany) {
        logger.info("clickOnDetailsButton");
        boolean isFound = false;
        List<WebElement> allCompanies = getAllShippingCompanies();
        for (WebElement companies : allCompanies) {
            String value = companies.findElement(By.tagName("h4")).getText();
            if (value.equals(shippingCompany)) {
                isFound = true;
                companies.findElement(By.id("shippingCompanyDetails")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, shippingCompany);
    }

    public void checkDialogAppears() {
        logger.info("checkDialogAppears");
        WebElement getDialogAppears = getDeleteShippingDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }

    public void clickOnCancelButton() {
        logger.info("clickOnCancelButton");
        WebElement cancel = getCancelDeleteButton();
        CheckIfNotNull(cancel, cancel+"");
        cancel.click();
    }

    public void checkDeleteDialogIsClosed() {
        logger.info("checkDeleteDialogIsClosed");
        waitForElementNotVisible(getDriver(), 10,"swal2-html-container");
    }

    public void clickOnApproveButton() {
        logger.info("clickOnApproveButton");
        WebElement approve = getApproveDeletingButton();
        CheckIfNotNull(approve, approve+"");
        approve.click();
    }

    public void checkTheShippingIsDeleted(String validShippingName){
        logger.info("checkTheCategoryIsDeleted");
        boolean isFound = false;
        List<WebElement> allCompanies = getAllShippingCompanies();
        for (WebElement comp : allCompanies) {
            String value = comp.findElement(By.tagName("h4")).getText();
            if (value.equals(validShippingName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, validShippingName);
    }

    public void checkTheShippingIsExist(String validShippingName) {
        logger.info("checkTheCategoryIsExist");
        boolean isFound = false;
        List<WebElement> allCompanies = getAllShippingCompanies();
        for (WebElement comp : allCompanies) {
            String value = comp.findElement(By.tagName("h4")).getText();
            if (value.equals(validShippingName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "category");
    }
}
