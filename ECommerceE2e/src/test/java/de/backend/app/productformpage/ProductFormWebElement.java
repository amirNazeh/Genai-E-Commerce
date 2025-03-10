package de.backend.app.productformpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import de.backend.app.utility.SeleniumUtility;
import org.testng.IMethodInstance;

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

    public WebElement getAddCategoryDialogElement() {
        return findElementById("categoryDialog");
    }

    public WebElement getAddTagDialogElement() {
        return findElementById("tagDialog");
    }

    public WebElement getCategoryNameInputElement() {
        return findElementById("enterCategoryNameField");
    }

    public WebElement getTagNameInputElement() {
        return findElementById("enterTagNameField");
    }

    // Add button which is located at dialog.
    public WebElement getAddCategoryNameButton() {
        return findElementById("categoryDialogAddButton");
    }

    public WebElement getAddTagNameButton() {
        return findElementById("tagDialogAddButton");
    }

    public WebElement getDivContainsCheckBox() {
        return findElementById("categorySection");
    }

    public WebElement getTargetCategory(String elementValue){
        return findElementByXpath("//input[@value='"+elementValue+"']");
    }

    public WebElement getDivContainsTagCheckBox() {
        return findElementById("tagSection");
    }

    public WebElement getDivContainsTagCheckBox(String elementValue) {
        WebElement element = findElementByXpath("//input[@value='"+elementValue+"']");
        return element.findElement(By.xpath("//i[contains(@class, 'bi-trash3-fill')]"));
    }


    public WebElement getClosedButtonInDialog() {
        return findElementById("closeCategoryDialog");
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


    public List<WebElement> getDeleteCategoryDialog() {
        return findElementsByClassName("swal2-show");
    }

    public WebElement getDeleteDialog() {
        return findElementByXpath("//div[@class='swal2-container swal2-center swal2-backdrop-show']");
    }

    public WebElement getProductNameField(){
        return findElementById("productNameField");
    }

    public WebElement getProductWeightField(){
        return findElementById("productWeightField");
    }

    public WebElement getProductDimensionsField(){
        return findElementById("productDimensionsField");
    }

    public WebElement getProductDescriptionField(){
        return findElementById("productDescriptionField");
    }

    public WebElement getProductColorOneNameField(){
        return findElementById("colorSectionProductName");
    }

    public WebElement getProductColorOneDescField(){
        return findElementById("colorSectionProductDesc");
    }

    public WebElement getSelectColorElement(){
        return findElementById("pn_id_11");
    }

    public WebElement getProductColorOneColorList(){
        return findElementById("pn_id_4");
    }

    public WebElement getColorFromList(){
        return findElementById("pn_id_11_1");
    }

    public WebElement getProductColorOneIsMain(){
        return findElementById("isMainProductOne");
    }

    public WebElement getProductOneColorStock(){
        return findElementById("productColorOneStock");
    }

    public WebElement getProductOneColorStock(int order){
        return findElementByXpath("(//input[@id='productColorOneStock'])["+order+"]");
    }

    public WebElement getProductOneColorSKU(){
        return findElementById("productColorOneSku");
    }

    public WebElement getProductOneColorSKU(int order){
        return findElementByXpath("(//input[@id='productColorOneSku'])["+order+"]");
    }

    public WebElement getProductOneColorPrice(){
        return findElementById("productColorOnePrice");
    }

    public WebElement getProductOneColorPrice(int order){
        return findElementByXpath("(//input[@id='productColorOnePrice'])["+order+"]");
    }

//    public WebElement getImageFromLocalDevice(){
//        return findElementById("uploadImageButton");
//    }

    public WebElement getImageFromLocalDevice(){
        return findElementByCssSelector("span[data-pc-section='choosebutton']");
    }

    public WebElement getShippingCompanyCheckbox(){
        return findElementByXpath("//*[@id=\"shippingSection\"]/div[1]/input");
    }

    public WebElement getAddProductButtonElement(){
        return findElementById("addProductButton");
    }


    public WebElement getNumberTab(){
        return findElementByCssSelector("div[aria-labelledby='Number']");
    }
    public WebElement getOneSizeTab(){
        return findElementByCssSelector("div[aria-labelledby='One Size']");
    }
    public WebElement getMLSTab(){
        return findElementByCssSelector("div[aria-labelledby='M-L-S']");
    }

    public WebElement getSizeXS(){
        return findElementByXpath("//div[text()=' XS ']");
    }
    public WebElement getSizeS(){
        return findElementByXpath("//div[text()=' S ']");
    }
    public WebElement getSizeM(){
        return findElementByXpath("//div[text()=' M ']");
    }
    public WebElement getSizeL(){
        return findElementByXpath("//div[text()=' L ']");
    }
    public WebElement getSizeXL(){
        return findElementByXpath("//div[text()=' Xl ']");
    }
    public WebElement getSizeXXL(){
        return findElementByXpath("//div[text()=' XXL ']");
    }
    public WebElement getSizeXXXL(){
        return findElementByXpath("//div[text()=' XXXL ']");
    }

    public WebElement getSizeInputField(int order){
        return findElementByXpath("(//input[@placeholder='Enter Size'])["+order+"]");
    }

    public WebElement getCloseSizeInputField(int order){
        return findElementByXpath("(//button[@id='oneSizeButton'])["+order+"]");
    }



    public WebElement getAddSizeButton(){
        return findElementById("addSizeButton");
    }

    public WebElement getErrorDialog(){
        return findElementByXpath("//div[@class='swal2-popup swal2-modal swal2-icon-error swal2-show']");
    }

    public WebElement getDivContainsShippingCheckBox() {
        return findElementById("shippingSection");
    }

    public WebElement getShippingMessage(){ return findElementByXpath("//span[@id='shippingMessage']");}

    public WebElement getAdditionMessage(){ return findElementByXpath("//div[@class='swal2-container swal2-center swal2-backdrop-show']");}

    public List<WebElement> getSizePromotionButton(){
        return findElementsByID("addSizePromotion");
    }
    public WebElement getColorPromotionButton(){
        return findElementById("addColorPromotion");
    }

    public List<WebElement> getSizePromotionSection(){
        return findElementsByID("sizePromotion");
    }

    public List<WebElement> getColorPromotionSection(){
        WebElement colorPromotion = findElementById("colorPromotion");
        return colorPromotion.findElements(By.xpath("//div[@class='card p-2 mt-2 ng-untouched ng-pristine ng-invalid ng-star-inserted']"));
    }

    public List<WebElement> getRemoveSizePromotionSection(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.tagName("i"));
    }

    public List<WebElement> getRemoveColorPromotionSection(){
        WebElement colorPromotion = findElementById("colorPromotion");
        return colorPromotion.findElements(By.tagName("i"));
    }

    public List<WebElement> getSizePromotionDescription(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.id("sizePromotionDescription"));
    }

    public List<WebElement> getSizePromotionDiscountValue(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.id("sizePromotionDiscountValue"));
    }

    public List<WebElement> getSizePromotionStartDate(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.id("sizePromotionStartDate"));
    }
    
    public List<WebElement> getSizePromotionEndDate(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.id("sizePromotionEndDate"));
    }

    public List<WebElement> getPromotionPercentageChoice(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.xpath("//div[@aria-labelledby='Percentage']"));
    }

    public List<WebElement> getPromotionValueChoice(){
        WebElement productSizeSection = findElementById("productSizeSection");
        return productSizeSection.findElements(By.xpath("//div[@aria-labelledby='Value']"));
    }

    public List<WebElement> getColorPromotionDescription(){
        WebElement productColorSection = findElementById("colorPromotion");
        return productColorSection.findElements(By.id("colorPromotionDesc"));
    }

    public List<WebElement> getColorPromotionDiscountValue(){
        WebElement productSizeSection = findElementById("colorPromotion");
        return productSizeSection.findElements(By.id("colorPromotionDiscountValue"));
    }

    public List<WebElement> getColorPromotionStartDate(){
        WebElement productSizeSection = findElementById("colorPromotion");
        return productSizeSection.findElements(By.id("colorPromotionStartDate"));
    }

    public List<WebElement> getColorPromotionEndDate(){
        WebElement productSizeSection = findElementById("colorPromotion");
        return productSizeSection.findElements(By.id("colorPromotionEndDate"));
    }

    public List<WebElement> getColorPromotionPercentageChoice(){
        WebElement productSizeSection = findElementById("colorPromotion");
        return productSizeSection.findElements(By.xpath("//div[@aria-labelledby='Percentage']"));
    }

    public List<WebElement> getColorPromotionValueChoice(){
        WebElement productSizeSection = findElementById("colorPromotion");
        return productSizeSection.findElements(By.xpath("//div[@aria-labelledby='Value']"));
    }

    public WebElement getImageErrorMessage(){
        return findElementById("imageErrorMessage");
    }


    public WebElement getSideBarToggleButton(){
        return findElementById("sideBarToggleButton");
    }
    
//    public WebElement getCategoryPageMenuButton(){
//        return findElementByXpath("//li[@ng-reflect-router-link='/categories']");
//    }
//
//    public WebElement getAddProductPageMenuButton(){
//        return findElementByXpath("//li[@ng-reflect-router-link='/product-From']");
//    }

//    public WebElement getMenuButtons(){
//        return findElementById("menuButtons");
//    }
    public List<WebElement> getMenuButtons(){
        return findElementById("menuButtons").findElements(By.tagName("span"));
    }

    public WebElement getAddProductPageMenuButton(){
        return findElementByXpath("//li[@ng-reflect-router-link='/product-From']");
    }

}
