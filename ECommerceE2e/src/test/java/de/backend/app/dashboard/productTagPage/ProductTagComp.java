package de.backend.app.dashboard.productTagPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductTagComp extends ProductTagWebElement {

    public void checkTagsPageExists() {
        logger.info("checkTagsPageExists");
        WebElement getTagsHeading = getAllTagsHeadingOne();
        CheckIfNotNull(getTagsHeading, "getTagsHeading");
    }

    public void clickAddTag() {
        logger.info("clickAddTag");
        WebElement addTagButton = getAddTagButtonElement();
        CheckIfNotNull(addTagButton, "Add Tag Button");
        addTagButton.click();
    }

    public void checkTagDialogOpened() {
        logger.info("checkTagDialogOpened");
        WebElement openDialog = getAddTagDialogElement();
        CheckIfNotNull(openDialog, "Open Tag Dialog");
    }

    public void enterTagName(String tagName) {
        logger.info("enterTagName");
        WebElement addTagName = getTagNameInputElement();
        CheckIfNotNull(addTagName, "Add Tag Button");
        addTagName.clear();
        addTagName.sendKeys(tagName);
    }

    public void checkAddTagButtonIsExist() {
        logger.info("checkAddTagButtonIsExist");
        WebElement addTagButton = getAddTagNameButton();
        CheckIfNotNull(addTagButton, "Add Tag Button");
    }

    public void clickAddButtonInsideDialog() {
        logger.info("clickAddButtonInsideDialog");
        WebElement addTagButton = getAddTagNameButton();
        if (addTagButton.isEnabled()) {
            addTagButton.click();
        }
    }

    public void checkNoTagDuplicationOccurred(String tagName) {
        logger.info("checkNoTagDuplicationOccurred");
        boolean duplicationIsExist = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tagName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "Tag name");
    }

    public void clickAddTagButtonIsDisabled() {
        logger.info("clickAddTagButtonIsDisabled");
        WebElement addTagButton = getAddTagNameButton();
        CheckIfAddButtonIsDisabled(addTagButton, "Add Tag Button");
    }

    public void checkCloseTagButtonIsExist() {
        logger.info("checkCloseTagButtonIsExist");
        WebElement closeTagDialogButton = getClosedButtonInTagDialog();
        CheckIfNotNull(closeTagDialogButton, "Close Tag Button");
    }

    public void clickCloseTagButton() {
        logger.info("clickCloseTagButton");
        WebElement closeDialogButton = getClosedButtonInTagDialog();
        closeDialogButton.click();
    }

    public void checkTagDialogIsClosed() {
        logger.info("checkTagDialogIsClosed");
        WebElement tagDialogElement = getAddTagDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(tagDialogElement, "Tag Dialog Element");
        CheckIfDialogDismissed(tagDialogElement, "Tag Dialog Element");
    }

    public void clickDeleteTag(String tag) {
        logger.info("clickDeleteTag");
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tag)) {
                isFound = true;
                element.findElement(By.id("deleteTag")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, tag);
    }

    public void clickEditTag(String tag) {
        logger.info("clickEditTag");
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tag)) {
                isFound = true;
                element.findElement(By.id("editTag")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, tag);
    }

    public void checkConfirmationDialogAppears() {
        logger.info("checkConfirmationDialogAppears");
        WebElement confirmationEditingTagDialog = getConfirmationEditingTagDialog();
        CheckIfNotNull(confirmationEditingTagDialog, "confirmationEditingTagDialog");
    }


//    public void clickSaveOrDoNotSaveChangesButton(String SaveOrNot) {
//        logger.info("clickSaveOrDoNotSaveChangesButton");
//        List<WebElement> buttons = getConfirmEditingTagButtons();
//        CheckIfNotNullForLists(buttons, "Confirmation Editing Tags");
//        String saveButton = buttons.get(0).getText(); // Save
//        logger.debug("buttttttttttton Status: " + saveButton);
//        if (saveButton.equals(SaveOrNot)) {
//            buttons.get(0).click();
//            logger.debug("buttttttttttton: Save");
//        }else {
//            buttons.get(1).click();
//            logger.debug("buttttttttttton: Don't Save");
//        }
//    }

    public void clickSaveChangesButton(){
        logger.info("clickSaveChangesButton");
        WebElement save = getConfirmationEditingTagSaveButton();
        CheckIfNotNull(save, "save");
        logger.debug("buttttttttttton: " + save.getText());
        save.click();
    }

    public void clickDoNotSaveChangesButton(){
        logger.info("clickDoNotSaveChangesButton");
        WebElement doNotsave = getConfirmationEditingTagNotSave();
        CheckIfNotNull(doNotsave, "doNotsave");
        logger.debug("buttttttttttton: " + doNotsave.getText());
        doNotsave.click();
    }


    public void checkTheTagIsExist(String tagName) {
        logger.info("checkTheTagIsExist");
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, tagName);
    }

    public void checkAddOrUpdateTag(String tagName, String addOrUpdate){
        logger.info("checkAddOrUpdateTag");
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, addOrUpdate);
    }

    public void checkThatTagIsAddedSuccessfully(String tagName) {
        logger.info("checkThatTagAddedSuccessfully");
        checkAddOrUpdateTag(tagName, "the new tag");
    }

    public void checkThatTagIsUpdatedSuccessfully(String tagName){
        logger.info("checkThatTagIsUpdatedSuccessfully");
        checkAddOrUpdateTag(tagName, "the updated tag");
    }

    public void checkThatTagIsNotUpdated(String tagName){
        logger.info("checkThatTagIsNotUpdated");
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheTagAddedNotUpdated(isFound, "the updated tag");
    }



    public void checkTheTagIsDeleted(String tagName) {
        logger.info("checkTheTagIsDeleted");
        waitForAFixedPeriod(1);
        boolean isFound = false;
        List<WebElement> tags = getAllTags();
        for (WebElement element : tags) {
            String value = element.findElement(By.tagName("h4")).getText();
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, "Checkbox");
    }


    public void checkDeleteTagDialogIsAppear() {
        logger.info("checkDeleteTagDialogIsAppear");
        WebElement getDialogAppears = getDeleteDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }


    public void checkDeleteDialogIsClosed() {
        logger.info("checkDeleteDialogIsClosed");
        waitForElementNotVisible(getDriver(), 10, "swal2-html-container");
    }

    public void checkConfirmationDialogIsClosed(){
        logger.info("checkConfirmationDialogIsClosed");
        waitForElementNotVisible(getDriver(), ".swal2-confirm.swal2-styled");
    }

    public void clickOnApproveButton() {
        logger.info("clickOnApproveButton");
        List<WebElement> getAllButtons = getConfirmationButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void clickOnCancelButton() {
        logger.info("clickOnCancelButton");
        List<WebElement> getAllButtons = getCancelButtonTagDialog();
        getAllButtons.get(0).click();
    }
}
