package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastName;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement email;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telephone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement passowrd;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement confirmPassowrd;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement checkedPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueButton;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confirmationMessage;

	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}

	public void setLastName(String lname) {
		lastName.sendKeys(lname);
	}

	public void setEmail(String emailId) {
		email.sendKeys(emailId);
		System.out.println(emailId);
	}

	public void setTelephone(String number) {
		telephone.sendKeys(number);
	}

	public void setPassword(String pwd) {
		passowrd.sendKeys(pwd);
		System.out.println(pwd);
	}

	public void setConfirmPassword(String pwd) {
		confirmPassowrd.sendKeys(pwd);
	}

	public void clickPolicy() {
		checkedPolicy.click();
	}

	public void clickContinue() {
		continueButton.click();
		
		//continueButton.submit();
		
//		Actions act=new Actions(driver);
//		act.moveToElement(continueButton).click().perform();
		
//		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(10));
//		myWait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
		
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", continueButton);
		
	}

	public String getConfirmationMsg() {
		try {
			return confirmationMessage.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
	}

}
