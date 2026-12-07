package POMForWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class POMForFindingWebElements {
	WebDriver driver;
	
	By txt_emailAddress = By.xpath("//input[@id='input-email']");
	By txt_Password = By.xpath("//input[@id='input-password']");
	By login_btn = By.xpath("//input[@class='btn btn-primary']");
	By ForgottenPassword = By.xpath("//a[contains(text(),'Forgotten Password')]");
	By txt_Logout = By.linkText("Logout");
	
	public POMForFindingWebElements(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void ValidLoginFlow(String ValidUsername, String ValidPassword) {
		driver.findElement(txt_emailAddress).sendKeys(ValidUsername);
		driver.findElement(txt_Password).sendKeys(ValidPassword);
	}
	
	public void InvalidLoginFlow(String InvalidUsername, String InvalidPassword) {
		driver.findElement(txt_emailAddress).sendKeys(InvalidUsername);
		driver.findElement(txt_Password).sendKeys(InvalidPassword);
	}
	
	public void Loginbtn() {
		driver.findElement(login_btn).click();
	}
	
	public void ClickonForgottenPasswordlink() {
	    System.out.println("CURRENT URL: " + driver.getCurrentUrl());
	    System.out.println(driver.getPageSource());
	}
	
	public void ForgotPWDpage() {
		driver.findElement(ForgottenPassword).isDisplayed();
		String CurrentURL= driver.getCurrentUrl();
		System.out.println("-- The CurrentURL that is displayed is:"+ CurrentURL);
		
	}
	
	public boolean checkLogoutLink() {
		return driver.findElement(txt_Logout).isDisplayed();
	}
	
}
