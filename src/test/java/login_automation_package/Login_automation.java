package login_automation_package;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;

public class Login_automation {

    WebDriver driver;

    @BeforeClass
    public void setupEnvironment() {

        System.out.println("Setup Environment");
    }

    @BeforeMethod
    public void launchBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
    }

    @DataProvider(name="loginData")
    public Object[][] getData() {

        return new Object[][] {

                {"standard_user","secret_sauce","success"},
                {"standard_user","wrongpass","error"},
                {"wronguser","secret_sauce","error"},
                {"","","empty"}
        };
    }


    @Test(dataProvider="loginData", retryAnalyzer = RetryAnalyzer.class)
    public void loginTest(String username, String password, String expectedResult)
            throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys(username);

        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        if(expectedResult.equals("success")) {

            String url = driver.getCurrentUrl();

            Assert.assertTrue(url.contains("inventory"),
                    "Login failed with valid credentials");

            System.out.println("Login successful");

        }
        else {

            String error =
                    driver.findElement(By.xpath("//h3[@data-test='error']")).getText();

            Assert.assertTrue(error.length() > 0,
                    "Error message not displayed");

            System.out.println("Error validated");
        }
    }

    @AfterMethod
    public void teardown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            try {

                // create screenshots folder inside project
                String path = System.getProperty("user.dir") + "/screenshots/";

                File folder = new File(path);

                if (!folder.exists()) {
                    folder.mkdirs();
                }

                // take screenshot
                TakesScreenshot ts = (TakesScreenshot) driver;

                File src = ts.getScreenshotAs(OutputType.FILE);

                String fileName = result.getName() + "_" + System.currentTimeMillis() + ".png";

                File dest = new File(path + fileName);

                FileHandler.copy(src, dest);

                System.out.println("Screenshot saved at: " + dest.getAbsolutePath());

            } catch (Exception e) {

                e.printStackTrace();
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }
   

    @AfterClass
    public void cleanupEnvironment() {

        System.out.println("Cleanup Environment");
    }
}


