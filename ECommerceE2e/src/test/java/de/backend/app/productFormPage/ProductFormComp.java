package de.backend.app.productFormPage;

import de.backend.app.productShippingFormPage.ShippingFormTests;
import de.backend.app.productShippingFormPage.ShippingFormWebElement;
import de.backend.app.utility.RandomMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;

import java.util.List;

public class ProductFormComp extends ProductFormWebElement {


    public void checkProductFormPageExist() {
        logger.info("checkProductFormPageExist");
        WebElement productFormCont = getAppProductFormElement();
        CheckIfNotNull(productFormCont, "Product page");
    }

    public void clickAddCategoryButton() {
        logger.info("clickAddCategoryButton");
        WebElement addCategoryButton = getAddCategoryButtonElement();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
        addCategoryButton.click();
    }

    public void clickAddTag() {
        logger.info("clickAddTag");
        WebElement addTagButton = getAddTagButtonElement();
        CheckIfNotNull(addTagButton, "Add Tag Button");
        addTagButton.click();
    }

    public void checkCategoryDialogOpened() {
        logger.info("checkCategoryDialogOpened");
        WebElement openDialog = getAddCategoryDialogElement();
        CheckIfNotNull(openDialog, "Open Category Dialog");
    }

    public void checkTagDialogOpened() {
        logger.info("checkTagDialogOpened");
        WebElement openDialog = getAddTagDialogElement();
        CheckIfNotNull(openDialog, "Open Tag Dialog");
    }

    public void enterCategoryName(String categoryName) {
        logger.info("enterCategoryName");
        WebElement addCategoryName = getCategoryNameInputElement();
        CheckIfNotNull(addCategoryName, "Add Category Button");
        addCategoryName.sendKeys(categoryName);
    }

    public void enterTagName(String tagName) {
        logger.info("enterTagName");
        WebElement addTagName = getTagNameInputElement();
        CheckIfNotNull(addTagName, "Add Tag Button");
        addTagName.sendKeys(tagName);
    }

    public void checkAddButtonIsExist() {
        logger.info("checkAddButtonIsExist");
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfNotNull(addCategoryButton, "Add Category Button");
    }

    public void checkAddTagButtonIsExist() {
        logger.info("checkAddTagButtonIsExist");
        WebElement addTagButton = getAddTagNameButton();
        CheckIfNotNull(addTagButton, "Add Tag Button");
    }

    public void clickAddButton() {
        logger.info("clickAddButton");
        WebElement addCategoryButton = getAddCategoryNameButton();
        if (addCategoryButton.isEnabled()) {
            addCategoryButton.click();
        }
    }

    public void clickAddButtonInsideDialog() {
        logger.info("clickAddButtonInsideDialog");
        WebElement addTagButton = getAddTagNameButton();
        if (addTagButton.isEnabled()) {
            addTagButton.click();
        }
    }

    public void checkNoDuplicationOccurred(String categoryName) {
        logger.info("checkNoDuplicationOccurred");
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
        logger.info("checkNoTagDuplicationOccurred");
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
        logger.info("clickAddButtonIsDisabled");
        WebElement addCategoryButton = getAddCategoryNameButton();
        CheckIfAddButtonIsDisabled(addCategoryButton, "Add Category Button");
    }

    public void clickAddTagButtonIsDisabled() {
        logger.info("clickAddTagButtonIsDisabled");
        WebElement addTagButton = getAddTagNameButton();
        CheckIfAddButtonIsDisabled(addTagButton, "Add Tag Button");
    }

    public void checkClosedButtonIsExist() {
        logger.info("checkClosedButtonIsExist");
        WebElement closeDialogButton = getClosedButtonInDialog();
        CheckIfNotNull(closeDialogButton, "Close Dialog Button");
    }

    public void checkCloseTagButtonIsExist() {
        logger.info("checkCloseTagButtonIsExist");        
        WebElement closeTagDialogButton = getClosedButtonInTagDialog();
        CheckIfNotNull(closeTagDialogButton, "Close Tag Button");
    }

