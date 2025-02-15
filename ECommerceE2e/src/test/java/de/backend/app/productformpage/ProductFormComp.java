package de.backend.app.productformpage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductFormComp extends ProductFormWebElement {



    public void checkProductFormPageExist() {
        WebElement productFormCont = getAppProductFormElement();
        CheckIfNotNull(productFormCont, "Product page");
    }

    public void clickAddCategoryButton() {
        WebElement addCategoryButton = getAddCategoryButtonElement();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
        addCategoryButton.click();
    }

    public void clickAddTag() {
        WebElement addTagButton = getAddTagButtonElement();
        CheckIfNotNull(addTagButton, "Add Tag Button");
        addTagButton.click();
    }

    public void clickAddShippingButton() throws InterruptedException {
        WebElement addShippingButton = getAddShippingButtonElement();
        CheckIfNotNull(addShippingButton, "Add Shipping Button");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(addShippingButton);
        WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(addShippingButton));
        actions.click(addShippingButton).perform();

    }

    public void checkCategoryDialogOpened() {
        WebElement openDialog = getAddCategoryDialogElement();
        CheckIfNotNull(openDialog, "Open Category Dialog");
    }

    public void checkTagDialogOpened() {
        WebElement openDialog = getAddTagDialogElement();
        CheckIfNotNull(openDialog, "Open Tag Dialog");
    }

    public void checkShippingDialogOpened() {
        WebElement openDialog = getAddShippingDialogElement();
        CheckIfNotNull(openDialog, "Open Shipping Dialog");
    }

    public void enterCategoryName(String categoryName) {
        WebElement addCategoryName = getCategoryNameInputElement();
        CheckIfNotNull(addCategoryName, "Add Category Button");
        addCategoryName.sendKeys(categoryName);
    }

    public void enterTagName(String tagName) {
        WebElement addTagName = getTagNameInputElement();
        CheckIfNotNull(addTagName, "Add Tag Button");
        addTagName.sendKeys(tagName);
    }
    public void enterShippingData(String companyName, String cost, String deliveryTime) {
        List<WebElement> fillShippingData = getShippingFormElements();
        fillShippingData.get(0).sendKeys(companyName);
        fillShippingData.get(1).sendKeys(cost);
        fillShippingData.get(2).sendKeys(deliveryTime);
    }

    public void enterShippingCompanyName(String companyName) {
        WebElement addTagName = getShippingCompanyNameInputElement();
        CheckIfNotNull(addTagName, "Add Tag Button");
        addTagName.sendKeys("tagName");
    }

    public void checkAddButtonIsExist() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
    }

    public void checkAddTagButtonIsExist() {
        WebElement addTagButton = getAddTagNameButton();
        CheckIfNotNull(addTagButton, "Add Tag Button");
    }

    public void clickAddButton() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        if (addCategoryButton.isEnabled()) {
            addCategoryButton.click();
        }
    }

    public void clickAddButtonInsideDialog() {
        WebElement addTagButton = getAddTagNameButton();
        if (addTagButton.isEnabled()) {
            addTagButton.click();
        }
    }
    public void clickAddShippingButtonInsideDialog() {
        WebElement addShippingButton = getAddShippingButton();
        CheckIfNotNull(addShippingButton, "Add Shipping Button");
        if (addShippingButton.isEnabled()) {
            addShippingButton.click();
        }
    }

    public void checkNoDuplicationOccurred(String categoryName) {
        boolean duplicationIsExist = false;
        WebElement div = getDivContainsCheckBox(); //categorySection
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(categoryName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "category name");
    }


    public void checkNoTagDuplicationOccurred(String tagName) {
        boolean duplicationIsExist = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tagName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "Tag name");
    }

    public void checkNoDuplicationOccurredInShipping(String companyName, String cost, String deliveryTime) {
        boolean duplicationIsExist = false;
        WebElement div = getDivContainsShippingCheckBox();
        try {
            div.findElement(By.xpath("//div[contains(text(), ' "+companyName+","+cost+","+deliveryTime+" ')]"));
            duplicationIsExist = true;
            CheckIfDuplicationIsExist(duplicationIsExist, "shipping");
        }catch (NoSuchElementException e){
            logger.info("There is no duplication");
        }
    }

    public void clickAddButtonIsDisabled() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfAddButtonIsDisabled(addCategoryButton, "Add Category Button");
    }

    public void clickAddTagButtonIsDisabled() {
        WebElement addTagButton = getAddTagNameButton();
        CheckIfAddButtonIsDisabled(addTagButton, "Add Tag Button");
    }

    public void checkAddShippingButtonIsDisabled() {
        WebElement addShippingButton = getAddShippingButton();
        CheckIfAddButtonIsDisabled(addShippingButton, "Add Shipping Button");
    }

    public void checkAddShippingButtonIsEnabled() {
        WebElement addShippingButton = getAddShippingButton();
        CheckIfAddButtonIsEnabled(addShippingButton, "Add Shipping Button");
    }

    public void checkClosedButtonIsExist() {
        WebElement closeDialogButton = getClosedButtonInDialog();
        CheckIfNotNull(closeDialogButton, "Close Dialog Button");
    }

    public void checkCloseTagButtonIsExist() {
        WebElement closeTagDialogButton = getClosedButtonInTagDialog();
        CheckIfNotNull(closeTagDialogButton, "Close Tag Button");
    }

    public void checkCloseShippingButtonIsExist() {
        WebElement closeShippingDialogButton = getClosedButtonInShippingDialog();
        CheckIfNotNull(closeShippingDialogButton, "Close Shipping Button");
    }

    public void clickCloseButton() {
        WebElement closeDialogButton = getClosedButtonInDialog();
        closeDialogButton.click();
    }

    public void clickCloseTagButton() {
        WebElement closeDialogButton = getClosedButtonInTagDialog();
        closeDialogButton.click();
    }

    public void clickCloseShippingButton() {
        WebElement closeDialogButton = getClosedButtonInShippingDialog();
        closeDialogButton.click();
    }

    public void checkDialogIsClosed() {
        WebElement categoryDialogElement = getAddCategoryDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(categoryDialogElement, "Category Dialog Element");
        CheckIfDialogDismissed(categoryDialogElement, "Category Dialog Element");
    }

    public void checkTagDialogIsClosed() {
        WebElement tagDialogElement = getAddTagDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(tagDialogElement, "Tag Dialog Element");
        CheckIfDialogDismissed(tagDialogElement, "Tag Dialog Element");
    }

    public void checkShippingDialogIsClosed() {
        WebElement shippingDialogElement = getAddShippingDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(shippingDialogElement, "Shipping Dialog Element");
        CheckIfDialogDismissed(shippingDialogElement, "Shipping Dialog Element");
    }

    public void checkCategoryIsExist() {
        WebElement div = getDivContainsCheckBox();
        WebElement categoryCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(categoryCheckbox, "category checkbox");
    }

    public void checkTagIsExist() {
        WebElement div = getDivContainsTagCheckBox();
        WebElement tagCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(tagCheckbox, "tag checkbox");
    }

    public void clickOnTrashIcon(int index) {
        WebElement div = getDivContainsCheckBox();
        List<WebElement> trashIconElement = div.findElements(By.className("bi-trash3-fill"));
        WebElement targetElement = trashIconElement.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void clickOnTrashTagIcon(int index) {
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> trashIcon = div.findElements(By.cssSelector(".bi-trash3-fill"));
        WebElement targetElement = trashIcon.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void checkDialogIsAppear() {
        List<WebElement> getDialogAppears = getDeleteCategoryDialog();
        CheckIfNotNull(getDialogAppears.get(0), "dialog");
    }

    public void clickOnApproveButton() {
        List<WebElement> getAllButtons = getConfirmationButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void clickOnCancelButton() {
        List<WebElement> getAllButtons = getCancelButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void checkDeleteCategoryDialogIsClosed() {
        WebElement deleteCategoryDialog = getDeleteDialog();
        CheckIfNotNull(deleteCategoryDialog, "Category Dialog Element");
        waitForAFixedPeriod(3);
        CheckIfDialogDismissed(deleteCategoryDialog, "Category Dialog Element");
    }

    public void checkTheCategoryIsExist(String CATEGORY_NAME) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(CATEGORY_NAME)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }

    public void checkThatCategoryAddedSuccessfully(String categoryName) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(categoryName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, "new category");
    }

    public void checkThatShippingAddedSuccessfully(String companyName, String cost, String deliveryTime) {
        WebElement div = getDivContainsShippingCheckBox();
        try {
            div.findElement(By.xpath("//div[contains(text(), ' "+companyName+","+cost+","+deliveryTime+" ')]"));
        }catch (NoSuchElementException e){
            CheckIfTheCategoryOrTagAdded(false, "new shipping");
        }

//        List<WebElement> checkbox = div.findElements(By.tagName("div"));
//        for (WebElement element : checkbox) {
//            String shippingData = String.valueOf(element.findElement(By.tagName("input")).getAttribute("value"));
//            String[] parts = shippingData.split(",");
//            String part1 = parts[0];
//            String part2 = parts[1];
//            String part3 = parts[2];
//            if (part1.equals(companyName) && part2.equals(cost) && part3.equals(deliveryTime)) {
//                isFound = true;
//                break;
//            }
//        }
//        CheckIfTheCategoryOrTagAdded(isFound, "new shipping");
    }

    public void checkTheCategoryIsDeleted(String categoryName) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(categoryName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, "Checkbox");
    }

    public void checkTheTagIsExist(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }


    public void checkThatTagAddedSuccessfully(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, "new tag");
    }

    public void checkTheTagIsDeleted(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, "Checkbox");
    }


    public void checkDeleteTagDialogIsAppear() {
        WebElement getDialogAppears = getDeleteDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }

    public void checkDeleteTagDialogIsClosed() {
        WebElement getDialogClosed = getDeleteDialog();
        CheckIfNotNull(getDialogClosed, "dialog");
        CheckIfDialogDismissed(getDialogClosed, "dialog");
    }

}
