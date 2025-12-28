package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driver.DriverManager;
import utils.WaitUtils;

public class HomePage {
	LoginPage lg;
	WaitUtils wait = new WaitUtils();

    WebDriver driver =DriverManager.getDriver() ;

    By homeTitle = By.xpath("//table[@id='productTable']");
    By colurWebTable = By.xpath("//Select[@id=\"colors\"]/option");
    By animalWebTable = By.xpath("//Select[@id=\"animals\"]/option");
    
//    public HomePage(WebDriver driver) {
//        this.driver = driver;                // assign properly
//        PageFactory.initElements(driver, this);
//    }

	 public WebElement productTable() {
    	return driver.findElement(homeTitle);
    }
	WebElement coloursTable() {
		return driver.findElement(colurWebTable);
	}
	WebElement animalTable() {
		return driver.findElement(animalWebTable);
	}
	
	public List<WebElement> coloursTableList() {
        return driver.findElements(colurWebTable);
    }

    public List<WebElement> animalTableList() {
        return driver.findElements(animalWebTable);
    }

	public void verifyHomePage() {
//		WaitUtils.explictWait(productTable());
//    	try {
//    		productTable().isDisplayed();
//    		WebUtils.scrollToElement(productTable());
//    		WebUtils.clickOnElement(productTable());
//    	}
//        catch (Exception e) {
//			// TODO: handle exception
//		}
    }

	public void elementCheckInWebTable(String value) {
		// TODO Auto-generated method stub
		List<WebElement> colours = coloursTableList();
		for (int i = 0; i < colours.size(); i++) {
			String colour = colours.get(i).getText();
			if (colour.equalsIgnoreCase(value)) {
				colours.get(i).click();
			}
		}

		List<WebElement> animals = animalTableList();
		for (int i = 0; i < animals.size(); i++) {
			String animal = animals.get(i).getText();
			if (animal.equalsIgnoreCase("Fox")) {
				animals.get(i).click();
			}
		}
		
	}
}
