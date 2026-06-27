package tests;


import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.sauceDemo.LoginPage;
import pages.sauceDemo.ProductsPage;



public class LoginTest extends BaseTest {
	
	@Test
	public void verifyLogin() {
		
		
		List<String>users= new ArrayList<>();
		
		users.add("standard_user");
		//users.add("locked_out_user");
		users.add("problem_user");
		users.add("performance_glitch_user");
		users.add("error_user");
		users.add("visual_user");
		
		LoginPage login= new LoginPage(driver);
		
		ProductsPage products= new ProductsPage(driver);
		
				
		for(String user:users) {
			
			
			login.enterUsername(user);
			login.enterPassword("secret_sauce");
			
			login.clickLogin();
			
						
			Assert.assertEquals(products.getTitle(), "Products");
			
			products.clickLogout();
			
			
			System.out.println("Login verified for :"+user);
			
		}
		
		
	}

}
