package de.backend.app.utility;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;

public class SettingUpWebDriver extends ConfigLoader {

	static WebDriver driver = null;

		
	public WebDriver setUpTheDriver() {
	    loadProperties();

	    ChromeOptions options = new ChromeOptions();
	    options.addArguments("--remote-allow-origins=*");

	    if(isBrowserHeadless()) {
	    	options.addArguments("--headless=new");
	    }
        
        options.addArguments("--disable-gpu"); // Helps prevent crashes
        options.addArguments("--no-sandbox"); // Bypass OS security restrictions
        options.addArguments("--disable-dev-shm-usage"); // Prevents memory issues
        options.addArguments("--window-size=1920,1080"); // Ensures proper element visibility
	    

	    driver = new ChromeDriver(options);
	    driver.manage().window().maximize();
	    driver.navigate().to("http://localhost:4300/");
	    return driver;
	}

	public WebDriver setUpTheDriver(String endPoint) {
		loadProperties();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		 if(isBrowserHeadless()) {
		    	options.addArguments("--headless=new");
		    }
	    options.addArguments("--disable-gpu"); // Helps prevent crashes
        options.addArguments("--no-sandbox"); // Bypass OS security restrictions
        options.addArguments("--disable-dev-shm-usage"); // Prevents memory issues
        options.addArguments("--window-size=1920,1080"); // Ensures proper element visibility
        
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.navigate().to("http://localhost:4300/"+endPoint);

		return driver;
	}

	public WebDriver SetUpDimension(int height, int width){
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		 if(isBrowserHeadless()) {
		    	options.addArguments("--headless=new");
		    }
		driver = new ChromeDriver(options);
		driver.navigate().to("http://localhost:4300/home");
		Dimension dimension = driver.manage().window().getSize();
		height = dimension.getHeight();
		width= dimension.getWidth();

		return driver;
	}

	public WebDriver setUpTheDriverTikTok() {
		loadProperties();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		 if(isBrowserHeadless()) {
		    	options.addArguments("--headless=new");
		    }
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.navigate().to("https://www.tiktok.com/");

		return driver;
	}
	public WebDriver SetUpDimensionTiktok(int height, int width){
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		 if(isBrowserHeadless()) {
		    	options.addArguments("--headless=new");
		    }
		driver = new ChromeDriver(options);
		driver.navigate().to("https://www.tiktok.com/");
		Dimension dimension = driver.manage().window().getSize();
		height = dimension.getHeight();
		width= dimension.getWidth();

		return driver;
	}





	public WebDriver getDriver() {
		return driver;
	}

	public void closeDriver(ITestResult result) {
		 if (!result.isSuccess()) {
		        // Capture and save the screenshot
		        String testClassName = result.getTestClass().getName();
		        String testMethodName = result.getMethod().getMethodName();
		        ScreenShot.captureScreenShot(driver,  testClassName, testMethodName);		        
		    }
		driver.quit();

	}
		

	public void setLocalStorageTokens(String accessToken, String userId) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(String.format("window.localStorage.setItem('accessToken','%s');", accessToken));
		js.executeScript(String.format("window.localStorage.setItem('userId','%s');", userId));
	}

	public void loginAsGoogle() {
		setLocalStorageTokens(getGoogleAccessToken(), getGoogleuserId());
	}

	public void loginAsGuest() {
		setLocalStorageTokens(getGuestAccessToken(), getGuestUserId());
	}

}
