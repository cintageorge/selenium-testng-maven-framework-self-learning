package tests;


import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.sauceDemo.LoginPage;
import pages.sauceDemo.ProductsPage;



public class LoginTest extends BaseTest {
	
	@DataProvider(name="validLoginUsers")
	public Object[][] loginData(){
		
		return new Object[][] {
			
			{"standard_user"},
			{"problem_user"},
			{"performance_glitch_user"},
			{"error_user"},
			{"visual_user"}
		};
	}
	
	@Test(dataProvider="validLoginUsers")
	public void verifyLogin(String username) {
			
				
		LoginPage login= new LoginPage(driver);
		
		ProductsPage products= new ProductsPage(driver);
		
		login.enterUsername(username);
		login.enterPassword("secret_sauce");
		
		login.clickLogin();
		
					
		Assert.assertEquals(products.getTitle(), "Products");
		
		products.clickLogout();
		
		
		System.out.println("Login verified for :"+username);
		
			
	}

}
