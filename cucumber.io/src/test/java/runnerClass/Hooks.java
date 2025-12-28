package runnerClass;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
	public static WebDriver driver;
	 @Before
	    public void beforeScenario() {
	        System.out.println("=== Starting Scenario ===");
//	        System.setProperty("webdriver.chrome.driver", "D:\\Amay\\selenium\\chromeDriver\\chromedriver.exe");
//			driver = new ChromeDriver();
	        
//	        ways 1 to declare driver
//	        driver = WebDriverManager.chromedriver().create();
//	        DriverManager.setDriver(driver);
	        
//	        ways 2 to declare driver	        
//	        WebDriverManager.chromedriver().setup();
//	        driver = new ChromeDriver();
	        
	        ChromeOptions co = new ChromeOptions();
	        System.out.println(co.getBrowserName());
	        System.out.println(co.getBrowserVersion());
//	        co.addArguments("--headless=new"); // run in background
	        co.addArguments("--disable-gpu");
	        co.addArguments("--incognito");
	        co.addArguments("--window-size=1920,1080");
	        co.addArguments("--start-maximized");
	        driver = new ChromeDriver(co);
	        driver.manage().window().maximize();

	    }

	    @After
	    public void afterScenario() throws InterruptedException {
	        System.out.println("=== Ending Scenario ===");
	        Thread.sleep(3000);
			driver.close();
			driver.quit();
	    }
}
