package de.backend.app.productShippingFormPage;

import de.backend.app.utility.SeleniumUtility;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ShippingFormWebElement extends SeleniumUtility {

    public WebElement getShippingFormPage(){
        return findElementById("shippingFormPage");
    }

    public WebElement getCompanyNameInputElement(){
        return findElementById("companyName");
    }

    public List<WebElement> getGovernorateCost(){
        return findElementsByXpath("//input[@placeholder='cost']");
    }

    public List<WebElement> getGovernorateDeliveryTime(){
        return findElementsByXpath("//input[@placeholder='time']");
    }
    
    public WebElement getAddShippingFormDataButton(){
        return findElementById("addShippingFormDataButton");
    }
    
    public WebElement getCompanyNameErrorMessage(){
        return findElementById("companyNameErrorMessage");
    }

    public WebElement getAdditionMessage(){ return findElementByXpath("//div[@class='swal2-container swal2-center swal2-backdrop-show']");}

}
