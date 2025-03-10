package de.backend.app.productTablePage;

import org.openqa.selenium.WebElement;

public class ProductTableComp extends ProductTableWebElement{

    public void checkProductFormPageExists(){
        logger.info("checkProductFormPageExists");
        WebElement productTableElement = getAppProductTableElement();
        CheckIfNotNull(productTableElement, "Product Table Page");

    }

}
