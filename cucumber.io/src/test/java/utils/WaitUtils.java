package utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverManager;

public class WaitUtils {
	static WebDriver driver = DriverManager.getDriver();
	public static void explictWait(WebElement ele) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public static void fluentWait(WebElement ele) {
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(13))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring((NoSuchElementException.class),  (StaleElementReferenceException.class));
		
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
}
