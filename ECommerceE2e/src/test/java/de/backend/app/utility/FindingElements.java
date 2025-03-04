package de.backend.app.utility;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class FindingElements extends WaitingMethods {

	public WebElement findElementById(String id) {
		try {
			return getDriver().findElement(By.id(id));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}


	public WebElement findElementDynamicallyByClassName(String classname, int seconds, boolean isNull) {

		try {

			for (int i = 0; i < seconds; i++) {
				WebElement webElement = getDriver().findElement(By.className(classname));

				if (isNull) {
					if (webElement == null) {
						return null;
					}
				}
				if (!isNull) {
					if (webElement != null) {
						return webElement;
					}
				}

				waitForAFixedPeriod(1);
			}
			return null;

		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}



	public WebElement findElementByClassName(String className) {
		try {
			return getDriver().findElement(By.className(className));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public List<WebElement> findElementsByClassName(String classname) {
		try {
			return getDriver().findElements(By.className(classname));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public List<WebElement> findElementsByID(String id) {
		try {
			return getDriver().findElements(By.id(id));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}
	

	public List<WebElement> findElementsByXpath(String xpath) {
		try {
			return getDriver().findElements(By.xpath(xpath));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public WebElement findElementByCssSelector(String Css) {
		try {
			return getDriver().findElement(By.cssSelector(Css));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public WebElement findElementByXpath(String xpath) {
		try {
			return getDriver().findElement(By.xpath(xpath));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public WebElement findElementByLinkText(String linkText) {
		try {
			return getDriver().findElement(By.partialLinkText(linkText));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public List<WebElement> findElementsByCssSelector(String css) {
		try {
			return getDriver().findElements(By.cssSelector(css));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public WebElement findElementByTagName(String tagName) {
		WebElement x = getDriver().findElement(By.tagName(tagName));
		// System.out.println(x);
		return x;
	}

	public List<WebElement> findElementsByTagName(String TagName) {
		try {
			return getDriver().findElements(By.tagName(TagName));
		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public List<WebElement> findElementsDynamicalByTagName(String TagName, int seconds, boolean isNull) {
		try {

			for (int i = 0; i < seconds; i++) {
				List<WebElement> webElement = getDriver().findElements(By.tagName(TagName));
				if (isNull) {
					if ( webElement== null) {
						return null;
					}
				}
				if (!isNull) {
					if (webElement != null) {
						return webElement;
					}
				}

				waitForAFixedPeriod(1);
			}
			return null;

		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}

	public List<WebElement> findElementsDynamicalByTagNameWithNr(String TagName, int seconds, boolean isNull,int Number) {
		try {

			for (int i = 0; i < seconds; i++) {
				List<WebElement> webElement = getDriver().findElements(By.tagName(TagName));
				if (isNull) {
					if ( webElement== null) {
						return null;
					}
				}
				if (!isNull) {
					if (webElement != null) {
						return webElement;
					}
				}

				waitForAFixedPeriod(1);
			}
			return null;

		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}


	public WebElement findElementDynamicallyById(String id, int seconds, boolean isNull) {
		try {

			for (int i = 0; i < seconds; i++) {
				WebElement webElement = getDriver().findElement(By.id(id));

				if (isNull) {
					if (webElement == null) {
						return null;
					}
				}
				if (!isNull) {
					if (webElement != null) {
						return webElement;
					}
				}

				waitForAFixedPeriod(2);
			}
			return null;

		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}
	public List<WebElement> findElementsDynamicallyById(String id, int seconds, boolean isNull) {
		try {

			for (int i = 0; i < seconds; i++) {
				List<WebElement> webElement = getDriver().findElements(By.id(id));

				if (isNull) {
					if (webElement == null) {
						return null;
					}
				}
				if (!isNull) {
					if (webElement != null) {
						return webElement;
					}
				}

				waitForAFixedPeriod(1);
			}
			return null;

		} catch (NoSuchElementException e) {
			// System.out.println("This is the exception " + e);
		}
		return null;
	}


}
