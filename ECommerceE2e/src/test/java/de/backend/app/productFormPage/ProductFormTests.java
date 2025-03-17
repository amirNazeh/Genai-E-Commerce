package de.backend.app.productFormPage;

import de.backend.app.productCategoryPage.ProductCategoryTests;
import de.backend.app.utility.RandomMethods;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.ITestResult;

public class ProductFormTests extends ProductFormComp {

    ProductCategoryTests categoryTests = new ProductCategoryTests();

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

    // TEST ADD TAG BUTTON.
    @Test(priority = 2)
    public void checkTagCloseDialogButton() {
        checkCloseTagButtonIsExist();
        clickAddTag();
        checkTagDialogOpened();
        checkCloseTagButtonIsExist();
        clickCloseTagButton();
        checkTagDialogIsClosed();
    }

//     @Test(priority = 3)
//     public void checkAddEmptyTagName() {
//         clickAddTag();
//         checkTagDialogOpened();
//         enterTagName("");
//         checkAddTagButtonIsExist();
//         clickAddTagButtonIsDisabled();
//         clickCloseTagButton();
//         checkTagDialogIsClosed();
//     }

//     @Test(priority = 4)
//     public void checkAddInValidTagName() {
//         clickAddTag();
//         checkTagDialogOpened();
//         enterTagName("" + RandomMethods.generateRandomNumber(1001));
//         checkAddTagButtonIsExist();
//         clickAddTagButtonIsDisabled();
//         clickCloseTagButton();
//         checkTagDialogIsClosed();
//     }

//     @Test(priority = 5)
//     public void checkAddValidTagName() {
//         clickAddTag();
//         checkTagDialogOpened();
//         String validTagName = "Tag " + RandomMethods.generateRandomNumber(1001);
//         enterTagName(validTagName);
//         checkAddTagButtonIsExist();
//         clickAddButtonInsideDialog();
//         checkTagDialogIsClosed();
//         checkThatTagAddedSuccessfully(validTagName);
//     }

//     public void checkAddValidTagName(String tagName) {
//         clickAddTag();
//         checkTagDialogOpened();
//         enterTagName(tagName);
//         checkAddTagButtonIsExist();
//         clickAddButtonInsideDialog();
//         checkTagDialogIsClosed();
//         checkThatTagAddedSuccessfully(tagName);
//     }

//     @Test(priority = 6)
//     public void checkAddTagNameAddedPreviously() {
//         clickAddTag();
//         checkTagDialogOpened();
//         String validTagName = "Tag " + RandomMethods.generateRandomNumber(1001);
//         enterTagName(validTagName);
//         checkAddTagButtonIsExist();
//         checkNoTagDuplicationOccurred(validTagName);
//         clickAddButtonInsideDialog();
//         checkTagDialogIsClosed();
//         checkThatTagAddedSuccessfully(validTagName);
//     }

//     @Test(priority = 7)
//     public void checkCancelDeletingTag() {
//         String validTagName = "Tag " + RandomMethods.generateRandomNumber(1001);
//         checkAddValidTagName(validTagName);
//         clickOnTrashTagIcon(validTagName);
//         checkDeleteTagDialogIsAppear();
//         clickOnCancelButton();
//         checkDeleteDialogIsClosed();
//         checkTheTagIsExist(validTagName);
//     }

//     @Test(priority = 8)
//     public void checkDeleteTag() {
//         String validTagName = "Tag " + RandomMethods.generateRandomNumber(1001);
//         checkAddValidTagName(validTagName);
//         clickOnTrashTagIcon(validTagName);
//         checkDeleteTagDialogIsAppear();
//         clickOnApproveButton();
//         checkDeleteDialogIsClosed();
//         checkTheTagIsDeleted(validTagName);
//     }

//     @Test(priority = 9)
//     public void checkAddProductButtonWithOneSizeCase() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));

//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 10)
//     public void checkAddProductButtonWithNumberCase() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//         waitForAFixedPeriod(2);
//     }

//     @Test(priority = 11)
//     public void checkAddProductButtonWithMLSCase() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));

//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();
//         selectSizeL();
//         selectSizeXL();
//         selectSizeXXL();
//         selectSizeXXXL();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         fillProductColorOneStockField(4);
//         fillProductColorOneSKUField(4);
//         fillProductColorOnePriceField(4);
//         fillProductColorOneStockField(5);
//         fillProductColorOneSKUField(5);
//         fillProductColorOnePriceField(5);
//         fillProductColorOneStockField(6);
//         fillProductColorOneSKUField(6);
//         fillProductColorOnePriceField(6);
//         fillProductColorOneStockField(7);
//         fillProductColorOneSKUField(7);
//         fillProductColorOnePriceField(7);
//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(1);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 12)
//     public void checkAddProductWithOneSizeCaseWithoutImage() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         displayImageErrorMessage();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 13)
//     public void checkAddProductWithOneSizeCaseWithoutSelectingShipping() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());
//         checkShippingSectionHasCompany();
//         addNewProduct();
//         checkShippingMessageAppears();
//         checkThatProductIsNotAdded();

//     }

//     @Test(priority = 14)
//     public void checkSizePromotionSectionHasRemoveSectionIcon() {
//         clickOnAddSizePromotionButton(0);
//         checkThatNewSizePromotionSectionIsAdded();
//         clickOnRemoveSizePromotionSectionIcon(0);
// //        checkThatSizePromotionSectionIsRemoved();
//     }

//     @Test(priority = 15)
//     public void checkColorPromotionSectionHasRemoveSectionIcon() {
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         clickOnRemoveColorPromotionSectionIcon(0);
// //        checkThatColorPromotionSectionIsRemoved();
//     }


//     // PROMOTION NUMBER: start from 1 up to the number of your clicks in Add Promotion button
//     // SIZE NUMBER: (XS = 0) (S = 1) (M = 2) (L = 3) (XL = 4) (XXL = 5) (XXXL = 6)
//     private void addSizePromotionData(int sizeNumber, int promotionNumber) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionValue(index);
//         fillSizePromotionDiscountValue("" + RandomMethods.generateRandomNumber(100), index);
//         fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
//         fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     private void addSizePromotionData(int sizeNumber, int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionValue(index);
//         fillSizePromotionDiscountValue("" + discountValue, index);
//         fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
//         fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     private void addSizePromotionDataWithPercentageDiscountValue(int sizeNumber, int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillSizePromotionDiscountValue("" + discountValue, index);
//         fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
//         fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     private void addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(int sizeNumber, int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         String date = RandomMethods.getStartDate();
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillSizePromotionDiscountValue("" + discountValue, index);
//         fillSizePromotionStartDate(date, index);
//         fillSizePromotionEndDate(date, index);
//     }

//     private void addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(int sizeNumber, int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillSizePromotionDiscountValue("" + discountValue, index);
//         fillSizePromotionStartDate(RandomMethods.getEndDate(endDate), index);
//         fillSizePromotionEndDate(RandomMethods.getStartDate(), index);
//     }

//     private void addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(int sizeNumber, int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int s = sizeNumber - 1;
//         int startDate = RandomMethods.generateRandomNumber(9) + 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddSizePromotionButton(s);
//         checkThatNewSizePromotionSectionIsAdded();
//         fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillSizePromotionDiscountValue("" + discountValue, index);
//         fillSizePromotionStartDate(RandomMethods.getStartDateInPast(startDate), index);
//         fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     @Test(priority = 16)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         int mainPrice = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(0.0, mainPrice);

//         int oneSize = 1;
//         addSizePromotionData(oneSize, 1, RandomMethods.generateRandomNumber(mainPrice));
//         addSizePromotionData(oneSize, 2, RandomMethods.generateRandomNumber(mainPrice));

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 17)
//     public void addProductWithNumberCaseAndHasSizePromotionWithValidDiscountValue() {
// // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);
//         addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(mainPrice1));
//         addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(mainPrice1));

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);
//         addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(mainPrice2));
//         addSizePromotionData(2, 4, RandomMethods.generateRandomNumber(mainPrice2));


