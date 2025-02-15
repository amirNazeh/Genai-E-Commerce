package de.backend.app.productformpage;

import org.testng.ITestResult;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductFormTests extends ProductFormComp {

    String CATEGORY_NAME = "PC";
    String TAG_NAME = "Mobile";
    String[] SHIPPING_DATA = {"J&T Express", "60", "3 days"};

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("product-From");
    }

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {
		closeDriver(result);
	}

    @Test(priority = 1)
    public void checkProductFormPageLoaded() {
        logger.debug("Product Form Page Loaded");
        checkProductFormPageExist();
        System.out.println("The drive is running");
    }

    // TEST ADD CATEGORY BUTTON.
    @Test(priority = 2)
    public void checkCategoryCloseDialogButton() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        checkClosedButtonIsExist();
        clickCloseButton();
        checkDialogIsClosed();
    }

    @Test(priority = 3)
    public void checkAddEmptyCategoryName() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        enterCategoryName("");
        checkAddButtonIsExist();
        clickAddButtonIsDisabled();
        clickCloseButton();
        checkDialogIsClosed();
    }

    @Test(priority = 4)
    public void checkAddInValidCategoryName() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        enterCategoryName("165");
        checkAddButtonIsExist();
        clickAddButtonIsDisabled();
        clickCloseButton();
        checkDialogIsClosed();
    }

    @Test(priority = 5)
    public void checkAddValidCategoryName() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        enterCategoryName(CATEGORY_NAME);
        checkAddButtonIsExist();
        clickAddButton();
        checkDialogIsClosed();
        checkThatCategoryAddedSuccessfully(CATEGORY_NAME);
    }

    @Test(priority = 6)
    public void checkAddCategoryNameAddedPreviously() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        enterCategoryName(CATEGORY_NAME);
        checkAddButtonIsExist();
        checkNoDuplicationOccurred(CATEGORY_NAME); // [BUG] Accept duplicated values
        clickAddButton();
        checkDialogIsClosed();
        checkTheCategoryIsExist(CATEGORY_NAME);
    }

    @Test(priority = 7)
    public void checkCancelDeletingCategory(){
        checkCategoryIsExist();
        clickOnTrashIcon(0);
        checkDialogIsAppear();
        clickOnCancelButton();
//        checkDeleteCategoryDialogIsClosed();
        checkTheCategoryIsExist(CATEGORY_NAME);
    }

    @Test(priority = 8)
    public void checkDeleteCategory() {
        checkCategoryIsExist();
        clickOnTrashIcon(0); // Delete item index = 0
        checkDialogIsAppear();
        clickOnApproveButton();
//        checkDeleteCategoryDialogIsClosed();
        waitForAFixedPeriod(2);
        checkTheCategoryIsDeleted(CATEGORY_NAME);
    }
    

    // TEST ADD TAG BUTTON.
    @Test(priority = 9)
    public void checkTagCloseDialogButton() {
        clickAddTag();
        checkTagDialogOpened();
        checkCloseTagButtonIsExist();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 10)
    public void checkAddEmptyTagName() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName("");
        checkAddTagButtonIsExist();
        clickAddTagButtonIsDisabled();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 11)
    public void checkAddInValidTagName() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName("123");
        checkAddTagButtonIsExist();
        clickAddTagButtonIsDisabled();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 12)
    public void checkAddValidTagName() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName(TAG_NAME);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagAddedSuccessfully(TAG_NAME);
    }

    @Test(priority = 13)
    public void checkAddTagNameAddedPreviously() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName(TAG_NAME);
        checkAddTagButtonIsExist();
        checkNoTagDuplicationOccurred(TAG_NAME); // [BUG] Accept duplicated values
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagAddedSuccessfully(TAG_NAME);
    }

    @Test(priority = 14)
    public void checkCancelDeletingTag(){
        waitForAFixedPeriod(1);
        checkTagIsExist();
        clickOnTrashTagIcon(0);
        checkDeleteTagDialogIsAppear();
        clickOnCancelButton();
//        checkDeleteTagDialogIsClosed();
        checkTheTagIsExist(TAG_NAME);
    }

    @Test(priority = 15)
    public void checkDeleteTag() {
        waitForAFixedPeriod(1);
        checkTagIsExist();
        clickOnTrashTagIcon(0); // Delete item index = 0
        checkDeleteTagDialogIsAppear();
        clickOnApproveButton();
//        checkDeleteTagDialogIsClosed();
        waitForAFixedPeriod(3);
        checkTheTagIsDeleted(TAG_NAME);
    }

    // TEST ADD SHIPPING BUTTON.
    @Test(priority = 16)
    public void checkShippingCloseDialogButton() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        checkCloseShippingButtonIsExist();
        clickCloseShippingButton();
        checkShippingDialogIsClosed();
    }

    @Test(priority = 17)
    public void checkAddShippingData() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        enterShippingData(SHIPPING_DATA[0],SHIPPING_DATA[1],SHIPPING_DATA[2]);
        clickAddShippingButtonInsideDialog();
        checkShippingDialogIsClosed();
        waitForAFixedPeriod(2);
        checkThatShippingAddedSuccessfully(SHIPPING_DATA[0],SHIPPING_DATA[1],SHIPPING_DATA[2]);
    }

    @Test(priority = 18)
    public void checkAddInValidShippingCompanyName() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        enterShippingData("1123",SHIPPING_DATA[1],SHIPPING_DATA[2]);
        checkAddShippingButtonIsDisabled();
        clickCloseShippingButton();
        checkShippingDialogIsClosed();
    }

    @Test(priority = 19)
    public void checkAddInValidShippingCost() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        enterShippingData(SHIPPING_DATA[0],"fifty EGP",SHIPPING_DATA[2]);
        checkAddShippingButtonIsDisabled();
        clickCloseShippingButton();
        checkShippingDialogIsClosed();
    }

    // TODO: Discuss Delivery Time Field
    @Test(priority = 20)
    public void checkAddEmptyShippingData() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        enterShippingData("","20","");
        checkAddShippingButtonIsDisabled();
        clickCloseShippingButton();
        checkShippingDialogIsClosed();
    }

    @Test(priority = 21)
    public void checkAddShippingDataAddedPreviously() throws InterruptedException {
        clickAddShippingButton();
        checkShippingDialogOpened();
        enterShippingData(SHIPPING_DATA[0],SHIPPING_DATA[1],SHIPPING_DATA[2]);
        checkAddShippingButtonIsEnabled();
        checkNoDuplicationOccurredInShipping(SHIPPING_DATA[0],SHIPPING_DATA[1],SHIPPING_DATA[2]);
        clickAddShippingButtonInsideDialog();
        checkShippingDialogIsClosed();
        waitForAFixedPeriod(2);
        checkThatShippingAddedSuccessfully(SHIPPING_DATA[0],SHIPPING_DATA[1],SHIPPING_DATA[2]);
    }

    /*
    @Test(priority = 7)
    public void checkCancelDeletingCategory(){
        checkCategoryIsExist();
        clickOnTrashIcon(0);
        checkDialogIsAppear();
        clickOnCancelButton();
//        checkDeleteCategoryDialogIsClosed();
        checkTheCategoryIsExist(CATEGORY_NAME);
    }

    @Test(priority = 8)
    public void checkDeleteCategory() {
        checkCategoryIsExist();
        clickOnTrashIcon(0); // Delete item index = 0
        checkDialogIsAppear();
        clickOnApproveButton();
//        checkDeleteCategoryDialogIsClosed();
        waitForAFixedPeriod(2);
        checkTheCategoryIsDeleted(CATEGORY_NAME);
    }
     */


//    // TEST CHOOSE IMAGE(S) BUTTON
//    @Test(priority = 17)
//    public void checkChooseImageButton(){
////        checkChooseButtinIssExist();
//    }

}