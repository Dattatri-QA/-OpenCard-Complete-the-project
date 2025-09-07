package com.testCases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import com.baseClass.BaseClass;
import com.pageObjects.AccountRegisterPage;
import com.pageObjects.HomePgae;

public class TC001_AccountRegisterTest extends BaseClass {

    @Test(groups = {"Regression", "Master"})
    public void verify_account_registration() {

        logger.info("***** Starting TC001_AccountRegisterTest *****");

        try {
            // Navigate to Register Page
            HomePgae home = new HomePgae(driver);
            home.clickMyAccount();
            logger.info("Clicked on 'My Account'");
            home.clickRegister();
            logger.info("Clicked on 'Register'");

            // Fill Registration Form
            AccountRegisterPage regPage = new AccountRegisterPage(driver);
            logger.info("Filling in customer details...");

            regPage.setFirstName(randomString().toUpperCase());
            regPage.setLastName(randomString().toUpperCase());
            regPage.setEmail(randomString() + "@gmail.com");
            regPage.setTelePhone(randomNumber());

            String password = randomAlphaNumeric();
            regPage.setPassword(password);
            regPage.setPasswordConfirm(password);
            regPage.setAgreePrivacy();
            regPage.clickContinue();

            // Validation
            String confirmationMsg = regPage.getConfirmationMsg();
            logger.info("Confirmation Message: " + confirmationMsg);

            assertEquals(confirmationMsg, "Your Account Has Been Created!",
                    "❌ Account registration failed: Message not matched.");

        } catch (Exception e) {
            logger.error("❌ Test Failed due to exception: " + e.getMessage());
            try {
                captureScreen("verify_account_registration");
                logger.info("📸 Screenshot captured for failure.");
            } catch (Exception ex) {
                logger.error("❌ Failed to capture screenshot: " + ex.getMessage());
            }
            fail("❌ Test failed due to exception: " + e.getMessage());
        }

        logger.info("***** Finished TC001_AccountRegisterTest *****");
    }
}
