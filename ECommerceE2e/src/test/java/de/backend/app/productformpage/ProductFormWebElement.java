package de.backend.app.productformpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import de.backend.app.utility.SeleniumUtility;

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

    public WebElement getCategoryTrash(String elementValue){
        WebElement element = findElementByXpath("//input[@value='"+elementValue+"']");
        return element.findElement(By.xpath("//i[contains(@class, 'bi-trash3-fill')]"));
    }

//    public WebElement getCategoryTrash(String elementValue){
//        return findElementByXpath("//div[contains(text(), 'Web')]");
//    }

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
        return findElementByCssSelector("div[role='dialog']");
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

    public WebElement getProductColorOneColorList(){
        return findElementById("pn_id_4");
    }

    public WebElement getColorFromList(){
        return findElementById("pn_id_4_2");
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

    public WebElement getDivContainsShippingCheckBox() {
        return findElementById("shippingSection");
    }

    public WebElement getShippingCompanyCheckbox(String shippingValue){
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
    /*
        public WebElement getAddShippingButtonElement() {
        return findElementById("addShippingButton");
    }

    public WebElement getAddShippingDialogElement() {
        return findElementById("shippingDialog");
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

    public WebElement getAddShippingButton() {
        return findElementById("shippingDialogAddButton");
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

    public WebElement getTextInDialog() {
        return findElementById("swal2-title");
    }
*/
}
