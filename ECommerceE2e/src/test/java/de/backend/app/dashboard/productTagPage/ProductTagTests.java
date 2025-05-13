package de.backend.app.dashboard.productTagPage;

import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTagTests extends ProductTagComp {

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("tags");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void checkTagsPageLoaded() {
        logger.debug("check Tags Page Loaded");
        checkTagsPageExists();
        System.out.println("The drive is running");
    }

    @Test(priority = 2)
    public void checkTagCloseDialogButton() {
        clickAddTag();
        checkTagDialogOpened();
        checkCloseTagButtonIsExist();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 3)
    public void checkAddEmptyTagName() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName("");
        checkAddTagButtonIsExist();
        clickAddTagButtonIsDisabled();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 4)
    public void checkAddInValidTagName() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName("" + RandomMethods.generateRandomNumber(10001));
        checkAddTagButtonIsExist();
        clickAddTagButtonIsDisabled();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 5)
    public void checkAddValidTagName() {
        clickAddTag();
        checkTagDialogOpened();
        String validTagName = "T" + RandomMethods.generateRandomNumber(10001);
        enterTagName(validTagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagIsAddedSuccessfully(validTagName);
    }

    public void checkAddValidTagName(String tagName) {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName(tagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagIsAddedSuccessfully(tagName);
    }

    @Test(priority = 6)
    public void checkAddTagNameAddedPreviously() {
        clickAddTag();
        checkTagDialogOpened();
        String validTagName = "T" + RandomMethods.generateRandomNumber(10001);
        enterTagName(validTagName);
        checkAddTagButtonIsExist();
        checkNoTagDuplicationOccurred(validTagName);
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagIsAddedSuccessfully(validTagName);
    }

    @Test(priority = 7)
    public void checkCancelDeletingTag() {
        String validTagName = "T" + RandomMethods.generateRandomNumber(10001);
        checkAddValidTagName(validTagName);
        clickDeleteTag(validTagName);
        checkDeleteTagDialogIsAppear();
        clickOnCancelButton();
        checkDeleteDialogIsClosed();
        checkTheTagIsExist(validTagName);
    }

    @Test(priority = 8)
    public void checkDeleteTag() {
        String validTagName = "Tagtog" + RandomMethods.generateRandomNumber(10001);
        checkAddValidTagName(validTagName);
        clickDeleteTag(validTagName);
        checkDeleteTagDialogIsAppear();
        clickOnApproveButton();
        checkDeleteDialogIsClosed();
        checkTheTagIsDeleted(validTagName);
    }

    // TODO: Error
    @Test(priority = 9)
    public void checkEditTag() {
        String validTagName = "Tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(validTagName);
        clickEditTag(validTagName);
        checkTagDialogOpened();
        String newValidTagName = "newTag" + RandomMethods.generateRandomNumber(101);
        enterTagName(newValidTagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkConfirmationDialogAppears();
        clickSaveChangesButton();
//        checkConfirmationDialogIsClosed(); // Not measured because it is same as the error dialog
        checkThatTagIsUpdatedSuccessfully(newValidTagName);
    }

    @Test(priority = 10)
    public void checkCancelEditingTag() {
        String validTagName = "Tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(validTagName);
        clickEditTag(validTagName);
        checkTagDialogOpened();
        String newValidTagName = "newTag" + RandomMethods.generateRandomNumber(101);
        enterTagName(newValidTagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkConfirmationDialogAppears();
        clickDoNotSaveChangesButton();
        checkConfirmationDialogIsClosed();
        checkThatTagIsNotUpdated(newValidTagName);
    }

    @Test(priority = 11)
    public void checkCloseEditTagDialog() {
        String validTagName = "Tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(validTagName);
        clickEditTag(validTagName);
        checkTagDialogOpened();
        checkCloseTagButtonIsExist();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

}