    public void clickCloseButton() {
        logger.info("clickCloseButton");
        WebElement closeDialogButton = getClosedButtonInDialog();
        closeDialogButton.click();
    }

    public void clickCloseTagButton() {
        logger.info("clickCloseTagButton");
        WebElement closeDialogButton = getClosedButtonInTagDialog();
        closeDialogButton.click();
    }

    public void checkDialogIsClosed() {
        logger.info("checkDialogIsClosed");
        WebElement categoryDialogElement = getAddCategoryDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(categoryDialogElement, "Category Dialog Element");
        CheckIfDialogDismissed(categoryDialogElement, "Category Dialog Element");
    }

    //TODO: Copy logger and past it in every method

    public void checkTagDialogIsClosed() {
        logger.info("checkTagDialogIsClosed");
        WebElement tagDialogElement = getAddTagDialogElement();
        waitForAFixedPeriod(3);
        CheckIfNotNull(tagDialogElement, "Tag Dialog Element");
        CheckIfDialogDismissed(tagDialogElement, "Tag Dialog Element");
    }

    public void checkCategoryIsExist() {
        logger.info("checkCategoryIsExist");
        WebElement div = getDivContainsCheckBox();
        WebElement categoryCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(categoryCheckbox, "category checkbox");
    }

    public void checkTagIsExist() {
        logger.info("checkTagIsExist");
        WebElement div = getDivContainsTagCheckBox();
        WebElement tagCheckbox = div.findElement(By.tagName("input"));
        CheckIfNotNull(tagCheckbox, "tag checkbox");
    }

