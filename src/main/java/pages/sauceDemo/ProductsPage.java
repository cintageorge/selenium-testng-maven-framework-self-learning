package pages.sauceDemo;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class ProductsPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	private By productsList= By.id("inventory_container");
	private By title=By.className("title");
	private By sideBar=By.id("react-burger-menu-btn");
	private By logout=By.id("logout_sidebar_link");
	
	public ProductsPage(WebDriver driver){
		
		this.driver=driver;
		wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
	}
	
	public String getTitle() {
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
	}
	
	public void clickLogout() {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(sideBar)).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(logout)).click();
	}
	
	

	
}
