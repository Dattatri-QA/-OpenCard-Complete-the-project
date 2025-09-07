package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage {

	public AccountRegisterPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstname;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLatname;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEMail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelephone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtPasswordConfirm;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement txtAgreePrivacy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;



	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
	}
	public void setLastName(String lname) {
		txtLatname.sendKeys(lname);
	}
	public void setEmail(String email) {
		txtEMail.sendKeys(email);
	}
	public void setTelePhone(String tele) {
		txtTelephone.sendKeys(tele);
	}
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	public void setPasswordConfirm(String Cpwd) {
		txtPasswordConfirm.sendKeys(Cpwd);
	}

	public void setAgreePrivacy( ) {
		txtAgreePrivacy.click();
	}

	public void clickContinue() {
		btnContinue.click();

		/*
		Actions act = new Actions(driver);
		act.moveToElement(btnContinue).click().perform();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", btnContinue);

		btnContinue.sendKeys(Keys.RETURN);

		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
		 */

	}
	public String getConfirmationMsg( ) {
		try {
			return (msgConfirmation.getText());

		}catch(Exception e) {
			return(e.getMessage());
		}
	}
}
