package com.baseClass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties pro;

    @BeforeClass(groups = { "Sanity", "Regression", "Master" })
    @Parameters({ "os", "browser" })
    public void setup(String os, String br) throws Exception {

        // Load config
        FileReader file = new FileReader(".\\src\\test\\resources\\config.properties");
        pro = new Properties();
        pro.load(file);

        // Setup logger
        logger = LogManager.getLogger(this.getClass());

        String executionEnv = pro.getProperty("execution_env").toLowerCase();

        if (executionEnv.equals("remote")) {
            // Remote Execution Setup
            DesiredCapabilities capa = new DesiredCapabilities();

            // OS platform mapping
            if (os.equalsIgnoreCase("windows")) {
                capa.setPlatform(Platform.WINDOWS);
            } else if (os.equalsIgnoreCase("Linux")) {
                capa.setPlatform(Platform.LINUX);
            } else {
                logger.error("Unsupported OS: " + os);
                throw new Exception("Unsupported OS: " + os);
            }

            // Browser mapping
            switch (br.toLowerCase()) {
                case "chrome":
                    capa.setBrowserName("chrome");
                    break;
                case "firefox":
                    capa.setBrowserName("firefox");
                    break;
                default:
                    logger.error("Unsupported browser: " + br);
                    throw new Exception("Unsupported browser: " + br);
            }

            // Grid URL (read from config.properties or hardcoded fallback)
            String gridURL = pro.getProperty("hubURL", "http://localhost:4444/wd/hub");
            driver = new RemoteWebDriver(new URL(gridURL), capa);

        } else if (executionEnv.equals("local")) {
            // Local Execution Setup
            switch (br.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default:
                    logger.error("Unsupported browser: " + br);
                    throw new Exception("Unsupported browser: " + br);
            }
        } else {
            logger.error("Invalid execution environment: " + executionEnv);
            throw new Exception("Invalid execution environment: " + executionEnv);
        }

        // Common setup
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get(pro.getProperty("appURL"));
        logger.info("Browser launched and navigated to: " + pro.getProperty("appURL"));
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(2000);
            driver.quit();
            logger.info("Browser closed");
        }
    }

    // Utility: Random String
    public String randomString() {
        return RandomStringUtils.randomAlphabetic(8);
    }

    // Utility: Random Number
    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    // Utility: Random Alpha-Numeric
    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(3);
    }

    // Utility: Capture Screenshot
    public static String captureScreen(String testName) throws IOException {
        if (driver == null) {
            System.out.println("❌ WebDriver is null. Screenshot not taken.");
            return null;
        }

        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String screenshotPath = System.getProperty("user.dir") + "\\screenshots\\" + testName + "_" + timeStamp + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File(screenshotPath));

        return screenshotPath;
    }
}
