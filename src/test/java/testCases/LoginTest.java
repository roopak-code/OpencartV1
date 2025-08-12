package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class LoginTest extends BaseClass{
	
	@Test(groups={"Sanity","Master"})
	public void login() {
		
		logger.info("******Login Test Case Execution is started******");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clinkMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage mp=new MyAccountPage(driver);
		boolean pageStatus=mp.isMyAccountPageExits();
		
		Assert.assertEquals(pageStatus, true,"Login Failed");
		}
		catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("******Login Test Case Execution is completed******");
	}

}
