package pages.sauceDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	
	private By userName= By.id("user-name");
	private By password=By.id("password");
	private By loginBtn=By.id("login-button");
	
	
	public LoginPage(WebDriver driver){
		
		this.driver=driver;
		wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
	}
	
	public void enterUsername(String user) {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(userName)).sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
	}
	
	public void clickLogin() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn)).click();
		wait.until(ExpectedConditions.urlContains("inventory"));
	}
	
	
}