//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//         waitForAFixedPeriod(2);
//     }

//     @Test(priority = 18)
//     public void addProductWithMLSCaseAndHasSizePromotionWithValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);
//         addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(mainPrice1));
//         addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(mainPrice1));

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);
//         addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(mainPrice2));

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         int mainPrice3 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(3, mainPrice3);
//         addSizePromotionData(3, 4, RandomMethods.generateRandomNumber(mainPrice3));

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }


//     @Test(priority = 19)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         int oneSize = 1;
//         addSizePromotionDataWithPercentageDiscountValue(oneSize, 1, RandomMethods.generateRandomNumber(99) + 1);
//         addSizePromotionDataWithPercentageDiscountValue(oneSize, 2, RandomMethods.generateRandomNumber(99) + 1);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 20)
//     public void addProductWithNumberCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(99) + 1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(99) + 1);
//         addSizePromotionDataWithPercentageDiscountValue(2, 4, RandomMethods.generateRandomNumber(99) + 1);


//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//         waitForAFixedPeriod(2);
//     }

//     @Test(priority = 21)
//     public void addProductWithMLSCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(99) + 1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         addSizePromotionDataWithPercentageDiscountValue(3, 4, RandomMethods.generateRandomNumber(99) + 1);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 22)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         int mainPrice = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(0.0, mainPrice);

