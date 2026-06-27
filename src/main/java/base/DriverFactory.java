package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
	
	public static WebDriver getDriver() {
		
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--incognito");
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-features=PasswordCheck");
		options.addArguments("--disable-features=PasswordLeakDetection");
		options.addArguments("--guest");

		Map<String, Object> prefs = new HashMap<>();

		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);

		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		
		
		driver.manage().window().maximize();
		
		return driver;
		
	}

}
