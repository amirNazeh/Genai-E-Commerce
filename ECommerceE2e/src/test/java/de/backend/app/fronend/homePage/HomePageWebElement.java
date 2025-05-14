package de.backend.app.fronend.homePage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePageWebElement extends SeleniumUtility {
    
    public WebElement getHomePage(){
        return findElementById("homePageId");
    }

    public WebElement getPreviousHeroImageButton(){
        return findElementById("previousHeroImage");
    }

    public WebElement getNextHeroImageButton(){
        return findElementById("nextHeroImage");
    }

    public WebElement getCurrentActiveButton(){
        return findElementById("carouselIndicatorId").findElement(By.className("active"));
    }

    public WebElement getHeroSectionButtonGroup(){
        return findElementById("carouselIndicatorId");
    }

    public WebElement getBestSellerSection(){
        return findElementById("bestSellerSection");
    }

    public List<WebElement> getCartIconInsideProductCart(){
        return getBestSellerSection().findElements(By.id("cartIconButton"));
    }

    public List<WebElement> getHeroSectionButton(){
        return getHeroSectionButtonGroup().findElements(By.tagName("button"));
    }

    public WebElement getHeroSectionButton(int buttonNumber){
        int index = buttonNumber - 1;
        return getHeroSectionButtonGroup().findElement(By.id("btn_" + index));
    }

    public WebElement getCategorySectionPreviousButton(){
        return findElementById("categorySection").findElements(By.tagName("button")).get(0);
    }

    public WebElement getCategorySectionNextButton(){
        return findElementById("categorySection").findElements(By.tagName("button")).get(1);
    }

    public List<WebElement> getAllCategoriesFromCategorySection(){
        return findElementsByID("categoryCard");
    }
    
    public WebElement getPreviousProductButtonInBestSellerSection(){
        return getBestSellerSection().findElements(By.tagName("button")).get(0);
    }

    public WebElement getNextProductButtonInBestSellerSection(){
        return getBestSellerSection().findElements(By.tagName("button")).get(1);
    }
    
    public List<WebElement> getProductCardItem(){
        return findElementsByID("productCardItem");
    }

    public WebElement getCartIconInHeader(){
        return findElementByXpath("//i[@ng-reflect-router-link='/cart']");
    }
    
    public WebElement getNumberOfItemsInCart(){
        return getCartIconInHeader().findElement(By.tagName("span"));
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    public List<WebElement> getCartIconButtons(){
        return findElementsByID("cartIconButton");
    }

    public List<WebElement> getEyeIconButtons(){
        return findElementsByID("eyeIconButton");
    }

    public List<WebElement> getRateIconButtons(){
        return findElementsByID("rateIconButton");
    }
}
