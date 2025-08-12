package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class AccountRegistrationTest extends BaseClass{

	@Test(groups={"Regression","Master"})
	public void verifyAccountRegistration() {

		logger.info("******* Starting AccountRegistrationTest *****" );
		

		try {
		HomePage hp = new HomePage(driver);
		hp.clinkMyAccount();
		logger.info(" Clicked on MyAccount Link" );
		hp.clickRegister();
		logger.info(" Clicked on Register Link" );

		AccountRegistrationPage rp = new AccountRegistrationPage(driver);

		logger.info("Providing Customer Details" );
		rp.setFirstName(randomString().toUpperCase());
		rp.setLastName(randomString().toUpperCase());
		rp.setEmail(randomString()+"@gmail.com");
		
		rp.setTelephone(randomNumber());
		
		String password=random();
		
		rp.setPassword(password);
		rp.setConfirmPassword(password);
		rp.clickPolicy();
		rp.clickContinue();

		logger.info("Validating expected Message" );
		String message = rp.getConfirmationMsg();
		Assert.assertEquals(message, "Your Account Has Been Created!");
		}
		catch(Exception e) {
			logger.error("Test Failed");
			logger.debug("Debug logs...");
			Assert.fail();
		}
		
		logger.info("******* Completed AccountRegistrationTest *****" );

	}

	
}
