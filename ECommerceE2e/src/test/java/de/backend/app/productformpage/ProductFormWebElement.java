package de.backend.app.productformpage;

import org.openqa.selenium.WebElement;

import de.backend.app.utility.SeleniumUtility;

import java.util.ArrayList;
import java.util.List;

public class ProductFormWebElement extends SeleniumUtility {

    public WebElement getAppProductFormElement() {
        return findElementByTagName("app-product-form");
    }


    public WebElement getAddCategoryButtonElement() {
        return findElementById("addCategoryButton");
    }

    public WebElement getAddTagButtonElement() {
        return findElementById("addTagButton");
    }

    public WebElement getAddShippingButtonElement() {
        return findElementById("addShippingButton");
    }


    public WebElement getAddCategoryDialogElement() {
        return findElementById("categoryDialog");
    }

    public WebElement getAddTagDialogElement() {
        return findElementById("tagDialog");
    }

    public WebElement getAddShippingDialogElement() {
        return findElementById("shippingDialog");
    }


    public WebElement getCategoryNameInputElement() {
        return findElementById("enterCategoryNameField");
    }

    public WebElement getTagNameInputElement() {
        return findElementById("enterTagNameField");
    }

    public List<WebElement> getShippingFormElements(){
        List<WebElement> elements = new ArrayList<WebElement>();
        elements.add(findElementById("companyNameInputField"));
        elements.add(findElementById("costInputField"));
        elements.add(findElementById("deliveryTimeInputField"));
        return elements;
    }

    public WebElement getShippingCompanyNameInputElement() {
        return findElementById("companyNameInputField");
    }
    public WebElement getShippingCostInputElement() {
        return findElementById("costInputField");
    }
    public WebElement getShippingDeliveryTimeInputElement() {
        return findElementById("deliveryTimeInputField");
    }


    // Add button which is located at dialog.
    public WebElement getAddCategoryNameButton() {
        return findElementById("categoryDialogAddButton");
    }

    public WebElement getAddTagNameButton() {
        return findElementById("tagDialogAddButton");
    }

    public WebElement getAddShippingButton() {
        return findElementById("shippingDialogAddButton");
    }


    public WebElement getDivContainsCheckBox() {
        return findElementById("categorySection");
    }

    public WebElement getDivContainsTagCheckBox() {
        return findElementById("tagSection");
    }

    public WebElement getDivContainsShippingCheckBox() {
        return findElementById("shippingSection");
    }


    public WebElement getClosedButtonInDialog() {
        return findElementById("closeCategoryDialog");
    }
    public WebElement getClosedButtonInTagDialog() {
        return findElementById("closeTagDialog");
    }
    public WebElement getClosedButtonInShippingDialog() {
        return findElementById("closeShippingDialog");
    }


    public List<WebElement> getCategoryTrashIcons() {
        return findElementsByClassName("bi-trash3-fill");
    }

    public List<WebElement> getTagTrashIcons() {
        return findElementsByClassName("bi-trash3-fill");
    }


    public List<WebElement> getConfirmationButtonTagDialog() {
        return findElementsByClassName("swal2-confirm");
    }


    public List<WebElement> getCancelButtonTagDialog() {
        return findElementsByClassName("swal2-cancel");
    }


    public List<WebElement> getDeleteCategoryDialog() {
        return findElementsByClassName("swal2-show");
    }


    public WebElement getTextInDialog() {
        return findElementById("swal2-title");
    }

    public WebElement getDeleteDialog(){
        return findElementByCssSelector("div[role='dialog']");
    }

}
