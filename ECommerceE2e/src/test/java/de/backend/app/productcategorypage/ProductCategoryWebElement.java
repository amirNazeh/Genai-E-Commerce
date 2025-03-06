package de.backend.app.productcategorypage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.By;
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
        return findElementByClassName("swal2-popup");
    }

    public WebElement getConfirmationButton(){
        return findElementByClassName("swal2-confirm");
    }

    public WebElement getDeleteCategoryDialog() {
        return findElementByClassName("swal2-show");
    }

    public WebElement getCancelDeleteButton(){
        return findElementByClassName("swal2-cancel");
    }

    public WebElement getApproveDeletingButton(){
        return findElementByClassName("swal2-confirm");
    }



}
