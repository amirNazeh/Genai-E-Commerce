package de.backend.app.productTablePage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.WebElement;

public class ProductTableWebElement extends SeleniumUtility {

    public WebElement getAppProductTableElement(){
        return findElementByTagName("app-product-table");
    }

}
