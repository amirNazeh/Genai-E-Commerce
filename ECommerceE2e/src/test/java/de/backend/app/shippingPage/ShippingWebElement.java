package de.backend.app.shippingPage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.WebElement;

public class ShippingWebElement extends SeleniumUtility {

    public WebElement getAppProductFormElement(){
        return findElementById("shippingPage");
    }

    public WebElement getAddShippingButton(){
        return findElementById("addShippingButton");
    }

}
