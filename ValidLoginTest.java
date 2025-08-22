package TestCases;

import base.BaseTest;

import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utilities.ConfigReader;
import Pages.Loginpage;
import base.*;
import utilities.ConfigReader;

public class ValidLoginTest extends BaseTest {
	WebDriver driver;

	@Test
	public void validLogiTest() throws Exception {
		Loginpage lp = new Loginpage(driver);
		ConfigReader read = new ConfigReader();
		String UN = read.fetchProperty("username");
		String Pwd = read.fetchProperty("password");

		lp.login(UN, Pwd);

	}

}
