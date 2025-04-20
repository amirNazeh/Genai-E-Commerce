package de.backend.app.fronend.homePage;

import com.google.common.io.ByteStreams;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class HomePageComp extends HomePageWebElement{

    public void checkHomePageExists(){
        logger.info("checkHomePageExists");
        WebElement homePage = getHomePage();
        CheckIfNotNull(homePage, "Home page");
    }

    public void clickNextHeroImageButton(){
        logger.info("clickNextHeroImageButton");
        WebElement getNextHeroImageButton = getNextHeroImageButton();
        CheckIfNotNull(getNextHeroImageButton, "getNextHeroImageButton");
        getNextHeroImageButton.click();
    }

    public int getNumberOfBulletButtons(){
        List<WebElement> bulletButtons = getHeroSectionButtonGroup().findElements(By.tagName("button"));
        CheckIfNotNull(bulletButtons.get(0), "bullet buttons");
        return bulletButtons.size();
    }

    public void checkTheFollowingImageIsDisplayed(){
        logger.info("checkTheFollowingImageIsDisplayed");

        // numbers of buttons
        int lastItemIndex = getNumberOfBulletButtons() - 1;

        WebElement activeButtonElementBefore = getCurrentActiveButton();
        CheckIfNotNull(activeButtonElementBefore, "activeButtonElementBefore");
        String activeButtonNumberBefore = activeButtonElementBefore.getAttribute("data-bs-slide-to");
        int activeButtonNumberBeforeAsInteger = Integer.parseInt(activeButtonNumberBefore);

        clickNextHeroImageButton();
        waitForAFixedPeriod(1);

        WebElement activeButtonElementAfter = getCurrentActiveButton();
        CheckIfNotNull(activeButtonElementAfter, "activeButtonElementAfter");
        String activeButtonNumberAfter = activeButtonElementAfter.getAttribute("data-bs-slide-to");
        int activeButtonNumberAfterAsInteger = Integer.parseInt(activeButtonNumberAfter);

        if (activeButtonNumberBeforeAsInteger != lastItemIndex)
            if (activeButtonNumberAfterAsInteger == activeButtonNumberBeforeAsInteger + 1)
                System.out.println("the image was changed correctly");
            else
                checkTheRightImageIsDisplayed(false, "correctImage");
        else
            if (activeButtonNumberAfterAsInteger == 0)
                System.out.println("the image was changed correctly");
            else
                checkTheRightImageIsDisplayed(false, "correctImage");
    }

    public void clickPreviousHeroImageButton(){
        logger.info("clickPreviousHeroImageButton");
        WebElement clickPreviousHeroImageButton = getPreviousHeroImageButton();
        CheckIfNotNull(clickPreviousHeroImageButton, "clickPreviousHeroImageButton");
        clickPreviousHeroImageButton.click();
    }

    public void checkThePreviousImageIsDisplayed(){
        logger.info("checkThePreviousImageIsDisplayed");

        // numbers of buttons
        int lastItemIndex = getNumberOfBulletButtons() - 1;

        WebElement activeButtonElementBefore = getCurrentActiveButton();
        CheckIfNotNull(activeButtonElementBefore, "activeButtonElementBefore");
        String activeButtonNumberBefore = activeButtonElementBefore.getAttribute("data-bs-slide-to");
        int activeButtonNumberBeforeAsInteger = Integer.parseInt(activeButtonNumberBefore);

        clickPreviousHeroImageButton();
        waitForAFixedPeriod(1);

        WebElement activeButtonElementAfter = getCurrentActiveButton();
        CheckIfNotNull(activeButtonElementAfter, "activeButtonElementAfter");
        String activeButtonNumberAfter = activeButtonElementAfter.getAttribute("data-bs-slide-to");
        int activeButtonNumberAfterAsInteger = Integer.parseInt(activeButtonNumberAfter);

        if (activeButtonNumberBeforeAsInteger != 0)
            if (activeButtonNumberAfterAsInteger == activeButtonNumberBeforeAsInteger - 1)
                System.out.println("the image was changed correctly");
            else
                checkTheRightImageIsDisplayed(false, "correctImage");
        else
            if (activeButtonNumberAfterAsInteger == lastItemIndex)
                System.out.println("the image was changed correctly");
            else
                checkTheRightImageIsDisplayed(false, "correctImage");

    }

    public void clickHeroSectionFirstBulletButton(){
        logger.info("clickHeroSectionFirstBulletButton");
        List<WebElement> heroSectionButton = getHeroSectionButton();
        CheckIfNotNull(heroSectionButton.get(0), "heroSectionButton");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(heroSectionButton.get(0));
        actions.click(heroSectionButton.get(0)).perform();
    }

    public void clickHeroSectionLastBulletButton(){
        logger.info("clickHeroSectionLastBulletButton");
        List<WebElement> heroSectionButton = getHeroSectionButton();
        CheckIfNotNull(heroSectionButton.get(0), "heroSectionButton");
        int lastButtonIndex = heroSectionButton.size() - 1;
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(heroSectionButton.get(lastButtonIndex));
        actions.click(heroSectionButton.get(lastButtonIndex)).perform();
    }

    public void clickHeroSectionBulletButton(int buttonNumber){
        logger.info("clickHeroSectionBulletButton");
        WebElement heroSectionButton = getHeroSectionButton(buttonNumber);
        CheckIfNotNull(heroSectionButton, "heroSectionButton");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(heroSectionButton);
        actions.click(heroSectionButton).perform();
    }

public void clickNextCategoryButton(){
    logger.info("clickNextCategoryButton");
    WebElement nextButton = getCategorySectionNextButton();
    CheckIfNotNull(nextButton, "nextButton");
    String buttonStatus = nextButton.getAttribute("class");
    Actions actions = new Actions(getDriver());
    actions.scrollToElement(nextButton);
    if (!buttonStatus.contains("p-disabled")){
        actions.click(nextButton).perform();
        System.out.println("شغال");
    }else
        System.out.println("مش شغال");
}

    public void clickPreviousCategoryButton(){
        logger.info("clickPreviousCategoryButton");
        WebElement previousButton = getCategorySectionPreviousButton();
        CheckIfNotNull(previousButton, "previousButton");
        String buttonStatus = previousButton.getAttribute("class");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(previousButton);
        if (!buttonStatus.contains("p-disabled")){
            actions.click(previousButton).perform();
            System.out.println("شغال");
        }else
            System.out.println("مش شغال");
    }

    private List<WebElement> getAllCategories(){
        List<WebElement> allCategoriesInsideCategorySection = getAllCategoriesFromCategorySection();
        CheckIfNotNull(allCategoriesInsideCategorySection.get(0), "allCategoriesInsideCategorySection");
        return allCategoriesInsideCategorySection;
    }

    public void clickOnFirstCategoryInsideCategorySection(){
        logger.info("clickOnFirstCategoryInsideCategorySection");
        List<WebElement> allCategoriesInsideCategorySection = getAllCategories();
        if (allCategoriesInsideCategorySection.size() > 0){
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(allCategoriesInsideCategorySection.get(0));
            actions.click(allCategoriesInsideCategorySection.get(0)).perform();
        }
        waitForAFixedPeriod(2);
    }

    public void clickOnSpecificCategoryInsideCategorySection(int categoryIndex){
        logger.info("clickOnSpecificCategoryInsideCategorySection");
        List<WebElement> allCategoriesInsideCategorySection = getAllCategories();

        if (allCategoriesInsideCategorySection.size() > categoryIndex){
            while (allCategoriesInsideCategorySection.get(categoryIndex).getText().isEmpty()){
                clickNextCategoryButton();
            }
            System.out.println("Cat name: " + allCategoriesInsideCategorySection.get(categoryIndex).getText());
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(allCategoriesInsideCategorySection.get(categoryIndex));
            actions.click(allCategoriesInsideCategorySection.get(categoryIndex)).perform();
        } else {
            System.out.println("Cat name: NOT EXIST ❌❌❌❌❌❌❌❌");
            //TODO: CHECK THIS AGAIN -------------------------------------------
//            CheckIfCategoryIsNotExist(true, "categoryIndex");
        }
        waitForAFixedPeriod(2);
    }

    public void checkCategoryPageIsLoaded(){
        String baseURL = getDashboardDomian();
        String newURL = "/product-list?category=";
        if (getDriver().getCurrentUrl().contains(newURL)){
            logger.info("the new page is loaded");
        }else {
            CheckIfNewPageIsLoaded(false,"new page");
        }

    }

    public void clickNextProductInBestSellerSection(){
        logger.info("clickNextProductInBestSellerSection");
        WebElement nextProductButtonInBestSellerSection = getNextProductButtonInBestSellerSection();
        CheckIfNotNull(nextProductButtonInBestSellerSection, "nextProductButtonInBestSellerSection");

        String buttonStatus = nextProductButtonInBestSellerSection.getAttribute("class");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(nextProductButtonInBestSellerSection);
        if (!buttonStatus.contains("p-disabled")){
            actions.click(nextProductButtonInBestSellerSection).perform();
            System.out.println("شغال");
        }else
            System.out.println("مش شغال");
    }

    public void clickPreviousProductInBestSellerSection(){
        logger.info("clickPreviousProductInBestSellerSection");
        WebElement previousProductButtonInBestSellerSection = getPreviousProductButtonInBestSellerSection();
        CheckIfNotNull(previousProductButtonInBestSellerSection, "previousProductButtonInBestSellerSection");

        String buttonStatus = previousProductButtonInBestSellerSection.getAttribute("class");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(previousProductButtonInBestSellerSection);
        if (!buttonStatus.contains("p-disabled")){
            actions.click(previousProductButtonInBestSellerSection).perform();
            System.out.println("شغال");
        }else
            System.out.println("مش شغال");

    }

    public void checkThatNextProductInBestSellerSectionWorksWell(){
        logger.info("checkThatNextProductInBestSellerSectionWorksWell");
        // TODO: -------------------------------------------------------
    }

    public void checkThatPreviousProductInBestSellerSectionWorksWell(){
        logger.info("checkThatPreviousProductInBestSellerSectionWorksWell");
        // TODO: -------------------------------------------------------
    }















    public void clickProductCartIcon(){
        logger.info("clickProductCartIcon");
        WebElement getBestSellerSection = getBestSellerSection();
        List<WebElement> getProductCartIcon = getBestSellerSection.findElements(By.id("cartIconButton"));

        Actions actions = new Actions(getDriver());
        actions.scrollToElement(getProductCartIcon.get(0));
        actions.click(getProductCartIcon.get(0)).perform();
//        for (WebElement element : getProductCartIcon) {
//            actions.click(element).perform();
//        }
        CheckIfNotNull(getProductCartIcon.get(0), "getProductCartIcon");
    }
}
