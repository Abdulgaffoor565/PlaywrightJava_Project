package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {

	@Test(priority = 1)
	public void LoginTest01() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking login button");
		loginpage.clickLoginButton();

		test.info("checking home page");
		homepage.clicktimeLink();

		test.info("all steps completed");
	}

	@Test(priority = 2)
	public void LoginTest02() {

		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}

	@Test(priority = 3)
	public void LoginTest03() {
		LoginPage loginpage = new LoginPage(page);
//		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking login button");
		loginpage.clickLoginButton();

		test.info("checking home page");
		// homepage.clicktimeLink();

		test.info("all steps completed");

	}
}