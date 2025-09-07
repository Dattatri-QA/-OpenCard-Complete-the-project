package com.testCases;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import com.baseClass.BaseClass;
import com.pageObjects.HomePgae;
import com.pageObjects.LoginPage;
import com.pageObjects.MyAccountPage;
import com.utilities.DataProviders; // 

public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups = "Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp) {

		logger.info("****** Starting TC003_LoginDDT ******");
		try {
			HomePgae hp = new HomePgae(driver);
			hp.clickMyAccount();
			hp.clickLogin();

			LoginPage page = new LoginPage(driver);
			logger.info("****** Starting LoginPage ******");
			page.setEmail(email);
			page.setPassword(pwd);
			page.clickLogin();

			logger.info("****** Checking MyAccountPage ******");
			MyAccountPage my = new MyAccountPage(driver);
			boolean targetPage = my.isMyAccountPageExits();

			if (exp.equalsIgnoreCase("Valid")) {
				if (targetPage) {
					assertTrue(true);
					my.clickLogout();
				} else {
					assertTrue(false, "Login should be successful but failed");
				}
			}

			if (exp.equalsIgnoreCase("Invalid")) {
				if (targetPage) {
					assertTrue(false, "Login should fail but passed");
					my.clickLogout();
				} else {
					assertTrue(true);
				}
			}

		} catch (Exception e) {
			logger.error("Exception occurred in TC003_LoginDDT: " + e.getMessage());
			fail();
		}
		logger.info("****** Finished TC003_LoginDDT ******");
	}
}
