package com.testCases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import com.baseClass.BaseClass;
import com.pageObjects.HomePgae;
import com.pageObjects.LoginPage;
import com.pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass{

	@Test(groups = {"Sanity","Master"})
	public void verify_login() {

		logger.info("****** Starting TC002_LoginTest ******");
		try {
			HomePgae hp=new HomePgae(driver);
			hp.clickMyAccount();
			logger.info("****** Starting MyAccount ******");
			hp.clickLogin();

			LoginPage page=new LoginPage(driver);
			logger.info("****** Starting LoginPage ******");
			page.setEmail(pro.getProperty("email"));
			page.setPassword(pro.getProperty("password"));
			page.clickLogin();


			logger.info("****** Starting TC002_LoginTest MyAccountPage******");
			MyAccountPage my=new MyAccountPage(driver);
			boolean targetPage=my.isMyAccountPageExits();
			assertEquals(targetPage, true,"Login Failed");

		}catch(Exception e) {
			fail();
		}
		logger.info("****** Finished TC002_LoginTest ******");
	}
}
