package de.backend.app.productcategorypage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ProductCategoryComp extends ProductCategoryWebElement {

    public void clickAddCategoryButton(){
        WebElement add = getAddCategoryButton();
        CheckIfNotNull(add, "add button");
        add.click();
    }

    public void checkCategoryDialogOpened(){
        WebElement dialog = getAddCategoryDialog();
        CheckIfNotNull(dialog, "dialog");
    }

    public void clickCloseDialogButton(){
        WebElement close = getCloseCategoryDialog();
        CheckIfNotNull(close, "close button");
        close.click();
    }

    public void uploadCategoryImage(String imagePath){
        WebElement image = getAddCategoryImage();
        CheckIfNotNull(image, "image");
        waitForAFixedPeriod(2);
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type='file']"));
        fileInput.sendKeys(imagePath);
    }

    public void enterCategoryName(String catName){
        WebElement category = getAddCategoryInputElement();
        CheckIfNotNull(category, "category");
        category.sendKeys(catName);
    }

    public void clickAddButton(){
        WebElement add = addCategoryInfo();
        CheckIfNotNull(add, "submit");
        add.click();
    }

    public void clickAddButtonIsDisabled() {
        WebElement addCategoryButton = addCategoryInfo();
        CheckIfAddButtonIsDisabled(addCategoryButton, "Add Category Button");
    }

    public void checkDialogIsClosed(){
        waitForElementNotVisible(getDriver(), 10, getAddCategoryDialog());
    }

    public void checkThatCategoryAddedSuccessfully(String validCatName){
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
        WebElement error = getErrorDialog();
        CheckIfNotNull(error, "error dialog");
    }

    public void clickOkButton(){
        WebElement okButton = getConfirmationButton();
        CheckIfNotNull(okButton, "ok button");
        okButton.click();
    }

    public void checkThatCategoryAddedOnce(String validCatName){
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


    public void checkDialogIsAppear() {
        WebElement getDialogAppears = getDeleteCategoryDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }

    public void clickOnCancelButton() {
        WebElement cancel = getCancelDeleteButton();
        CheckIfNotNull(cancel, cancel+"");
        cancel.click();
    }

    public void checkDeleteDialogIsClosed() {
        waitForElementNotVisible(getDriver(), 10,"swal2-html-container");
    }

    public void checkTheCategoryIsExist(String validCatName) {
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
        WebElement approve = getApproveDeletingButton();
        CheckIfNotNull(approve, approve+"");
        approve.click();
    }

    public void checkTheCategoryIsDeleted(String validCatName){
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
