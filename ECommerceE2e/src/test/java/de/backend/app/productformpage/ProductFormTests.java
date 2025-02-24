package de.backend.app.productformpage;

import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductFormTests extends ProductFormComp {

    String CATEGORY_NAME = "PC";
    String TAG_NAME = "Lenovo";

    @BeforeMethod
    public void setUp() {
        setUpTheDriver("product-From");
    } //4200 instead of 4300

//	@AfterMethod(alwaysRun = true)
//	public void tearDown(ITestResult result) {
//		closeDriver(result);
//	}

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
        enterCategoryName(""+RandomMethods.generateRandomNumber(101));
        checkAddButtonIsExist();
        clickAddButtonIsDisabled();
        clickCloseButton();
        checkDialogIsClosed();
    }

    @Test(priority = 5)
    public void checkAddValidCategoryName() {
        clickAddCategoryButton();
        checkCategoryDialogOpened();
        String validCatName = "Cat "+RandomMethods.generateRandomNumber(3);
        enterCategoryName(validCatName);
        checkAddButtonIsExist();
        clickAddButton();
        checkDialogIsClosed();
        checkThatCategoryAddedSuccessfully(validCatName);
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
        String validCatName = "Cat "+RandomMethods.generateRandomNumber(101);
        enterCategoryName(validCatName);
        checkAddButtonIsExist();
        checkNoDuplicationOccurred(validCatName);
        clickAddButton();
        checkDialogIsClosed();
        checkTheCategoryIsExist(validCatName);
    }

    // TODO: ..........................................................................
    @Test(priority = 7)
    public void checkCancelDeletingCategory(){
        String categoryName = "Cat "+RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
//        enterCategoryName(categoryName);
        checkCategoryIsExist();
//        clickOnTrashIcon(0);
        clickOnTrashIcon(categoryName);
        checkDialogIsAppear();
        clickOnCancelButton();
//        checkDeleteCategoryDialogIsClosed();
        checkTheCategoryIsExist(CATEGORY_NAME);
    }

    @Test(priority = 8)
    public void checkDeleteCategory() {
        String categoryName = "Cat "+RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        checkCategoryIsExist();
//        clickOnTrashIcon(0); // Delete item index = 0
        clickOnTrashIcon(categoryName);
        checkDialogIsAppear();
        clickOnApproveButton();
//        checkDeleteCategoryDialogIsClosed();
        waitForAFixedPeriod(2);
//        checkTheCategoryIsDeleted(categoryName);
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
        enterTagName(""+RandomMethods.generateRandomNumber(101));
        checkAddTagButtonIsExist();
        clickAddTagButtonIsDisabled();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

    @Test(priority = 12)
    public void checkAddValidTagName() {
        clickAddTag();
        checkTagDialogOpened();
        String validTagName = "Tag "+RandomMethods.generateRandomNumber(101);
        enterTagName(validTagName);
        checkAddTagButtonIsExist();
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagAddedSuccessfully(validTagName);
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
        String validTagName = "Tag "+RandomMethods.generateRandomNumber(101);
        enterTagName(validTagName);
        checkAddTagButtonIsExist();
        checkNoTagDuplicationOccurred(validTagName);
        clickAddButtonInsideDialog();
        checkTagDialogIsClosed();
        checkThatTagAddedSuccessfully(validTagName);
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

    @Test(priority = 16)
    public void checkAddProductButtonWithOneSizeCase(){
        fillProductNameField(RandomMethods.generateRandomText(5)+"Product");
        fillProductWeightField(""+RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        String categoryName = "cat" + RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        selectTheAddedCategory(categoryName);
        String tagName = "tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(tagName);
        selectTheAddedTag(tagName);
        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();
        chooseImageForProductColorOne(getImagesPaths());
        waitForAFixedPeriod(2);
        selectShippingCompany();
        addNewProduct();
    }

    @Test(priority = 17)
    public void checkAddProductButtonWithNumberCase(){
        fillProductNameField(RandomMethods.generateRandomText(5)+"Product");
        fillProductWeightField(""+RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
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

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        fillProductColorOnePriceField(1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);

        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());
        waitForAFixedPeriod(2);
        selectShippingCompany();
        addNewProduct();
    }

    @Test(priority = 18)
    public void checkAddProductButtonWithMLSCase(){
        fillProductNameField(RandomMethods.generateRandomText(5)+"Product");
        fillProductWeightField(""+RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        String categoryName = "cat" + RandomMethods.generateRandomNumber(101);
//        checkAddValidCategoryName(categoryName);
//        selectTheAddedCategory(categoryName);
        String tagName = "tag" + RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(tagName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSize(0);//S
        selectSize(1);
        selectSize(2);
//        selectSizeXS();
//        selectSizeS();
//        selectSizeM();
//        selectSizeL();
//        selectSizeXL();
//        selectSizeXXL();
//        selectSizeXXXL();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        fillProductColorOnePriceField(1);
        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);
        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        fillProductColorOnePriceField(3);
        fillProductColorOneStockField(4);
        fillProductColorOneSKUField(4);
        fillProductColorOnePriceField(4);
        fillProductColorOneStockField(5);
        fillProductColorOneSKUField(5);
        fillProductColorOnePriceField(5);
        fillProductColorOneStockField(6);
        fillProductColorOneSKUField(6);
        fillProductColorOnePriceField(6);
        fillProductColorOneStockField(7);
        fillProductColorOneSKUField(7);
        fillProductColorOnePriceField(7);
        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());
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