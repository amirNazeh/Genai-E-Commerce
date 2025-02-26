package de.backend.app.productformpage;

import de.backend.app.utility.RandomMethods;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductFormTests extends ProductFormComp {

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

    @Test(priority = 7)
    public void checkCancelDeletingCategory(){
        String categoryName = "Cat "+RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        checkCategoryIsExist();
        clickOnTrashIcon(categoryName);
        checkDialogIsAppear();
        clickOnCancelButton();
        checkDeleteDialogIsClosed();
        checkTheCategoryIsExist(categoryName);
    }

    @Test(priority = 8)
    public void checkDeleteCategory() {
        String categoryName = "Cat "+RandomMethods.generateRandomNumber(101);
        checkAddValidCategoryName(categoryName);
        checkCategoryIsExist();
        clickOnTrashIcon(categoryName);
        checkDialogIsAppear();
        clickOnApproveButton();
        checkDeleteDialogIsClosed();
        checkTheCategoryIsDeleted(categoryName);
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
        String validTagName = "Tag "+RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(validTagName);
        clickOnTrashTagIcon(validTagName);
        checkDeleteTagDialogIsAppear();
        clickOnCancelButton();
        checkDeleteDialogIsClosed();
        checkTheTagIsExist(validTagName);
    }

    @Test(priority = 15)
    public void checkDeleteTag() {
        String validTagName = "Tag "+RandomMethods.generateRandomNumber(101);
        checkAddValidTagName(validTagName);
        clickOnTrashTagIcon(validTagName);
        checkDeleteTagDialogIsAppear();
        clickOnApproveButton();
        checkDeleteDialogIsClosed();
        waitForAFixedPeriod(2);
        checkTheTagIsDeleted(validTagName);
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
        checkShippingSectionHasCompany();
        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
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
        checkShippingSectionHasCompany();
        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }

    @Test(priority = 18)
    public void checkAddProductButtonWithMLSCase(){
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
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();
        selectSizeL();
        selectSizeXL();
        selectSizeXXL();
        selectSizeXXXL();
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
        checkShippingSectionHasCompany();
        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 19)
    public void checkAddProductWithOneSizeCaseWithoutImage(){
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
        checkShippingSectionHasCompany();
        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkErrorDialogAppears();
    }

    @Test(priority = 20)
    public void checkAddProductWithOneSizeCaseWithoutSelectingShipping(){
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
        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());
        checkShippingSectionHasCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkShippingMessageAppears();
    }

    @Test(priority = 21)
    public void checkSizePromotionSectionHasRemoveSectionIcon(){
        clickOnAddSizePromotionButton();
        checkThatNewSizePromotionSectionIsAdded();
        clickOnRemoveSizePromotionSectionIcon(0);
//        checkThatSizePromotionSectionIsRemoved();
    }

    @Test(priority = 22)
    public void checkColorPromotionSectionHasRemoveSectionIcon(){
        clickOnAddColorPromotionButton();
        checkThatNewColorPromotionSectionIsAdded();
        clickOnRemoveColorPromotionSectionIcon(0);
//        checkThatColorPromotionSectionIsRemoved();
    }

    @Test(priority = 23)
    public void addProductWithOneSizeSelectionAndHasPromotion(){
//        fillProductNameField(RandomMethods.generateRandomText(5)+"Product");
//        fillProductWeightField(""+RandomMethods.generateRandomNumber(101));
//        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//        fillProductDescriptionField(RandomMethods.generateRandomText(8));
//        String categoryName = "cat" + RandomMethods.generateRandomNumber(101);
//        checkAddValidCategoryName(categoryName);
//        selectTheAddedCategory(categoryName);
//        String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//        checkAddValidTagName(tagName);
//        selectTheAddedTag(tagName);
//        selectOneSizeTab();
//        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//        selectProductColorOneColor();
//        selectProductColorOneIsMainCheckbox();
//        fillProductColorOneStockField();
//        fillProductColorOneSKUField();
//        fillProductColorOnePriceField();
        clickOnAddSizePromotionButton();
        checkThatNewSizePromotionSectionIsAdded();
        
//        chooseImageForProductColorOne(getImagesPaths());
//        waitForAFixedPeriod(2);
//        checkShippingSectionHasCompany();
//        selectShippingCompany();
//        addNewProduct();
//        waitForAFixedPeriod(2);
//        checkThatProductIsAddedSuccessfully();
    }
}