//         int oneSize = 1;
//         addSizePromotionData(oneSize, 1, RandomMethods.generateRandomNumber(21) + mainPrice + 1);
//         addSizePromotionData(oneSize, 2, RandomMethods.generateRandomNumber(21) + mainPrice + 1);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 22)
//     public void addProductWithNumberCaseAndHasSizePromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);
//         addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
//         addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);
//         addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);
//         addSizePromotionData(2, 4, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);


//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 23)
//     public void addProductWithMLSCaseAndHasSizePromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);
//         addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
//         addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);
//         addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         int mainPrice3 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(3, mainPrice3);
//         addSizePromotionData(3, 4, RandomMethods.generateRandomNumber(20) + 1 + mainPrice3);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 24)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         int oneSize = 1;
//         addSizePromotionDataWithPercentageDiscountValue(oneSize, 1, RandomMethods.generateRandomNumber(100) + 101);
//         addSizePromotionDataWithPercentageDiscountValue(oneSize, 2, RandomMethods.generateRandomNumber(100) + 101);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 25)
//     public void addProductWithNumberCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(100) + 101);
//         addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(100) + 101);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(100) + 101);
//         addSizePromotionDataWithPercentageDiscountValue(2, 4, RandomMethods.generateRandomNumber(100) + 101);


//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 26)
//     public void addProductWithMLSCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(100) + 101);
//         addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(100) + 101);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(100) + 101);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         addSizePromotionDataWithPercentageDiscountValue(3, 4, RandomMethods.generateRandomNumber(100) + 101);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     // Add Color Promotion
//     private void addColorPromotionData(int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectColorPromotionValue(index);
//         fillColorPromotionDiscountValue("" + discountValue, index);
//         fillColorPromotionStartDate(RandomMethods.getStartDate(), index);
//         fillColorPromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     private void addColorPromotionDataWithPercentageDiscountValue(int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillColorPromotionDiscountValue("" + discountValue, index);
//         fillColorPromotionStartDate(RandomMethods.getStartDate(), index);
//         fillColorPromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     private void addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillColorPromotionDiscountValue("" + discountValue, index);
//         fillColorPromotionStartDate(RandomMethods.getStartDate(), index);
//         fillColorPromotionEndDate(RandomMethods.getStartDate(), index);
//     }

//     private void addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillColorPromotionDiscountValue("" + discountValue, index);
//         fillColorPromotionStartDate(RandomMethods.getEndDate(endDate), index);
//         fillColorPromotionEndDate(RandomMethods.getStartDate(), index);
//     }

