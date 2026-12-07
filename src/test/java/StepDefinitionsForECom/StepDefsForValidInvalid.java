package StepDefinitionsForECom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import POMForWebElements.POMForFindingWebElements;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import junit.framework.Assert;

public class StepDefsForValidInvalid {
	WebDriver driver;
	POMForFindingWebElements POMFind;
	
	
	@Before
	public void browsersetup() {
		driver= new EdgeDriver();
	}
	
	@After
	public void teardown() {
		if(driver!=null) {
		driver.quit();
		}
	}
	
	@Given("user is on the ECom Website")
	public void user_is_on_the_e_com_website() throws InterruptedException {
		POMFind = new POMForFindingWebElements(driver);
		String ProjectPath = System.getProperty("user.dir");
		System.setProperty("webdriver.edge.driver", "D:/Eclipse/CucumberTesting/CucumberMiniProjectonEComWebsite/src/test/java/Drivers/msedgedriver.exe");
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println("-- Im on the NaveenAutomationLabs WebPage ---");
		Thread.sleep(5000);
	}

	@Given("user enters valid {string} and {string}")
	public void ValidUsernameAndPassword(String ValidUsename, String ValidPassword) throws InterruptedException {
		POMFind.ValidLoginFlow(ValidUsename, ValidPassword);
		Thread.sleep(2000);
	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
		POMFind.Loginbtn();
	}

	@Then("user is logged in successfully")
	public void user_is_logged_in_successfully() {
		String nowURL = driver.getCurrentUrl();
		Assert.assertEquals(POMFind.checkLogoutLink(), true);
		if(nowURL != "https://naveenautomationlabs.com/opencart/index.php?route=account/account") {
			System.out.println("-- Im on the Correct URL Bruh-- ");
		}
	}

	@Given("user enters {string} and {string}")
	public void InvalidLoginDetailsFlow(String InvalidUsername, String InvalidPassword) throws InterruptedException {
		POMFind.InvalidLoginFlow(InvalidUsername, InvalidPassword);
		Thread.sleep(2000);
	}

	@When("clicks on login button")
	public void clicks_on_login_button() {
		POMFind.Loginbtn();
		
	}

	@Then("user is presented with a login {string}")
	public void ErrorCaputre(String ExpectedMessage) {
	    String ActualMessage = driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]")).getText();
	    Assert.assertEquals(ExpectedMessage, ActualMessage);
	}

	@When("user clicks on the Forgotten Password button")
	public void user_clicks_on_the_forgotten_password_button() {
		POMFind.ClickonForgottenPasswordlink();
	}

	@Then("user is redirected Forgotten Password Page")
	public void user_is_redirected_forgotten_password_page() {
		POMFind.ForgotPWDpage();
	}

}
