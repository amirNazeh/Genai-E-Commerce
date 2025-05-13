package de.backend.app.dashboard.productTagPage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductTagWebElement extends SeleniumUtility {

    public WebElement getAllTagsHeadingOne(){
        return findElementById("allTagsHeadingOne");
    }
    
    public WebElement getAddTagButtonElement(){
        return findElementById("addTagsButton");
    }
    
    public WebElement getTagNameInputElement(){
        return findElementById("enterTagNameField");
    }

    public WebElement getAddTagDialogElement() {
        return findElementById("tagDialog");
    }

    public WebElement getAddTagNameButton() {
        return findElementById("tagDialogAddButton");
    }

    public List<WebElement> getAllTags(){
        return findElementsByID("newTag");
    }

    public WebElement getClosedButtonInTagDialog() {
        return findElementById("closeTagDialog");
    }


    public List<WebElement> getConfirmationButtonTagDialog() {
        return findElementsByClassName("swal2-confirm");
    }


    public List<WebElement> getCancelButtonTagDialog() {
        return findElementsByClassName("swal2-cancel");
    }

    public WebElement getDeleteDialog() {
        return findElementByXpath("//div[@class='swal2-container swal2-center swal2-backdrop-show']");
    }

    public WebElement getConfirmationEditingTagDialog() {
        return findElementByXpath("//div[@class='swal2-popup swal2-modal update-alert swal2-show']");
    }

//    public WebElement getConfirmationEditingTagSaveButton() {
//        return findElementByXpath("//div[@class='swal2-confirm swal2-styled']");
//    }

//    public WebElement getConfirmationEditingTagNotSave() {
//        return findElementByXpath("//div[@class='swal2-deny swal2-styled']");
//    }

    public WebElement getConfirmationEditingTagSaveButton() {
        return findElementByCssSelector(".swal2-confirm.swal2-styled");
    }
    public WebElement getConfirmationEditingTagNotSave() {
        return findElementByCssSelector(".swal2-deny.swal2-styled");
    }



    public List<WebElement> getConfirmEditingTagButtons() {
        return getConfirmationEditingTagDialog().findElements(By.tagName("button"));
    }





}
