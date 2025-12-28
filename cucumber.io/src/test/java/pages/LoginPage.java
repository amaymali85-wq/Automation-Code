package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

import driver.DriverManager;
import io.cucumber.datatable.DataTable;
import utils.WebUtils;

public class LoginPage {
	
	WebUtils webUtils = new WebUtils();
    private WebDriver driver = DriverManager.getDriver();

    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.id("login");
    By sundaysCheckBox = By.xpath("//input[@id='sunday']");
    By tuesdaysCheckBox = By.xpath("//input[@id='tuesday']");
    
    WebElement usernameEle() {
    	return driver.findElement(username);
    }
    
    WebElement sundayEle() {
    	return driver.findElement(sundaysCheckBox);
    }
    
    WebElement tuesdayEle() {
    	return driver.findElement(tuesdaysCheckBox);
    }

    public void open() {
        driver.get("https://example.com/login");
    }

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    
    
	public void openGivenURL(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
	}

	public void srollToElement() {
		// TODO Auto-generated method stub
		webUtils.scrollToElement(usernameEle());
	}

	public void enterTheValueInTheField() {
		// TODO Auto-generated method stub
		webUtils.enterTheValue("Yama" , usernameEle());
	}

	public void getTheValueOfField() {
		// TODO Auto-generated method stub
		System.out.println(usernameEle().getText());
	}

	public void clickOnRadioButton(DataTable dataTable) {
		// TODO Auto-generated method stub
		System.out.println(" Data Table "+dataTable);
		sundayEle().click();
		tuesdayEle().click();
		
		
		driver.findElement(RelativeLocator.with(By.xpath("")).above(loginBtn));
		driver.findElement(RelativeLocator.with(By.id("id")).below(loginBtn));
		driver.findElement(RelativeLocator.with(By.className("class")).near(loginBtn));
		driver.findElement(RelativeLocator.with(By.xpath("xpath")).toLeftOf(loginBtn));
		driver.findElement(RelativeLocator.with(By.id("id")).toRightOf(loginBtn));
		
		
	}
}
