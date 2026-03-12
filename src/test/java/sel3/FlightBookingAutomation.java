package sel3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class FlightBookingAutomation {

    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {

            // 1. Navigate to the Simple Travel Agency application
            driver.get("https://blazedemo.com/");

            // 2. Select departure city
            Select departure = new Select(driver.findElement(By.name("fromPort")));
            departure.selectByVisibleText("Boston");

            // 3. Select destination city
            Select destination = new Select(driver.findElement(By.name("toPort")));
            destination.selectByVisibleText("London");

            // 4. Click Find Flights
            driver.findElement(By.cssSelector("input[type='submit']")).click();

            // 5. Verify list of flights is displayed
            List<WebElement> flights = driver.findElements(By.xpath("//table/tbody/tr"));

            if (flights.size() > 0) {
                System.out.println("Flights are displayed.");
            } else {
                System.out.println("No flights found.");
                driver.quit();
                return;
            }

            // 6. Select one flight
            driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]/input")).click();

            // 7. Verify Purchase Flight page is displayed
            WebElement purchaseHeader = driver.findElement(By.xpath("//h2[contains(text(),'Your flight from')]"));

            if (purchaseHeader.isDisplayed()) {
                System.out.println("Purchase Flight page displayed.");
            }

            // 8. Enter personal details
            driver.findElement(By.id("inputName")).sendKeys("deekshitha");
            driver.findElement(By.id("address")).sendKeys("hyd kukatpally Street");
            driver.findElement(By.id("city")).sendKeys("hyd");
            driver.findElement(By.id("state")).sendKeys("telangana");
            driver.findElement(By.id("zipCode")).sendKeys("500072");

            // 9. Enter payment details
            Select cardType = new Select(driver.findElement(By.id("cardType")));
            cardType.selectByVisibleText("Visa");

            driver.findElement(By.id("creditCardNumber")).sendKeys("4111111111111111");
            driver.findElement(By.id("creditCardMonth")).clear();
            driver.findElement(By.id("creditCardMonth")).sendKeys("12");

            driver.findElement(By.id("creditCardYear")).clear();
            driver.findElement(By.id("creditCardYear")).sendKeys("2028");

            driver.findElement(By.id("nameOnCard")).sendKeys("deekshitha");

            driver.findElement(By.id("rememberMe")).click();

            // 10. Click Purchase Flight
            driver.findElement(By.cssSelector("input[type='submit']")).click();

            // 11. Verify booking confirmation
            WebElement confirmation = driver.findElement(By.xpath("//h1[contains(text(),'Thank you for your purchase today!')]"));

            if (confirmation.isDisplayed()) {
                System.out.println("Flight booking completed successfully!");
            }

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());
        }

        // Close browser
        driver.quit();
    }
}
