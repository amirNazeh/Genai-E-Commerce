package de.backend.app.productFormPage;

import de.backend.app.dashboard.productTagPage.ProductTagTests;
import de.backend.app.productCategoryPage.ProductCategoryTests;
import de.backend.app.utility.RandomMethods;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.ITestResult;

public class ProductFormTests extends ProductFormComp {

    ProductCategoryTests categoryTests = new ProductCategoryTests();
    ProductTagTests tagTests = new ProductTagTests();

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

    @Test(priority = 2)
    public void checkAddProductButtonWithOneSizeCase() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "c" + RandomMethods.generateRandomNumber(10001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));

        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 3)
    public void checkAddProductButtonWithNumberCase() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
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

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }

    @Test(priority = 4)
    public void checkAddProductButtonWithMLSCase() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));

        selectTheAddedCategory(categoryName);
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
        selectProductColorElement();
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

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(1);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 5)
    public void checkAddProductWithOneSizeCaseWithoutImage() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);

        selectTheAddedTag(tagName);
        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();

        selectShippingCompany();
        addNewProduct();
        displayImageErrorMessage();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 6)
    public void checkAddProductWithOneSizeCaseWithoutSelectingShipping() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);

        selectTheAddedTag(tagName);
        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();
        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        addNewProduct();
        checkShippingMessageAppears();
        checkThatProductIsNotAdded();

    }

    @Test(priority = 7)
    public void checkSizePromotionSectionHasRemoveSectionIcon() {
        clickOnAddSizePromotionButton(0);
        checkThatNewSizePromotionSectionIsAdded();
        clickOnRemoveSizePromotionSectionIcon(0);
//        checkThatSizePromotionSectionIsRemoved();
    }

    @Test(priority = 8)
    public void checkColorPromotionSectionHasRemoveSectionIcon() {
        clickOnAddColorPromotionButton();
        checkThatNewColorPromotionSectionIsAdded();
        clickOnRemoveColorPromotionSectionIcon(0);
//        checkThatColorPromotionSectionIsRemoved();
    }


    // PROMOTION NUMBER: start from 1 up to the number of your clicks in Add Promotion button
    // SIZE NUMBER: (XS = 0) (S = 1) (M = 2) (L = 3) (XL = 4) (XXL = 5) (XXXL = 6)
    private void addSizePromotionData(int sizeNumber, int promotionNumber) {
        int index = promotionNumber - 1;
        int s = sizeNumber - 1;
        int endDate = RandomMethods.generateRandomNumber(9) + 1;
        clickOnAddSizePromotionButton(s);
        checkThatNewSizePromotionSectionIsAdded();
        fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
        selectPromotionValue(index);
        fillSizePromotionDiscountValue("" + RandomMethods.generateRandomNumber(100), index);
        fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
        fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
    }

    private void addSizePromotionData(int sizeNumber, int promotionNumber, int discountValue) {
        int index = promotionNumber - 1;
        int s = sizeNumber - 1;
        int endDate = RandomMethods.generateRandomNumber(9) + 1;
        clickOnAddSizePromotionButton(s);
        checkThatNewSizePromotionSectionIsAdded();
        fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
        selectPromotionValue(index);
        fillSizePromotionDiscountValue("" + discountValue, index);
        fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
        fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
    }

    private void addSizePromotionDataWithPercentageDiscountValue(int sizeNumber, int promotionNumber, int discountValue) {
        int index = promotionNumber - 1;
        int s = sizeNumber - 1;
        int endDate = RandomMethods.generateRandomNumber(9) + 1;
        clickOnAddSizePromotionButton(s);
        checkThatNewSizePromotionSectionIsAdded();
        fillSizePromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
        selectPromotionPercentage(index);
        fillSizePromotionDiscountValue("" + discountValue, index);
        fillSizePromotionStartDate(RandomMethods.getStartDate(), index);
        fillSizePromotionEndDate(RandomMethods.getEndDate(endDate), index);
    }

    @Test(priority = 9)
    public void addProductWithOneSizeCaseAndHasSizePromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));

        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        int mainPrice = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(0.0, mainPrice);

        int oneSize = 1;
        addSizePromotionData(oneSize, 1, RandomMethods.generateRandomNumber(mainPrice));
        addSizePromotionData(oneSize, 2, RandomMethods.generateRandomNumber(mainPrice));

        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 10)
    public void addProductWithNumberCaseAndHasSizePromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);
        addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(mainPrice1));
        addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(mainPrice1));

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);
        addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(mainPrice2));
        addSizePromotionData(2, 4, RandomMethods.generateRandomNumber(mainPrice2));


        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }

    @Test(priority = 11)
    public void addProductWithMLSCaseAndHasSizePromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);

        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);
        addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(mainPrice1));
        addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(mainPrice1));

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);
        addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(mainPrice2));

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        int mainPrice3 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(3, mainPrice3);
        addSizePromotionData(3, 4, RandomMethods.generateRandomNumber(mainPrice3));

        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 12)
    public void addProductWithOneSizeCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();

        int oneSize = 1;
        addSizePromotionDataWithPercentageDiscountValue(oneSize, 1, RandomMethods.generateRandomNumber(99) + 1);
        addSizePromotionDataWithPercentageDiscountValue(oneSize, 2, RandomMethods.generateRandomNumber(99) + 1);

        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 13)
    public void addProductWithNumberCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        fillProductColorOnePriceField(1);
        addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(99) + 1);
        addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(99) + 1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);
        addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(99) + 1);
        addSizePromotionDataWithPercentageDiscountValue(2, 4, RandomMethods.generateRandomNumber(99) + 1);


        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }

    @Test(priority = 14)
    public void addProductWithMLSCaseAndHasSizePromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        fillProductColorOnePriceField(1);
        addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(99) + 1);
        addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(99) + 1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);
        addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(99) + 1);

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        fillProductColorOnePriceField(3);
        addSizePromotionDataWithPercentageDiscountValue(3, 4, RandomMethods.generateRandomNumber(99) + 1);

        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 15)
    public void addProductWithOneSizeCaseAndHasSizePromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        int mainPrice = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(0.0, mainPrice);

        int oneSize = 1;
        addSizePromotionData(oneSize, 1, RandomMethods.generateRandomNumber(21) + mainPrice + 1);
        addSizePromotionData(oneSize, 2, RandomMethods.generateRandomNumber(21) + mainPrice + 1);

        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 16)
    public void addProductWithNumberCaseAndHasSizePromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);
        addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
        addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);
        addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);
        addSizePromotionData(2, 4, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);


        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 17)
    public void addProductWithMLSCaseAndHasSizePromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);
        addSizePromotionData(1, 1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
        addSizePromotionData(1, 2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);
        addSizePromotionData(2, 3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        int mainPrice3 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(3, mainPrice3);
        addSizePromotionData(3, 4, RandomMethods.generateRandomNumber(20) + 1 + mainPrice3);

        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 18)
    public void addProductWithOneSizeCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();

        int oneSize = 1;
        addSizePromotionDataWithPercentageDiscountValue(oneSize, 1, RandomMethods.generateRandomNumber(100) + 101);
        addSizePromotionDataWithPercentageDiscountValue(oneSize, 2, RandomMethods.generateRandomNumber(100) + 101);

        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 19)
    public void addProductWithNumberCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        fillProductColorOnePriceField(1);
        addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(100) + 101);
        addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(100) + 101);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);
        addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(100) + 101);
        addSizePromotionDataWithPercentageDiscountValue(2, 4, RandomMethods.generateRandomNumber(100) + 101);


        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 20)
    public void addProductWithMLSCaseAndHasSizePromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        fillProductColorOnePriceField(1);
        addSizePromotionDataWithPercentageDiscountValue(1, 1, RandomMethods.generateRandomNumber(100) + 101);
        addSizePromotionDataWithPercentageDiscountValue(1, 2, RandomMethods.generateRandomNumber(100) + 101);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        fillProductColorOnePriceField(2);
        addSizePromotionDataWithPercentageDiscountValue(2, 3, RandomMethods.generateRandomNumber(100) + 101);

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        fillProductColorOnePriceField(3);
        addSizePromotionDataWithPercentageDiscountValue(3, 4, RandomMethods.generateRandomNumber(100) + 101);

        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    // Add Color Promotion
    private void addColorPromotionData(int promotionNumber, int discountValue) {
        int index = promotionNumber - 1;
        int endDate = RandomMethods.generateRandomNumber(9) + 1;
        clickOnAddColorPromotionButton();
        checkThatNewColorPromotionSectionIsAdded();
        fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
        selectColorPromotionValue(index);
        fillColorPromotionDiscountValue("" + discountValue, index);
        fillColorPromotionStartDate(RandomMethods.getStartDate(), index);
        fillColorPromotionEndDate(RandomMethods.getEndDate(endDate), index);
    }

    private void addColorPromotionDataWithPercentageDiscountValue(int promotionNumber, int discountValue) {
        int index = promotionNumber - 1;
        int endDate = RandomMethods.generateRandomNumber(9) + 1;
        clickOnAddColorPromotionButton();
        checkThatNewColorPromotionSectionIsAdded();
        fillColorPromotionDescription("SP" + promotionNumber + ": " + RandomMethods.generateRandomText(3), index);
        selectPromotionPercentage(index);
        fillColorPromotionDiscountValue("" + discountValue, index);
        fillColorPromotionStartDate(RandomMethods.getStartDate(), index);
        fillColorPromotionEndDate(RandomMethods.getEndDate(endDate), index);
    }

    @Test(priority = 21)
    public void addProductWithOneSizeCaseAndHasColorPromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        int mainPrice = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(0.0, mainPrice);
        chooseImageForProductColorOne(getImagesPaths());

        addColorPromotionData(1, RandomMethods.generateRandomNumber(mainPrice));
        addColorPromotionData(2, RandomMethods.generateRandomNumber(mainPrice));

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }


    @Test(priority = 22)
    public void addProductWithNumberCaseAndHasColorPromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);

        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());

        int discountValue = Math.min(mainPrice2, mainPrice1);
        addColorPromotionData(1, RandomMethods.generateRandomNumber(discountValue));
        addColorPromotionData(2, RandomMethods.generateRandomNumber(discountValue));

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }


    @Test(priority = 23)
    public void addProductWithMLSCaseAndHasColorPromotionWithValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        int mainPrice3 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(3, mainPrice3);

        waitForAFixedPeriod(2);
        chooseImageForProductColorOne(getImagesPaths());

        int minPrice = Math.min(mainPrice1, mainPrice2);
        int discountValue = Math.min(mainPrice3, minPrice);

        addColorPromotionData(1, RandomMethods.generateRandomNumber(discountValue));
        addColorPromotionData(2, RandomMethods.generateRandomNumber(discountValue));

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }


    @Test(priority = 24)
    public void addProductWithOneSizeCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();
        chooseImageForProductColorOne(getImagesPaths());

        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 25)
    public void addProductWithNumberCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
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
        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);


        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
        waitForAFixedPeriod(2);
    }

    @Test(priority = 26)
    public void addProductWithMLSCaseAndHasColorPromotionWithValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);

        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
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

        waitForAFixedPeriod(1);
        chooseImageForProductColorOne(getImagesPaths());
        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(99) + 1);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(99) + 1);

        selectShippingCompany();
        addNewProduct();
        waitForAFixedPeriod(2);
        checkThatProductIsAddedSuccessfully();
    }

    @Test(priority = 27)
    public void addProductWithOneSizeCaseAndHasColorPromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        int mainPrice = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(0.0, mainPrice);

        chooseImageForProductColorOne(getImagesPaths());
        addColorPromotionData(1, RandomMethods.generateRandomNumber(21) + mainPrice + 1);
        addColorPromotionData(2, RandomMethods.generateRandomNumber(21) + mainPrice + 1);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 28)
    public void addProductWithNumberCaseAndHasColorPromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();

        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);
        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);

        closeSizeNumber(3);
        chooseImageForProductColorOne(getImagesPaths());
        addColorPromotionData(1, RandomMethods.generateRandomNumber(21) + mainPrice1 + 1);
        addColorPromotionData(2, RandomMethods.generateRandomNumber(21) + mainPrice2 + 1);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 29)
    public void addProductWithMLSCaseAndHasColorPromotionWithInValidDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField(1);
        fillProductColorOneSKUField(1);

        int mainPrice1 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(1, mainPrice1);

        fillProductColorOneStockField(2);
        fillProductColorOneSKUField(2);
        int mainPrice2 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(2, mainPrice2);

        fillProductColorOneStockField(3);
        fillProductColorOneSKUField(3);
        int mainPrice3 = RandomMethods.generateRandomNumber(1001);
        fillProductColorOnePriceField(3, mainPrice3);

        chooseImageForProductColorOne(getImagesPaths());

        addColorPromotionData(1, RandomMethods.generateRandomNumber(20) + 1 + mainPrice1);
        addColorPromotionData(2, RandomMethods.generateRandomNumber(20) + 1 + mainPrice2);
        addColorPromotionData(3, RandomMethods.generateRandomNumber(20) + 1 + mainPrice3);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 30)
    public void addProductWithOneSizeCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectOneSizeTab();
        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
        selectProductColorOneColor();
        selectProductColorOneIsMainCheckbox();
        fillProductColorOneStockField();
        fillProductColorOneSKUField();
        fillProductColorOnePriceField();

        chooseImageForProductColorOne(getImagesPaths());
        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 31)
    public void addProductWithNumberCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);

        selectNumberTab();
        fillSizeNumberField(1);
        clickAddSizeButton();
        fillSizeNumberField(2);
        clickAddSizeButton();
        fillSizeNumberField(3);

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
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

        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }

    @Test(priority = 32)
    public void addProductWithMLSCaseAndHasColorPromotionWithInValidPercentageDiscountValue() {
        // If there is no shipping company, navigate to shipping form page and add a new shipping company
        checkShippingSectionHasCompany();

        // navigate to Category page to add new category
        openSideBar();
        clickOnCategoryButton();
        String categoryName = "cat" + RandomMethods.generateRandomNumber(1001);
        categoryTests.checkAddValidCategory(categoryName);

        // navigate to tag page to add new tag
        openSideBar();
        clickOnTagButton();
        String tagName = "t" + RandomMethods.generateRandomNumber(10001);
        tagTests.checkAddValidTagName(tagName);

        // back to product form page
        openSideBar();
        clickOnAddProductButton();

        fillProductNameField(RandomMethods.generateRandomText(5) + "Product");
        fillProductWeightField("" + RandomMethods.generateRandomNumber(101));
        fillProductDimensionsField(RandomMethods.generateRandomDimensions());
        fillProductDescriptionField(RandomMethods.generateRandomText(8));
        selectTheAddedCategory(categoryName);
        selectTheAddedTag(tagName);
        selectMLSTab();
        selectSizeXS();
        selectSizeS();
        selectSizeM();

        fillProductColorOneNameField(RandomMethods.generateRandomText(5));
        fillProductColorOneDescriptionField(RandomMethods.generateRandomText(10));
        selectProductColorElement();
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

        chooseImageForProductColorOne(getImagesPaths());

        addColorPromotionDataWithPercentageDiscountValue(1, RandomMethods.generateRandomNumber(100) + 101);
        addColorPromotionDataWithPercentageDiscountValue(2, RandomMethods.generateRandomNumber(100) + 101);

        selectShippingCompany();
        addNewProduct();
        checkThatProductIsNotAdded();
    }
}
