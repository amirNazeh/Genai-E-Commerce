package de.backend.app.productcategorypage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductCategoryWebElement extends SeleniumUtility {

    public WebElement getAddCategoryButton(){
        return findElementById("addCategoryButton");
    }

    public WebElement getAddCategoryDialog(){
        return findElementByXpath("//div[@role='dialog']");
    }

    public WebElement getCloseCategoryDialog(){
        return findElementById("closeCategoryDialog");
    }

    public WebElement getAddCategoryImage(){
        return findElementByXpath("//input[@name='image']");
    }
    public WebElement getAddCategoryInputElement(){
        return findElementById("nameInputField");
    }

    public WebElement addCategoryInfo(){
        return findElementById("categoryDialogAddButton");
    }

    public List<WebElement> getAllCategories(){
        return findElementsByID("newCategory");
    }

    public WebElement getErrorDialog(){
        return findElementByXpath("//div[@class='swal2-popup swal2-modal swal2-icon-error swal2-show']");
    }

}