//     private void addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(int promotionNumber, int discountValue) {
//         int index = promotionNumber - 1;
//         int startDate = RandomMethods.generateRandomNumber(9) + 1;
//         int endDate = RandomMethods.generateRandomNumber(9) + 1;
//         clickOnAddColorPromotionButton();
//         checkThatNewColorPromotionSectionIsAdded();
//         fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
//         selectPromotionPercentage(index);
//         fillColorPromotionDiscountValue("" + discountValue, index);
//         fillColorPromotionStartDate(RandomMethods.getStartDateInPast(startDate), index);
//         fillColorPromotionEndDate(RandomMethods.getEndDate(endDate), index);
//     }

//     @Test(priority = 27)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         int mainPrice = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(0.0, mainPrice);
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionData(1, RandomMethods.generateRandomNumber(mainPrice));
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(mainPrice));

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }


//     @Test(priority = 28)
//     public void addProductWithNumberCaseAndHasColorPromotionWithValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         int discountValue = Math.min(mainPrice2, mainPrice1);
//         addColorPromotionData(1, RandomMethods.generateRandomNumber(discountValue));
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(discountValue));

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//         waitForAFixedPeriod(2);
//     }


//     @Test(priority = 29)
//     public void addProductWithMLSCaseAndHasColorPromotionWithValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         int mainPrice3 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(3, mainPrice3);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         int minPrice = Math.min(mainPrice1, mainPrice2);
//         int discountValue = Math.min(mainPrice3, minPrice);

//         addColorPromotionData(1, RandomMethods.generateRandomNumber(discountValue));
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(discountValue));

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }


//     @Test(priority = 30)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 31)
//     public void addProductWithNumberCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//         waitForAFixedPeriod(2);
//     }


//     @Test(priority = 32)
//     public void addProductWithMLSCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);

//         waitForAFixedPeriod(1);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         waitForAFixedPeriod(2);
//         checkThatProductIsAddedSuccessfully();
//     }

//     @Test(priority = 33)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         int mainPrice = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(0.0, mainPrice);

//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionData(1, RandomMethods.generateRandomNumber(21) + mainPrice + 1);
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(21) + mainPrice + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 34)
//     public void addProductWithNumberCaseAndHasColorPromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionData(1, RandomMethods.generateRandomNumber(21) + mainPrice1 + 1);
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(21) + mainPrice2 + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 35)
//     public void addProductWithMLSCaseAndHasColorPromotionWithInValidDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         int mainPrice1 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(1, mainPrice1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         int mainPrice2 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(2, mainPrice2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         int mainPrice3 = RandomMethods.generateRandomNumber(1001);
//         fillProductColorOnePriceField(3, mainPrice3);

//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionData(1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
//         addColorPromotionData(2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);
//         addColorPromotionData(3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice3);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 36)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 37)
//     public void addProductWithNumberCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 38)
//     public void addProductWithMLSCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);

//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
//         addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }

//     // TODO: Check the following methods
//     // TODO: SIZE PROMOTION & (THREE TYPES OF SIZING)

//     @Test(priority = 39)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         int oneSize = 1;
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(oneSize, 1, RandomMethods.generateRandomNumber(99) + 1);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 40)
//     public void addProductWithNumberCaseAndHasSizePromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 41)
//     public void addProductWithMLSCaseAndHasSizePromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         addSizePromotionDataWithPercentageDiscountValueAndEqualStartAndEndDate(3, 3, RandomMethods.generateRandomNumber(99) + 1);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 42)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         int oneSize = 1;
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(oneSize, 1, RandomMethods.generateRandomNumber(99) + 1);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 43)
//     public void addProductWithNumberCaseAndHasSizePromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 44)
//     public void addProductWithMLSCaseAndHasSizePromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         addSizePromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(3, 3, RandomMethods.generateRandomNumber(99) + 1);

//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 45)
//     public void addProductWithOneSizeCaseAndHasSizePromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();

//         int oneSize = 1;
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(oneSize, 1, RandomMethods.generateRandomNumber(99) + 1);

