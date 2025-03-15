package de.backend.app.productCategoryPage;

import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductCategoryTests extends ProductCategoryComp {

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("categories");
    } //4200 instead of 4300

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void checkCategoryDialogHasCloseButton() {
        checkDialogIsClosed();
        clickAddCategoryButton();
        checkDialogIsClosed();
        checkCategoryDialogOpened();
        checkDialogIsClosed();
        clickCloseDialogButton();
        checkCategoryDialogOpened();
        checkCategoryDialogOpened();
        checkCategoryDialogOpened();
        checkDialogIsClosed();
    }

    @Test(priority = 2)
    public void checkAddValidCategory() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        String validCatName = "Cat " + RandomMethods.generateRandomNumber(1001);
        uploadCategoryImage(getImagePath());
        enterCategoryName(validCatName);
        checkNoDuplicationOccurred(validCatName);
        clickAddButton();
        checkDialogIsClosed();
        checkThatCategoryAddedSuccessfully(validCatName);
    }

    public void checkAddValidCategory(String CatName) {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        uploadCategoryImage(getImagePath());
        enterCategoryName(CatName);
        checkNoDuplicationOccurred(CatName);
        clickAddButton();
        checkDialogIsClosed();
        checkThatCategoryAddedSuccessfully(CatName);
    }

    // @Test(priority = 3)
    // public void checkAddEmptyCategoryName() {
    //     clickAddCategoryButton();
    //     checkCategoryDialogOpened();
    //     uploadCategoryImage(getImagePath());
    //     enterCategoryName("");
    //     clickAddButtonIsDisabled();
    //     clickCloseDialogButton();
    //     checkDialogIsClosed();
    // }

    // @Test(priority = 4)
    // public void checkAddInValidCategoryName() {
    //     clickAddCategoryButton();
    //     checkCategoryDialogOpened();
    //     uploadCategoryImage(getImagePath());
    //     enterCategoryName("" + RandomMethods.generateRandomNumber(101));
    //     clickAddButtonIsDisabled();
    //     clickCloseDialogButton();
    //     checkDialogIsClosed();
    // }

    // @Test(priority = 5)
    // public void checkAddEmptyCategoryImage() {
    //     clickAddCategoryButton();
    //     checkCategoryDialogOpened();
    //     enterCategoryName("Cat " + RandomMethods.generateRandomNumber(1001));
    //     clickAddButtonIsDisabled();
    //     clickCloseDialogButton();
    //     checkDialogIsClosed();
    // }

    // @Test(priority = 6)
    // public void checkAddCategoryNameAddedPreviously() {
    //     // 1st iteration
    //     clickAddCategoryButton();
    //     checkCategoryDialogOpened();
    //     String validCatName = "Cat " + RandomMethods.generateRandomNumber(1001);
    //     uploadCategoryImage(getImagePath());
    //     enterCategoryName(validCatName);
    //     checkNoDuplicationOccurred(validCatName);
    //     clickAddButton();
    //     checkDialogIsClosed();
    //     checkThatCategoryAddedSuccessfully(validCatName);
    //     // 2nd iteration
    //     waitForAFixedPeriod(2);
    //     clickAddCategoryButton();
    //     checkCategoryDialogOpened();
    //     uploadCategoryImage(getImagePath());
    //     enterCategoryName(validCatName);
    //     clickAddButton();
    //     checkDialogIsClosed();
    //     waitForAFixedPeriod(2);
    //     checkErrorDialogAppears();
    //     clickOkButton();
    //     checkThatCategoryAddedOnce(validCatName);
    // }

    // @Test(priority = 7)
    // public void checkCancelDeletingCategory() {
    //     String categoryName = "Cat " + RandomMethods.generateRandomNumber(1001);
    //     checkAddValidCategory(categoryName);
    //     waitForAFixedPeriod(2);
    //     clickOnDeleteCategoryButton(categoryName);
    //     checkDialogAppears();
    //     clickOnCancelButton();
    //     checkDeleteDialogIsClosed();
    //     checkTheCategoryIsExist(categoryName);
    // }

    // @Test(priority = 8)
    // public void checkDeleteCategory() {
    //     String categoryName = "Cat " + RandomMethods.generateRandomNumber(1001);
    //     checkAddValidCategory(categoryName);
    //     waitForAFixedPeriod(2);
    //     clickOnDeleteCategoryButton(categoryName);
    //     waitForAFixedPeriod(1);
    //     checkDialogAppears();
    //     clickOnApproveButton();
    //     checkDeleteDialogIsClosed();
    //     checkTheCategoryIsDeleted(categoryName);
    // }

}
