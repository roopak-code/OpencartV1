package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class LoginDataDrivenTest extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups="DataDriven")
	public void verifyLogin(String email, String pwd, String exp) {

		logger.info("******Login Data Driven Test Case Execution is started******");

		try {
			HomePage hp = new HomePage(driver);
			hp.clinkMyAccount();
			hp.clickLogin();

			LoginPage lp = new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(pwd);
			lp.clickLogin();

			MyAccountPage mp = new MyAccountPage(driver);
			boolean pageStatus = mp.isMyAccountPageExits();

			if (exp.equalsIgnoreCase("valid")) {
				if (pageStatus == true) {
					Assert.assertTrue(true);
					mp.clickLogout();
				} else {
					Assert.assertTrue(false);
				}
			}

			if (exp.equalsIgnoreCase("Invalid")) {
				if (pageStatus == true) {
					mp.clickLogout();
					Assert.assertTrue(false);

				} else {
					Assert.assertTrue(true);
				}
			}
		} catch (Exception e) {
			Assert.fail();
		}

		logger.info("******Login Data Driven Test Case Execution is completed******");

	}

}