    public void clickOnTrashIcon(int index) {
        logger.info("clickOnTrashIcon");
        WebElement div = getDivContainsCheckBox();
        List<WebElement> trashIconElement = div.findElements(By.className("bi-trash3-fill"));
        WebElement targetElement = trashIconElement.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void clickOnTrashIcon(String categoryName) {
        logger.info("clickOnTrashIcon");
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
        logger.info("clickOnTrashTagIcon");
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
        logger.info("clickOnTrashTagIcon");
        WebElement div = getDivContainsTagCheckBox();
        List<WebElement> trashIcon = div.findElements(By.cssSelector(".bi-trash3-fill"));
        WebElement targetElement = trashIcon.get(index);
        targetElement.click();
        CheckIfNotNull(targetElement, "Trash icon");
    }

    public void checkDialogIsAppear() {
        logger.info("checkDialogIsAppear");
        List<WebElement> getDialogAppears = getDeleteCategoryDialog();
        CheckIfNotNull(getDialogAppears.get(0), "dialog");
    }

    public void clickOnApproveButton() {
        logger.info("clickOnApproveButton");
        List<WebElement> getAllButtons = getConfirmationButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void clickOnCancelButton() {
        logger.info("clickOnCancelButton");
        List<WebElement> getAllButtons = getCancelButtonTagDialog();
        getAllButtons.get(0).click();
    }

    public void checkTheCategoryIsExist(String CATEGORY_NAME) {
        logger.info("checkTheCategoryIsExist");
        boolean isFound = false;
        WebElement div = getDivContainsCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        for (WebElement element : checkbox) {
            String value = element.findElement(By.tagName("input")).getAttribute("value");
            if (value.equals(CATEGORY_NAME)) {
                isFound = true;
                break;
            }
        }
        CheckIfItemIsExist(isFound, "Checkbox");
    }

    public void checkThatCategoryAddedSuccessfully(String categoryName) {
        logger.info("checkThatCategoryAddedSuccessfully");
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
        CheckIfTheCategoryOrTagAdded(isFound, "new category");
    }

    public void checkTheCategoryIsDeleted(String categoryName) {
        logger.info("checkTheCategoryIsDeleted");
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
        logger.info("checkTheTagIsExist");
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
        CheckIfItemIsExist(isFound, tagName);
    }


    public void checkThatTagAddedSuccessfully(String tagName) {
        logger.info("checkThatTagAddedSuccessfully");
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
        logger.info("checkTheTagIsDeleted");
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
        CheckIfItemIsNotExist(isFound, "Checkbox");
    }


    public void checkDeleteTagDialogIsAppear() {
        logger.info("checkDeleteTagDialogIsAppear");
        WebElement getDialogAppears = getDeleteDialog();
        CheckIfNotNull(getDialogAppears, "dialog");
    }

    public void checkDeleteDialogIsClosed() {
        logger.info("checkDeleteDialogIsClosed");
        waitForElementNotVisible(getDriver(), 10,"swal2-html-container");
    }

    public void fillProductNameField(String productName){
        logger.info("fillProductNameField");
        WebElement getProductName = getProductNameField();
        CheckIfNotNull(getProductName, "Product Name Field");
        getProductName.sendKeys(productName);
    }

    public void fillProductWeightField(String productWeight){
        logger.info("fillProductWeightField");
        WebElement getProductWeight = getProductWeightField();
        CheckIfNotNull(getProductWeight, "Product Weight Field");
        getProductWeight.sendKeys(productWeight);
    }
    public void fillProductDimensionsField(String productDimensions){
        logger.info("fillProductDimensionsField");
        WebElement getProductDimensions = getProductDimensionsField();
        CheckIfNotNull(getProductDimensions, "Product Dimensions Field");
        getProductDimensions.sendKeys(productDimensions);
    }
    public void fillProductDescriptionField(String productDescription){
        logger.info("fillProductDescriptionField");
        WebElement getProductDescription = getProductDescriptionField();
        CheckIfNotNull(getProductDescription, "Product Description Field");
        getProductDescription.sendKeys(productDescription);
    }

    public void selectTheAddedCategory(String categoryName){
        logger.info("selectTheAddedCategory");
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
        logger.info("selectTheAddedTag");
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
        logger.info("selectNumberTab");
        WebElement number = getNumberTab();
        CheckIfNotNull(number, "Number");
        number.click();
    }
    public void selectOneSizeTab(){
        logger.info("selectOneSizeTab");
        WebElement oneSize = getOneSizeTab();
        CheckIfNotNull(oneSize, "One Size");
        String isChecked = oneSize.getAttribute("aria-checked");
        if (isChecked.equals("false"))
            oneSize.click();
    }

    public void selectMLSTab(){
        logger.info("selectMLSTab");
        WebElement mls = getMLSTab();
        CheckIfNotNull(mls, "MLS");
        mls.click();
    }

    public void selectSizeXS(){
        logger.info("selectSizeXS");
        WebElement xs = getSizeXS();
        CheckIfNotNull(xs, "xs");
        xs.click();
    }
    public void selectSizeS(){
        logger.info("selectSizeS");
        WebElement s = getSizeS();
        CheckIfNotNull(s, "s");
        s.click();
    }
    public void selectSizeM(){
        logger.info("selectSizeM");
        WebElement m = getSizeM();
        CheckIfNotNull(m, "m");
        m.click();
    }
    public void selectSizeL(){
        logger.info("selectSizeL");
        WebElement l = getSizeL();
        CheckIfNotNull(l, "l");
        l.click();
    }
    public void selectSizeXL(){
        logger.info("selectSizeXL");
        WebElement xl = getSizeXL();
        CheckIfNotNull(xl, "xl");
        xl.click();
    }
    public void selectSizeXXL(){
        logger.info("selectSizeXXL");
        WebElement xxl = getSizeXXL();
        CheckIfNotNull(xxl, "xxl");
        xxl.click();
    }
    public void selectSizeXXXL(){
        logger.info("selectSizeXXXL");
        WebElement xxxl = getSizeXXXL();
        CheckIfNotNull(xxxl, "xxxl");
        xxxl.click();
    }

    public void fillProductColorOneNameField(String name){
        logger.info("fillProductColorOneNameField");
        WebElement colorSectionName = getProductColorOneNameField();
        CheckIfNotNull(colorSectionName, "variant 1 name");
        colorSectionName.sendKeys(name);
    }
    public void fillProductColorOneDescriptionField(String desc){
        logger.info("fillProductColorOneDescriptionField");
        WebElement colorSectionDesc = getProductColorOneDescField();
        CheckIfNotNull(colorSectionDesc, "variant 1 description");
        colorSectionDesc.sendKeys(desc);
    }

    public void selectProductColorElement(){
        logger.info("selectProductColorElement");
        WebElement color = getSelectColorElement();
        CheckIfNotNull(color, "Color Element");
        color.click();
    }
    public void selectProductColorOneColor(){
        logger.info("selectProductColorOneColor");
        WebElement color = getColorFromList();
        color.click();
    }
    public void selectProductColorOneIsMainCheckbox() {
        logger.info("selectProductColorOneIsMainCheckbox");
        WebElement isMainCheckbox = getProductColorOneIsMain();
        if(!isMainCheckbox.isSelected()){
            isMainCheckbox.click();
        }
    }

    public void fillProductColorOneStockField() {
        logger.info("fillProductColorOneStockField");
        WebElement stock = getProductOneColorStock();
        CheckIfNotNull(stock, "stock element");
        stock.sendKeys(""+ RandomMethods.generateRandomNumber(101));
    }

    public void fillProductColorOneStockField(int order) {
        logger.info("fillProductColorOneStockField");
        WebElement stock = getProductOneColorStock(order);
        CheckIfNotNull(stock, "stock element");
        stock.sendKeys(""+ RandomMethods.generateRandomNumber(101));
    }

    public void fillProductColorOneSKUField() {
        logger.info("fillProductColorOneSKUField");
        WebElement sku = getProductOneColorSKU();
        CheckIfNotNull(sku, "SKU element");
        sku.sendKeys("sku"+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOneSKUField(int order) {
        logger.info("fillProductColorOneSKUField");
        WebElement sku = getProductOneColorSKU(order);
        CheckIfNotNull(sku, "SKU element");
        sku.sendKeys("sku"+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField() {
        logger.info("fillProductColorOnePriceField");
        WebElement price = getProductOneColorPrice();
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField(double d, int itemPrice) {
        logger.info("fillProductColorOnePriceField");
        WebElement price = getProductOneColorPrice();
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+itemPrice);
    }

    public void fillProductColorOnePriceField(int order) {
        logger.info("fillProductColorOnePriceField");
        WebElement price = getProductOneColorPrice(order);
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+RandomMethods.generateRandomNumber(1001));
    }

    public void fillProductColorOnePriceField(int order, int itemPrice) {
        logger.info("fillProductColorOnePriceField");
        WebElement price = getProductOneColorPrice(order);
        CheckIfNotNull(price, "Price element");
        price.sendKeys(""+itemPrice);
    }


    // for sizing by number
    public void fillSizeNumberField(int order){
        logger.info("fillSizeNumberField");
        WebElement num1 = getSizeInputField(order);
        CheckIfNotNull(num1, "size field");
        num1.sendKeys(""+RandomMethods.generateRandomNumber(101));
    }

    public void clickAddSizeButton(){
        logger.info("clickAddSizeButton");
        WebElement addSize = getAddSizeButton();
        CheckIfNotNull(addSize, "Add Size Button");
        addSize.click();
    }

    public void closeSizeNumber(int order){
        logger.info("closeSizeNumber");
        WebElement closeSize = getCloseSizeInputField(order);
        CheckIfNotNull(closeSize, "Close Size");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(closeSize);
        actions.click(closeSize).perform();
    }

    public void chooseImageForProductColorOne(String[] imageArray){
        logger.info("chooseImageForProductColorOne");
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
        logger.info("selectShippingCompany");
        WebElement shipping = getShippingCompanyCheckbox();
        CheckIfNotNull(shipping, "shipping checkbox");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(shipping);
        if (!shipping.isSelected()) {
            actions.click(shipping).perform();
        }
    }

    public void addNewProduct(){
        logger.info("addNewProduct");
        WebElement addProductButton = getAddProductButtonElement();
        CheckIfNotNull(addProductButton, "Add Button");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(addProductButton);
        actions.click(addProductButton).perform();
    }

    public void checkErrorDialogAppears(){
        logger.info("checkErrorDialogAppears");
        WebElement dialog = getErrorDialog();
        CheckIfNotNull(dialog, "Error Dialog");
    }

    public void checkShippingSectionHasCompany(){
        logger.info("checkShippingSectionHasCompany");
        WebElement div = getDivContainsShippingCheckBox();
        List<WebElement> checkbox = div.findElements(By.tagName("div"));
        if (checkbox.isEmpty()){
            getDriver().navigate().to("http://localhost:4200/shippingForm");
            ShippingFormTests shippingFormTests = new ShippingFormTests();
            shippingFormTests.checkAddValidShippingData();
            getDriver().navigate().back();
            getDriver().navigate().refresh();
            waitForAFixedPeriod(2);
        }
//        CheckIfItemIsExist(isFound, "Shipping company ");
    }

    public void checkShippingMessageAppears(){
        logger.info("checkShippingMessageAppears");
        waitForAFixedPeriod(2);
        WebElement shipping = getShippingMessage();
        CheckIfNotNull(shipping, "shipping message");
    }

    public void checkThatProductIsAddedSuccessfully(){
        logger.info("checkThatProductIsAddedSuccessfully");
        WebElement productMessage = getAdditionMessage();
        CheckIfNotNull(productMessage, "Addition Message");
    }

    public void checkThatProductIsNotAdded(){
        logger.info("checkThatProductIsNotAdded");
        waitForAFixedPeriod(2);
        WebElement productMessage = getAdditionMessage();
        CheckIfNull(productMessage, "Addition Message");
    }

    public void clickOnAddSizePromotionButton(int index){
        logger.info("clickOnAddSizePromotionButton");
        WebElement promotion = getSizePromotionButton().get(index);
        CheckIfNotNull(promotion, "Size Promotion");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(promotion);
        actions.click(promotion).perform();
    }

    public void clickOnAddColorPromotionButton(){
        logger.info("clickOnAddColorPromotionButton");
        WebElement promotion = getColorPromotionButton();
        CheckIfNotNull(promotion, "Color Promotion");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(promotion);
        actions.click(promotion).perform();
    }

    public void checkThatNewSizePromotionSectionIsAdded(){
        logger.info("checkThatNewSizePromotionSectionIsAdded");
        List<WebElement> sizePromotionSection = getSizePromotionSection();
        CheckIfNotNullForLists(sizePromotionSection, sizePromotionSection+"");
    }

    public void checkThatNewColorPromotionSectionIsAdded(){
        logger.info("checkThatNewColorPromotionSectionIsAdded");
        List<WebElement> colorPromotionSection = getColorPromotionSection();
        CheckIfNotNullForLists(colorPromotionSection, colorPromotionSection+"");
    }

    public void clickOnRemoveSizePromotionSectionIcon(int index){
        logger.info("clickOnRemoveSizePromotionSectionIcon");
        List<WebElement> removeIcons = getRemoveSizePromotionSection();
        CheckIfNotNullForLists(removeIcons, removeIcons+"");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(removeIcons.get(index));
        actions.click(removeIcons.get(index)).perform();
    }

    public void clickOnRemoveColorPromotionSectionIcon(int index){
        logger.info("clickOnRemoveColorPromotionSectionIcon");
        List<WebElement> removeIcons = getRemoveColorPromotionSection();
        CheckIfNotNullForLists(removeIcons, removeIcons+"");
        Actions actions = new Actions(getDriver());
        actions.scrollToElement(removeIcons.get(index));
        actions.click(removeIcons.get(index)).perform();
    }

    public void fillSizePromotionDescription(String description, int index){
        logger.info("fillSizePromotionDescription");
        WebElement element = getSizePromotionDescription().get(index);
        CheckIfNotNull(element, "description");
        element.sendKeys(description);
    }
    public void fillColorPromotionDescription(String description, int index){
        logger.info("fillColorPromotionDescription");
        WebElement element = getColorPromotionDescription().get(index);
        CheckIfNotNull(element, "description");
        element.sendKeys(description);
    }
    public void selectPromotionPercentage(int index){
        logger.info("selectPromotionPercentage");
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
        logger.info("selectPromotionValue");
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
        logger.info("fillSizePromotionDiscountValue");
        WebElement element = getSizePromotionDiscountValue().get(index);
        CheckIfNotNull(element, "Discount Value");
        element.sendKeys(discountValue);
    }
    public void fillSizePromotionStartDate(String startDate, int index){
        logger.info("fillSizePromotionStartDate");
        WebElement element = getSizePromotionStartDate().get(index);
        CheckIfNotNull(element, "start date");
        element.sendKeys(startDate);
    }
    public void fillSizePromotionEndDate(String endDate, int index ){
        logger.info("fillSizePromotionEndDate");
        WebElement element = getSizePromotionEndDate().get(index);
        CheckIfNotNull(element, "end date");
        element.sendKeys(endDate);
    }

    public void selectColorPromotionPercentage(int index){
        logger.info("selectColorPromotionPercentage");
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
        logger.info("selectColorPromotionValue");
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
        logger.info("displayImageErrorMessage");
        WebElement element = getImageErrorMessage();
        CheckIfNotNull(element, "image error message");
    }

    public void fillColorPromotionDiscountValue(String discountValue, int index){
        logger.info("fillColorPromotionDiscountValue");
        WebElement element = getColorPromotionDiscountValue().get(index);
        CheckIfNotNull(element, "Discount Value");
        element.sendKeys(discountValue);
    }
    public void fillColorPromotionStartDate(String startDate, int index){
        logger.info("fillColorPromotionStartDate");
        WebElement element = getColorPromotionStartDate().get(index);
        CheckIfNotNull(element, "start date");
        element.sendKeys(startDate);
    }
    public void fillColorPromotionEndDate(String endDate, int index ){
        logger.info("fillColorPromotionEndDate");
        WebElement element = getColorPromotionEndDate().get(index);
        CheckIfNotNull(element, "end date");
        element.sendKeys(endDate);
    }

    public void openSideBar(){
        logger.info("openSideBar");
        WebElement sideBarToggleButton = getSideBarToggleButton();
        CheckIfNotNull(sideBarToggleButton, sideBarToggleButton+"");
        String arrow = sideBarToggleButton.findElement(By.tagName("i")).getAttribute("class");
        if (arrow.equals("pi pi-angle-right")){
            sideBarToggleButton.click();
        }
        waitForAFixedPeriod(1);
    }

    public void clickOnCategoryButton(){
        logger.info("clickOnCategoryButton");
        List<WebElement> catButton = getMenuButtons();
        CheckIfNotNull(catButton.get(2), "To 'Category' Page Button");
        catButton.get(2).click();
    }

    public void clickOnAddProductButton(){
        logger.info("clickOnAddProductButton");
        List<WebElement> AddButton = getMenuButtons();
        CheckIfNotNull(AddButton.get(1), "To 'Add Product +' Page Button");
        AddButton.get(1).click();
    }

    public void clickOnTagButton(){
        logger.info("clickOnTagButton");
        List<WebElement> AddButton = getMenuButtons();
        CheckIfNotNull(AddButton.get(3), "To 'Tag' Page Button");
        AddButton.get(3).click();
    }


}
