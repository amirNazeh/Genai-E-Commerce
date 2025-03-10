package de.backend.app.productcategorypage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductCategoryComp extends ProductCategoryWebElement {

    public void clickAddCategoryButton(){
        logger.info("clickAddCategoryButton");
        WebElement add = getAddCategoryButton();
        CheckIfNotNull(add, "add button");
        add.click();
    }

    public void checkCategoryDialogOpened(){
        logger.info("checkCategoryDialogOpened");
        WebElement dialog = getAddCategoryDialog();
        CheckIfNotNull(dialog, "dialog");
    }

    public void clickCloseDialogButton(){
        logger.info("clickCloseDialogButton");
        WebElement close = getCloseCategoryDialog();
        CheckIfNotNull(close, "close button");
        close.click();
    }

    public void uploadCategoryImage(String imagePath){
        logger.info("uploadCategoryImage");
        WebElement image = getAddCategoryImage();
        CheckIfNotNull(image, "image");
        waitForAFixedPeriod(2);
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type='file']"));
        fileInput.sendKeys(imagePath);
    }

    public void enterCategoryName(String catName){
        logger.info("enterCategoryName");
        WebElement category = getAddCategoryInputElement();
        CheckIfNotNull(category, "category");
        category.sendKeys(catName);
    }

    public void clickAddButton(){
        logger.info("clickAddButton");
        WebElement add = addCategoryInfo();
        CheckIfNotNull(add, "submit");
        add.click();
    }

    public void clickAddButtonIsDisabled() {
        logger.info("clickAddButtonIsDisabled");
        WebElement addCategoryButton = addCategoryInfo();
        CheckIfAddButtonIsDisabled(addCategoryButton, "Add Category Button");
    }

    public void checkDialogIsClosed(){
        logger.info("checkDialogIsClosed");
        waitForElementNotVisible(getDriver(), 10, getAddCategoryDialog());
    }

    public void checkThatCategoryAddedSuccessfully(String validCatName){
        logger.info("checkThatCategoryAddedSuccessfully");
        boolean isFound = false;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(validCatName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, "new category");
    }

    public void checkNoDuplicationOccurred(String categoryName) {
        logger.info("checkNoDuplicationOccurred");
        boolean duplicationIsExist = false;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(categoryName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "category name");
    }

    public void checkErrorDialogAppears(){
        logger.info("checkErrorDialogAppears");
        WebElement error = getErrorDialog();
        CheckIfNotNull(error, "error dialog");
    }

    public void clickOkButton(){
        logger.info("clickOkButton");
        WebElement okButton = getConfirmationButton();
        CheckIfNotNull(okButton, "ok button");
        okButton.click();
    }

    public void checkThatCategoryAddedOnce(String validCatName){
        logger.info("checkThatCategoryAddedOnce");
        int counter = 0;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(validCatName)) {
                counter++;
                if (counter > 1) CheckIfDuplicationIsExist(true, validCatName);
            }
        }
    }

    public void clickOnDeleteCategoryButton(String categoryName){
        logger.info("clickOnDeleteCategoryButton");
        boolean isFound = false;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(categoryName)) {
                isFound = true;
                cat.findElement(By.tagName("button")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, categoryName);
    }


    public void checkDialogAppears() {
        logger.info("checkDialogAppears");
        WebElement getDialogAppears = getDeleteCategoryDialog();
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

    public void checkTheCategoryIsExist(String validCatName) {
        logger.info("checkTheCategoryIsExist");
        boolean isFound = false;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(validCatName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "category");
    }

    public void clickOnApproveButton() {
        logger.info("clickOnApproveButton");
        WebElement approve = getApproveDeletingButton();
        CheckIfNotNull(approve, approve+"");
        approve.click();
    }

    public void checkTheCategoryIsDeleted(String validCatName){
        logger.info("checkTheCategoryIsDeleted");
        boolean isFound = false;
        List<WebElement> allCategories = getAllCategories();
        for (WebElement cat : allCategories) {
            String value = cat.findElement(By.tagName("h4")).getText();
            if (value.equals(validCatName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, validCatName);
    }

}
