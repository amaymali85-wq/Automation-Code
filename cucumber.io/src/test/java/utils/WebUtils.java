package utils;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import runnerClass.Hooks;

public class WebUtils {

	public static WebDriver driver;

	public static WebDriver getDriver() {
		if (driver == null) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
		return driver;
	}

	@Test
	@Parameters({ "url" })
	public void urlLaunch(@Optional("https://default.com") String url) {
		driver.get(url);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		try {
			driver.getCurrentUrl().equalsIgnoreCase(url);
		} catch (Exception e) {
			System.out.println("Unable to Launch website!!!1");
			// TODO: handle exception
		}
	}

	public void clickOnElement(WebElement ele) {
		try {
			ele.click();
		} catch (ElementNotInteractableException e) {
			System.out.println(e.toString());

		}

	}

	public void scrollToElement(WebElement ele) {
		javaScriptExecutor().executeScript("arguments[0].scrollToElement(true);", ele);
	}

	public JavascriptExecutor javaScriptExecutor() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return js;
	}

	public void enterTheValue(String string, WebElement element) {
		// TODO Auto-generated method stub
		try {
			element.sendKeys(string);
		} catch (ElementNotInteractableException e) {
			System.out.println(e.toString());
		}
	}
}
