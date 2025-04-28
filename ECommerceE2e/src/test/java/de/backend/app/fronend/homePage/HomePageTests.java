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

//    @AfterMethod(alwaysRun = true)
//    public void tearDown(ITestResult result) {
//        closeDriver(result);
//    }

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
//        clickNextHeroImageButton();
        checkTheFollowingImageIsDisplayed();
    }

    @Test(priority = 3)
    public void testClickPreviousHeroImageButtonFunctionality() {
        logger.debug("checkGoToPreviousHeroImageButtonFunctionality");
//        clickPreviousHeroImageButton();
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

        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
        clickNextCategoryButton();
    }

    @Test(priority = 6)
    public void testPreviousCategoryButtonFunctionality() {
        logger.debug("testPreviousCategoryButtonFunctionality");
        clickNextCategoryButton();
        clickNextCategoryButton();

        clickPreviousCategoryButton();
        clickPreviousCategoryButton();
        clickPreviousCategoryButton();
    }

    @Test(priority = 7)
    public void testClickOnFirstCategoryFromCategorySection() {
        clickOnFirstCategoryInsideCategorySection();
        checkCategoryPageIsLoaded();

    }

    @Test(priority = 8)
    public void testClickOnSpecificCategoryFromCategorySection() {
        int categoryIndex = 14; //begins from 0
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






    //    @Test(priority = 4)
//    public void testAddProductToCart() {
//        logger.debug("testAddProductToCart");
//        clickProductCartIcon();
////        checkTheProductIsAddedSuccessfully();
//    }
}