//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 46)
//     public void addProductWithNumberCaseAndHasSizePromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 47)
//     public void addProductWithMLSCaseAndHasSizePromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);

//         fillProductColorOnePriceField(1);
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(1, 1, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(2, 2, RandomMethods.generateRandomNumber(99) + 1);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);
//         addSizePromotionDataWithPercentageDiscountValueWithStartDateInPast(3, 3, RandomMethods.generateRandomNumber(99) + 1);


//         waitForAFixedPeriod(2);
//         chooseImageForProductColorOne(getImagesPaths());

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }


//     // TODO: COLOR PROMOTION & (THREE TYPES OF SIZING
//     @Test(priority = 48)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 49)
//     public void addProductWithNumberCaseAndHasColorPromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(2, RandomMethods.generateRandomNumber(99) + 1);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 50)
//     public void addProductWithMLSCaseAndHasColorPromotionWithEqualStartAndEndDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);

//         waitForAFixedPeriod(1);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEqualStartAndEndDate(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 51)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 52)
//     public void addProductWithNumberCaseAndHasColorPromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(2, RandomMethods.generateRandomNumber(99) + 1);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 53)
//     public void addProductWithMLSCaseAndHasColorPromotionWithEndDateBeforeStartDate() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);

//         waitForAFixedPeriod(1);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithEndDateBeforeStartDate(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 54)
//     public void addProductWithOneSizeCaseAndHasColorPromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectOneSizeTab();
//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();
//         fillProductColorOneStockField();
//         fillProductColorOneSKUField();
//         fillProductColorOnePriceField();
//         chooseImageForProductColorOne(getImagesPaths());

//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

//     @Test(priority = 55)
//     public void addProductWithNumberCaseAndHasColorPromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);

//         selectNumberTab();
//         fillSizeNumberField(1);
//         clickAddSizeButton();
//         fillSizeNumberField(2);
//         clickAddSizeButton();
//         fillSizeNumberField(3);

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);
//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         closeSizeNumber(3);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(2, RandomMethods.generateRandomNumber(99) + 1);


//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }


//     @Test(priority = 56)
//     public void addProductWithMLSCaseAndHasColorPromotionWithStartDateInPast() {
//         // navigate to Category page to add new category
//         openSideBar();
//         clickOnCategoryButton();
//         String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
//         categoryTests.checkAddValidCategory(categoryName);

//         // back to product form page
//         openSideBar();
//         clickOnAddProductButton();

//         fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
//         fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
//         fillProductDimensionsField(RandomMethods.generateRandomDimensions());
//         fillProductDescriptionField(RandomMethods.generateRandomText(8));
//         selectTheAddedCategory(categoryName);
//         String tagName = "tag" + RandomMethods.generateRandomNumber(101);
//         checkAddValidTagName(tagName);
//         selectTheAddedTag(tagName);
//         selectMLSTab();
//         selectSizeXS();
//         selectSizeS();
//         selectSizeM();

//         fillProductColorOneNameField(RandomMethods.generateRandomText(5));
//         fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
//         selectProductColorElement();
//         selectProductColorOneColor();
//         selectProductColorOneIsMainCheckbox();

//         fillProductColorOneStockField(1);
//         fillProductColorOneSKUField(1);
//         fillProductColorOnePriceField(1);

//         fillProductColorOneStockField(2);
//         fillProductColorOneSKUField(2);
//         fillProductColorOnePriceField(2);

//         fillProductColorOneStockField(3);
//         fillProductColorOneSKUField(3);
//         fillProductColorOnePriceField(3);

//         waitForAFixedPeriod(1);
//         chooseImageForProductColorOne(getImagesPaths());
//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(1, RandomMethods.generateRandomNumber(99) + 1);
//         addColorPromotionDataWithPercentageDiscountValueWithStartDateInPast(2, RandomMethods.generateRandomNumber(99) + 1);

//         checkShippingSectionHasCompany();
//         selectShippingCompany();
//         addNewProduct();
//         checkErrorDialogAppears();
//         checkThatProductIsNotAdded();
//     }

}
