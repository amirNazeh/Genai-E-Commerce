package de.backend.app.productformpage;

import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductFormTests extends ProductFormComp {

    String CATEGORY_NAME = "PC";
    String TAG_NAME = "Lenovo";
    String[] SHIPPING_DATA = {"J&T Express", "60", "3 days"};

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("product-From");
    } //4200 instead of 4300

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

    public void checkAddValidCategoryName(String categoryName) {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        enterCategoryName(categoryName);
        checkAddButtonIsExist();
        clickAddButton();
        checkDialogIsClosed();
        checkThatCategoryAddedSuccessfully(categoryName);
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

    public void checkAddValidTagName(String tagName) {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName(tagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagAddedSuccessfully(tagName);
    }

    @Test(priority = 13)
    public void checkAddTagNameAddedPreviously() {
        clickAddTag();
        checkTagDialogOpened();
        enterTagName(TAG_NAME);
        checkAddTagButtonIsExist();
        checkNoTagDuplicationOccurred(TAG_NAME);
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

    String[] imageArray = {"D:\\Cartoon\\Mr Ehab\\mreh.png", "D:\\Cartoon\\Mr Ehab\\im.png"};

    @Test(priority = 16)
    public void checkAddProductButtonWithOneSizeCase(){
        fillProductNameField("Samsung Galaxy A25");
        fillProductWeightField("200");
        fillProductDimensionsField("50*40*30");
        fillProductDescriptionField("ass");
        String categoryName = "cat" + RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        selectTheAddedCategory(categoryName);
        String tagName = "tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(tagName);
        selectTheAddedTag(tagName);
        selectOneSizeTab();
        fillProductColorOneNameField("a16");
        fillProductColorOneDescriptionField("description");
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();
        chooseImageForProductColorOne(imageArray);
        waitForAFixedPeriod(2);
        selectShippingCompany();
        addNewProduct();
    }

    @Test(priority = 17)
    public void checkAddProductButtonWithNumberCase(){
        fillProductNameField("Samsung Galaxy A25");
        fillProductWeightField("200");
        fillProductDimensionsField("50*40*30");
        fillProductDescriptionField("ass");
        String categoryName = "cat" + RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        selectTheAddedCategory(categoryName);
        String tagName = "tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(tagName);
        selectTheAddedTag(tagName);
        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField("a16");
        fillProductColorOneDescriptionField("description");
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        fillProductColorOnePriceField(1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);

        closeSizeNumber(3);
        chooseImageForProductColorOne(imageArray);
        waitForAFixedPeriod(2);
        selectShippingCompany();
        addNewProduct();
    }

/*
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
 */
}