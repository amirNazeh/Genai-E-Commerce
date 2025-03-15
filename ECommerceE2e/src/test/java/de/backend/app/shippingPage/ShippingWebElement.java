package de.backend.app.shippingPage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ShippingWebElement extends SeleniumUtility {

    public WebElement getAppProductFormElement(){
        return findElementById("shippingPage");
    }

    public WebElement getAddShippingButton(){
        return findElementById("addShippingButton");
    }

    public List<WebElement> getAllShippingCompanies(){
        return findElementsByID("newShipping");
    }

    public WebElement getDeleteShippingDialog() {
        return findElementByClassName("swal2-show");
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
