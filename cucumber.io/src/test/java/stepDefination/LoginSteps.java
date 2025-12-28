package stepDefination;

import org.openqa.selenium.WebDriver;

import driver.DriverManager;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;
import utils.WebUtils;


public class LoginSteps {
	HomePage hp = new HomePage();
	WebDriver driver = DriverManager.getDriver();
	WebUtils webUtils ;
	LoginPage loginpage = new LoginPage();
	@Given("user is on login page")
	public void user_is_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver.get("https://testautomationpractice.blogspot.com/");
		hp.verifyHomePage();
	    System.out.println("Hello");
	    
	}

	@When("user enters user {string}")
	public void user_enters_user(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println(string);
	}
	
	@When("user enters pass {string}")
	public void user_enters_pass(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println(string);
	}

	@When("user clicks login button")
	public void user_clicks_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("00");
	}

	@Then("user should be on home page")
	public void user_should_be_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Last Step ");
	}
	
	@Then("check the given value {string} is present in the webtable")
	public void check_the_given_value_green_is_present_in_the_webtable(String value) {
	    // Write code here that turns the phrase above into concrete actions
	    hp.elementCheckInWebTable(value);
	}
	
	
	
	@Given("user open the given URL {string}")
	public void user_open_the_given_url(String url) {
		try {
		    loginpage.openGivenURL(url);
		    Thread.sleep(2500);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Given("scroll to the element")
	public void scroll_to_the_element() {
		try {
		    loginpage.srollToElement();
		    Thread.sleep(2500);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@When("enter the value in the given field")
	public void enter_the_value_in_the_given_field() {
		try {
		    loginpage.enterTheValueInTheField();
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@When("get the value from the element and print")
	public void get_the_value_from_the_element_and_print() {
		try {
		    loginpage.getTheValueOfField();
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Then("click on the radio  button of")
	public void click_on_the_radio_button_of(io.cucumber.datatable.DataTable dataTable) {
		try {
		    loginpage.clickOnRadioButton(dataTable);
		    Thread.sleep(2500);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Then("select the {string} from the dropdown")
	public void select_the_from_the_dropdown(String string) {
		try {
		    loginpage.clickOnRadioButton(null);
		    Thread.sleep(2500);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}




}
