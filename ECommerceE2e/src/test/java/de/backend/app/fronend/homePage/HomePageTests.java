package de.backend.app.fronend.homePage;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTests extends HomePageComp {

    @BeforeMethod
    public void setUp() {
        setUpTheDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        closeDriver(result);
    }

    @Test(priority = 1)
    public void checkHomePageLoaded() {
        logger.debug("Home Page Loaded");
        checkHomePageExists();
        System.out.println("The drive is running");
    }

    // Test 'Home Page' hero section
    @Test(priority = 2)
    public void testClickNextHeroImageFunctionality() {
        logger.debug("testClickNextHeroImageFunctionality");
        checkTheFollowingImageIsDisplayed();
    }

    @Test(priority = 3)
    public void testClickPreviousHeroImageButtonFunctionality() {
        logger.debug("checkGoToPreviousHeroImageButtonFunctionality");
        checkThePreviousImageIsDisplayed();
    }

    @Test(priority = 4)
    public void testClickHeroSectionBulletButton() {
        // test last bullet button
        clickHeroSectionLastBulletButton();
        // test first bullet button
        clickHeroSectionFirstBulletButton();
    }

    // Test 'Home Page' category section
    @Test(priority = 5)
    public void testNextCategoryButtonFunctionality() {
        logger.debug("testNextCategoryButtonFunctionality");

        int numberOfClicks = 9;
        for (int i = 0; i < numberOfClicks; i++)
            clickNextCategoryButton();
    }

    @Test(priority = 6)
    public void testPreviousCategoryButtonFunctionality() {
        logger.debug("testPreviousCategoryButtonFunctionality");

        int numberOfClicksToNextCategory = 2;
        int numberOfClicksToPreviousCategory = 3;

        for (int i = 0; i<numberOfClicksToNextCategory; i++)
            clickNextCategoryButton();

        for (int i = 0; i<numberOfClicksToPreviousCategory; i++)
            clickPreviousCategoryButton();
    }

    @Test(priority = 7)
    public void testClickOnFirstCategoryFromCategorySection() {
        clickOnFirstCategoryInsideCategorySection();
        checkCategoryPageIsLoaded();

    }

    @Test(priority = 8)
    public void testClickOnSpecificCategoryFromCategorySection() {
        int categoryIndex = 13; //begins from 0
        clickOnSpecificCategoryInsideCategorySection(categoryIndex);
        checkCategoryPageIsLoaded();
    }

    @Test(priority = 9)
    public void testNextProductInBestSellerSectionFunctionality(){
        logger.debug("testNextProductInBestSellerSectionFunctionality");
        clickNextProductInBestSellerSection();
//        checkThatNextProductInBestSellerSectionWorksWell(); TODO: it
    }

    @Test(priority = 10)
    public void testPreviousProductInBestSellerSectionFunctionality() {
        logger.debug("testPreviousProductInBestSellerSectionFunctionality");
        testNextProductInBestSellerSectionFunctionality();
        clickPreviousProductInBestSellerSection();
//        checkThatPreviousProductInBestSellerSectionWorksWell(); TODO: it

    }

    @Test(priority = 11)
    public void testClickOnProductCard() {
        clickOnSpecificProductCardItem(3);
        checkProductPageIsLoaded();
    }

    @Test(priority = 12)
    public void testNavigateToCartPage() {
        logger.debug("testNavigateToCartPage");
        clickCartIconInHeader();
        checkNavigationToCartPageIsDone();
    }

    @Test(priority = 13)
    public void testAddProductToCart() {
        logger.debug("testAddProductToCart");
        clickProductCartIcon();
        checkUpdateNumberOfItemsInCartInHeader();
        testNavigateToCartPage();
//        checkTheProductIsAddedSuccessfully();
    }

    @Test
    public void testClick() {
    }
}
