package de.backend.app.productformpage;

import de.backend.app.utility.RandomMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ProductFormComp extends ProductFormWebElement {


    public void checkProductFormPageExist() {
        WebElement productFormCont = getAppProductFormElement();
        CheckIfNotNull(productFormCont, "Product page");
    }

    public void clickAddCategoryButton() {
        WebElement addCategoryButton = getAddCategoryButtonElement();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
        addCategoryButton.click();
    }

    public void clickAddTag() {
        WebElement addTagButton = getAddTagButtonElement();
        CheckIfNotNull(addTagButton, "Add Tag Button");
        addTagButton.click();
    }

    public void checkCategoryDialogOpened() {
        WebElement openDialog = getAddCategoryDialogElement();
        CheckIfNotNull(openDialog, "Open Category Dialog");
    }

    public void checkTagDialogOpened() {
        WebElement openDialog = getAddTagDialogElement();
        CheckIfNotNull(openDialog, "Open Tag Dialog");
    }

    public void enterCategoryName(String categoryName) {
        WebElement addCategoryName = getCategoryNameInputElement();
        CheckIfNotNull(addCategoryName, "Add Category Button");
        addCategoryName.sendKeys(categoryName);
    }

    public void enterTagName(String tagName) {
        WebElement addTagName = getTagNameInputElement();
        CheckIfNotNull(addTagName, "Add Tag Button");
        addTagName.sendKeys(tagName);
    }

    public void checkAddButtonIsExist() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
    }

    public void checkAddTagButtonIsExist() {
        WebElement addTagButton = getAddTagNameButton();
        CheckIfNotNull(addTagButton, "Add Tag Button");
    }

    public void clickAddButton() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        if (addCategoryButton.isEnabled()) {
            addCategoryButton.click();
        }
    }

    public void clickAddButtonInsideDialog() {
        WebElement addTagButton = getAddTagNameButton();
        if (addTagButton.isEnabled()) {
            addTagButton.click();
        }
    }

    public void checkNoDuplicationOccurred(String categoryName) {
        boolean duplicationIsExist = false;
        WebElement div = getDivContainsCheckBox(); //categorySection
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(categoryName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "category name");
    }


    public void checkNoTagDuplicationOccurred(String tagName) {
        boolean duplicationIsExist = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tagName)) {
                duplicationIsExist = true;
                break;
            }
        }
        CheckIfDuplicationIsExist(duplicationIsExist, "Tag name");
    }

    public void clickAddButtonIsDisabled() {
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfAddButtonIsDisabled(addCategoryButton, "Add Category Button");
    }

    public void clickAddTagButtonIsDisabled() {
        WebElement addTagButton = getAddTagNameButton();
        CheckIfAddButtonIsDisabled(addTagButton, "Add Tag Button");
    }

    public void checkClosedButtonIsExist() {
        WebElement closeDialogButton = getClosedButtonInDialog();
        CheckIfNotNull(closeDialogButton, "Close Dialog Button");
    }

    public void checkCloseTagButtonIsExist() {
        WebElement closeTagDialogButton = getClosedButtonInTagDialog();
        CheckIfNotNull(closeTagDialogButton, "Close Tag Button");
    }

    public void clickCloseButton() {
        WebElement closeDialogButton = getClosedButtonInDialog();
        closeDialogButton.click();
    }

    public void clickCloseTagButton() {
        WebElement closeDialogButton = getClosedButtonInTagDialog();
        closeDialogButton.click();
    }

    public void checkDialogIsClosed() {
        WebElement categoryDialogElement = getAddCategoryDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(categoryDialogElement, "Category Dialog Element");
        CheckIfDialogDismissed(categoryDialogElement, "Category Dialog Element");
    }

    public void checkTagDialogIsClosed() {
        WebElement tagDialogElement = getAddTagDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(tagDialogElement, "Tag Dialog Element");
        CheckIfDialogDismissed(tagDialogElement, "Tag Dialog Element");
    }

    public void checkCategoryIsExist() {
        WebElement div = getDivContainsCheckBox();
        WebElement categoryCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(categoryCheckbox, "category checkbox");
    }

    public void checkTagIsExist() {
        WebElement div = getDivContainsTagCheckBox();
        WebElement tagCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(tagCheckbox, "tag checkbox");
    }

    public void clickOnTrashIcon(int index) {
        WebElement div = getDivContainsCheckBox();
        List<WebElement> trashIconElement = div.findElements(By.className("bi-trash3-fill"));
        WebElement targetElement = trashIconElement.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void clickOnTrashIcon(String categoryName) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(categoryName)) {
                isFound = true;
                element.findElement(By.tagName("i")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, categoryName+"");
    }

    public void clickOnTrashTagIcon(String tag) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tag)) {
                isFound = true;
                element.findElement(By.tagName("i")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, tag);
    }

    public void clickOnTrashTagIcon(int index) {
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> trashIcon = div.findElements(By.cssSelector(".bi-trash3-fill"));
        WebElement targetElement = trashIcon.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void checkDialogIsAppear() {
        List<WebElement> getDialogAppears = getDeleteCategoryDialog();
        CheckIfNotNull(getDialogAppears.get(0), "dialog");
    }

    public void clickOnApproveButton() {
        List<WebElement> getAllButtons = getConfirmationButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void clickOnCancelButton() {
        List<WebElement> getAllButtons = getCancelButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void checkTheCategoryIsExist(String CATEGORY_NAME) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(CATEGORY_NAME)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }

    public void checkThatCategoryAddedSuccessfully(String categoryName) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(categoryName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, "new category");
    }


//    public void checkTheCategoryIsDeleted(String categoryName) {
//        boolean isFound = false;
//        WebElement div = getTargetCategory(categoryName);
//        if (div != null) isFound = true;
//        CheckIfItemIsNotExist(isFound, "category");
//    }
    public void checkTheCategoryIsDeleted(String categoryName) {
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(categoryName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, categoryName+"");
    }

    public void checkTheTagIsExist(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, tagName);
    }


    public void checkThatTagAddedSuccessfully(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfTheCategoryOrTagAdded(isFound, "new tag");
    }

    public void checkTheTagIsDeleted(String tagName) {
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + div.getTagName());
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||---------------------");
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||" + value);
            if (value.equals(tagName)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsNotExist(isFound, "Checkbox");
    }


    public void checkDeleteTagDialogIsAppear() {
        WebElement getDialogAppears = getDeleteDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }

    public void checkDeleteDialogIsClosed() {
        waitForElementNotVisible(getDriver(), 10,"swal2-html-container");
    }

    public void fillProductNameField(String productName){
        WebElement getProductName = getProductNameField();
        CheckIfNotNull(getProductName, "Product Name Field");
        getProductName.sendKeys(productName);
    }

    public void fillProductWeightField(String productWeight){
        WebElement getProductWeight = getProductWeightField();
        CheckIfNotNull(getProductWeight, "Product Weight Field");
        getProductWeight.sendKeys(productWeight);
    }
    public void fillProductDimensionsField(String productDimensions){
        WebElement getProductDimensions = getProductDimensionsField();
        CheckIfNotNull(getProductDimensions, "Product Dimensions Field");
        getProductDimensions.sendKeys(productDimensions);
    }
    public void fillProductDescriptionField(String productDescription){
        WebElement getProductDescription = getProductDescriptionField();
        CheckIfNotNull(getProductDescription, "Product Description Field");
        getProductDescription.sendKeys(productDescription);
    }

    public void selectTheAddedCategory(String categoryName){
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(categoryName)) {
                isFound = true;
                element.findElement(By.tagName("input")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }

    public void selectTheAddedTag(String tagName){
        boolean isFound = false;
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(tagName)) {
                isFound = true;
                element.findElement(By.tagName("input")).click();
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }


    public void selectNumberTab(){
        WebElement number = getNumberTab();
        CheckIfNotNull(number, "Number");
        number.click();
    }
    public void selectOneSizeTab(){
        WebElement oneSize = getOneSizeTab();
        CheckIfNotNull(oneSize, "One Size");
        String isChecked = oneSize.getAttribute("aria-checked");
        if (isChecked.equals("false"))
            oneSize.click();
    }

    public void selectMLSTab(){
        WebElement mls = getMLSTab();
        CheckIfNotNull(mls, "MLS");
        mls.click();
    }

    public void selectSizeXS(){
        WebElement xs = getSizeXS();
        CheckIfNotNull(xs, "xs");
        xs.click();
    }
    public void selectSizeS(){
        WebElement s = getSizeS();
        CheckIfNotNull(s, "s");
        s.click();
    }
    public void selectSizeM(){
        WebElement m = getSizeM();
        CheckIfNotNull(m, "m");
        m.click();
    }
    public void selectSizeL(){
        WebElement l = getSizeL();
        CheckIfNotNull(l, "l");
        l.click();
    }
    public void selectSizeXL(){
        WebElement xl = getSizeXL();
        CheckIfNotNull(xl, "xl");
        xl.click();
    }
    public void selectSizeXXL(){
        WebElement xxl = getSizeXXL();
        CheckIfNotNull(xxl, "xxl");
        xxl.click();
    }
    public void selectSizeXXXL(){
        WebElement xxxl = getSizeXXXL();
        CheckIfNotNull(xxxl, "xxxl");
        xxxl.click();
    }

    public void fillProductColorOneNameField(String name){
        WebElement colorSectionName = getProductColorOneNameField();
        CheckIfNotNull(colorSectionName, "variant 1 name");
        colorSectionName.sendKeys(name);
    }
    public void fillProductColorOneDescriptionField(String desc){
        WebElement colorSectionDesc = getProductColorOneDescField();
        CheckIfNotNull(colorSectionDesc, "variant 1 description");
        colorSectionDesc.sendKeys(desc);
    }

    public void selectProductColorElement(){
        WebElement color = getSelectColorElement();
        CheckIfNotNull(color, "Color Element");
        color.click();
    }
    public void selectProductColorOneColor(){
        WebElement color = getColorFromList();
        color.click();
    }
    public void selectProductColorOneIsMainCheckbox() {
        WebElement isMainCheckbox = getProductColorOneIsMain();
        if(!isMainCheckbox.isSelected()){
            isMainCheckbox.click();
        }
    }

    public void fillProductColorOneStockField() {
        WebElement stock = getProductOneColorStock();
        CheckIfNotNull(stock, "stock element");
        stock.sendKeys(""+ RandomMethods.generateRandomNumber(101));
    }

    public void fillProductColorOneStockField(int order) {
        WebElement stock = getProductOneColorStock(order);
        CheckIfNotNull(stock, "stock element");
        stock.sendKeys(""+ RandomMethods.generateRandomNumber(101));
    }

    public void fillProductColorOneSKUField() {
        WebElement sku = getProductOneColorSKU();
        CheckIfNotNull(sku, "SKU element");
        sku.sendKeys("sku"+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOneSKUField(int order) {
        WebElement sku = getProductOneColorSKU(order);
        CheckIfNotNull(sku, "SKU element");
        sku.sendKeys("sku"+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField() {
        WebElement price = getProductOneColorPrice();
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField(double d, int itemPrice) {
        WebElement price = getProductOneColorPrice();
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+itemPrice);
    }

    public void fillProductColorOnePriceField(int order) {
        WebElement price = getProductOneColorPrice(order);
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField(int order, int itemPrice) {
        WebElement price = getProductOneColorPrice(order);
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+itemPrice);
    }


    // for sizing by number
    public void fillSizeNumberField(int order){
        WebElement num1 = getSizeInputField(order);
        CheckIfNotNull(num1, "size field");
        num1.sendKeys(""+RandomMethods.generateRandomNumber(101));
    }

    public void clickAddSizeButton(){
        WebElement addSize = getAddSizeButton();
        CheckIfNotNull(addSize, "Add Size Button");
        addSize.click();
    }

    public void closeSizeNumber(int order){
        WebElement closeSize = getCloseSizeInputField(order);
        CheckIfNotNull(closeSize, "Close Size");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(closeSize);
        actions.click(closeSize).perform();
    }

    public void chooseImageForProductColorOne(String[] imageArray){
        WebElement image = getImageFromLocalDevice();
        CheckIfNotNull(image, "image button");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(image);
        actions.click(image).perform();
        // Locate the hidden file input
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type='file']"));
        // Upload an image
        for (String s : imageArray) {
            fileInput.sendKeys(s);
        }

        waitForAFixedPeriod(2);

    }

    public void selectShippingCompany(){
        WebElement shipping = getShippingCompanyCheckbox();
        CheckIfNotNull(shipping, "shipping checkbox");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(shipping);
        if (!shipping.isSelected()) {
            actions.click(shipping).perform();
        }
    }

    public void addNewProduct(){
        WebElement addProductButton = getAddProductButtonElement();
        CheckIfNotNull(addProductButton, "Add Button");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(addProductButton);
        actions.click(addProductButton).perform();
    }

    public void checkErrorDialogAppears(){
        WebElement dialog = getErrorDialog();
        CheckIfNotNull(dialog, "Error Dialog");
    }

    public void checkShippingSectionHasCompany(){
        boolean isFound = false;
        WebElement div = getDivContainsShippingCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        if (!checkbox.isEmpty()){
            isFound = true;
        }
        CheckIfItemIsExist(isFound, "Shipping company ");
    }

    public void checkShippingMessageAppears(){
        waitForAFixedPeriod(2);
        WebElement shipping = getShippingMessage();
        CheckIfNotNull(shipping, "shipping message");
    }

    public void checkThatProductIsAddedSuccessfully(){
        WebElement productMessage = getAdditionMessage();
        CheckIfNotNull(productMessage, "Addition Message");
    }

    public void checkThatProductIsNotAdded(){
        waitForAFixedPeriod(2);
        WebElement productMessage = getAdditionMessage();
        CheckIfNull(productMessage, "Addition Message");
    }

    public void clickOnAddSizePromotionButton(int index){
        WebElement promotion = getSizePromotionButton().get(index);
        CheckIfNotNull(promotion, "Size Promotion");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(promotion);
        actions.click(promotion).perform();
    }

    public void clickOnAddColorPromotionButton(){
        WebElement promotion = getColorPromotionButton();
        CheckIfNotNull(promotion, "Color Promotion");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(promotion);
        actions.click(promotion).perform();
    }

    public void checkThatNewSizePromotionSectionIsAdded(){
        List<WebElement> sizePromotionSection = getSizePromotionSection();
        CheckIfNotNullForLists(sizePromotionSection, sizePromotionSection+"");
    }

    public void checkThatNewColorPromotionSectionIsAdded(){
        List<WebElement> colorPromotionSection = getColorPromotionSection();
        CheckIfNotNullForLists(colorPromotionSection, colorPromotionSection+"");
    }

    public void clickOnRemoveSizePromotionSectionIcon(int index){
        List<WebElement> removeIcons = getRemoveSizePromotionSection();
        CheckIfNotNullForLists(removeIcons, removeIcons+"");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(removeIcons.get(index));
        actions.click(removeIcons.get(index)).perform();
    }

    public void clickOnRemoveColorPromotionSectionIcon(int index){
        List<WebElement> removeIcons = getRemoveColorPromotionSection();
        CheckIfNotNullForLists(removeIcons, removeIcons+"");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(removeIcons.get(index));
        actions.click(removeIcons.get(index)).perform();
    }

//    public void checkThatSizePromotionSectionIsRemoved(){
//        waitForElementNotVisible(getDriver(),5,"sizePromotion");
//    }

    public void fillSizePromotionDescription(String description, int index){
        WebElement element = getSizePromotionDescription().get(index);
        CheckIfNotNull(element, "description");
        element.sendKeys(description);
    }
    public void fillColorPromotionDescription(String description, int index){
        WebElement element = getColorPromotionDescription().get(index);
        CheckIfNotNull(element, "description");
        element.sendKeys(description);
    }
    public void selectPromotionPercentage(int index){
        WebElement element = getPromotionPercentageChoice().get(index);
        CheckIfNotNull(element, "percentage choice");
        String isChecked = element.getAttribute("aria-checked");
        if (isChecked.equals("false")){
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(element);
            actions.click(element).perform();
        }
    }
    public void selectPromotionValue(int index){
        WebElement element = getPromotionValueChoice().get(index);
        CheckIfNotNull(element, "value choice");
        String isChecked = element.getAttribute("aria-checked");
        if (isChecked.equals("false")){
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(element);
            actions.click(element).perform();
        }
    }

    public void fillSizePromotionDiscountValue(String discountValue, int index){
        WebElement element = getSizePromotionDiscountValue().get(index);
        CheckIfNotNull(element, "Discount Value");
        element.sendKeys(discountValue);
    }
    public void fillSizePromotionStartDate(String startDate, int index){
        WebElement element = getSizePromotionStartDate().get(index);
        CheckIfNotNull(element, "start date");
        element.sendKeys(startDate);
    }
    public void fillSizePromotionEndDate(String endDate, int index ){
        WebElement element = getSizePromotionEndDate().get(index);
        CheckIfNotNull(element, "end date");
        element.sendKeys(endDate);
    }

    public void selectColorPromotionPercentage(int index){
        WebElement element = getColorPromotionPercentageChoice().get(index);
        CheckIfNotNull(element, "percentage choice");
        String isChecked = element.getAttribute("aria-checked");
        if (isChecked.equals("false")){
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(element);
            actions.click(element).perform();
        }
    }
    public void selectColorPromotionValue(int index){
        WebElement element = getColorPromotionValueChoice().get(index);
        CheckIfNotNull(element, "value choice");
        String isChecked = element.getAttribute("aria-checked");
        if (isChecked.equals("false")){
            Actions actions = new Actions(getDriver());
            actions.scrollToElement(element);
            actions.click(element).perform();
        }
    }

    public void displayImageErrorMessage(){
        WebElement element = getImageErrorMessage();
        CheckIfNotNull(element, "image error message");
    }

    public void fillColorPromotionDiscountValue(String discountValue, int index){
        WebElement element = getColorPromotionDiscountValue().get(index);
        CheckIfNotNull(element, "Discount Value");
        element.sendKeys(discountValue);
    }
    public void fillColorPromotionStartDate(String startDate, int index){
        WebElement element = getColorPromotionStartDate().get(index);
        CheckIfNotNull(element, "start date");
        element.sendKeys(startDate);
    }
    public void fillColorPromotionEndDate(String endDate, int index ){
        WebElement element = getColorPromotionEndDate().get(index);
        CheckIfNotNull(element, "end date");
        element.sendKeys(endDate);
    }

    public void openSideBar(){
        WebElement sideBarToggleButton = getSideBarToggleButton();
        CheckIfNotNull(sideBarToggleButton, sideBarToggleButton+"");
        String arrow = sideBarToggleButton.findElement(By.tagName("i")).getAttribute("class");
        if (arrow.equals("pi pi-angle-right")){
            sideBarToggleButton.click();
        }
        waitForAFixedPeriod(1);
    }

    public void clickOnCategoryButton(){
        WebElement catButton = getCategoryPageMenuButton();
        CheckIfNotNull(catButton, "To 'Category' Page Button");
        catButton.click();
    }

    public void clickOnAddProductButton(){
        WebElement AddButton = getAddProductPageMenuButton();
        CheckIfNotNull(AddButton, "To 'Add Product +' Page Button");
        AddButton.click();
    }

}
