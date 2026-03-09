package sel3;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

@SuppressWarnings("unused")
public class GuiElementsAutomation {

    public static void main(String[] args) throws InterruptedException {
        // Set the system property for the browser driver (if not using WebDriverManager)
        // System.setProperty("webdriver.chrome.driver", "path/to/your/chromedriver.exe");

        // Initialize the WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Use WebDriverWait for explicit waits
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        Actions actions = new Actions(driver);

        try {
            // Navigate to the URL
            driver.get("https://testautomationpractice.blogspot.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

            // --- 1. Text Fields (Name, Email, Phone, Address) ---
            driver.findElement(By.id("name")).sendKeys("Deekshitha");
            driver.findElement(By.id("email")).sendKeys("Deekshitha@example.com");
            driver.findElement(By.id("phone")).sendKeys("1234567890");
            driver.findElement(By.id("textarea")).sendKeys("123 Automation St, hyd City");

            // --- 2. Radio Buttons (Gender) ---
            WebElement femaleRadio = driver.findElement(By.id("female"));
            if (!femaleRadio.isSelected()) {
                femaleRadio.click();
            }

            // --- 3. Checkboxes (Days) ---
            driver.findElement(By.id("sunday")).click();
            driver.findElement(By.id("wednesday")).click();
            driver.findElement(By.id("friday")).click();

            // --- 4. Dropdowns (Country, Colors, Sorted List) ---
            // Country (Select by visible text)
            Select countryDropdown = new Select(driver.findElement(By.id("country")));
            countryDropdown.selectByVisibleText("United States");

            // Colors (Select by value, it's a multi-select but we can select one for demonstration)
            Select colorsDropdown = new Select(driver.findElement(By.id("colors")));
            colorsDropdown.selectByValue("Green");

            // Sorted List (Select by index)
            Select sortedListDropdown = new Select(driver.findElement(By.id("animals")));
            sortedListDropdown.selectByIndex(3); // Selects 'Dog'

            // --- 5. Date Picker ---
            // The site uses a jQuery date picker. We click the input field to open the calendar
            WebElement dateInput = driver.findElement(By.id("datepicker"));
            dateInput.click();
            // Wait for the date picker to appear and select a date (e.g., 22)
            WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='22']")));
            dateElement.click();

            // --- 6. File Upload Fields ---
            // Provide the absolute path to a dummy file on your system
            WebElement fileUpload = driver.findElement(By.id("fileupload"));
            File uploadFile = new File("path/to/your/dummy_file.txt"); // *** Change this path ***
            fileUpload.sendKeys(uploadFile.getAbsolutePath());

            // --- 7. Sliders ---
            // Sliders usually involve using the Actions class to drag the handle
            WebElement sliderHandle = driver.findElement(By.xpath("//div[@id='slider']//span"));
            // Move slider to a specific offset (e.g., halfway)
            actions.dragAndDropBy(sliderHandle, 100, 0).build().perform();

            // --- 8. Alerts ---
            WebElement generateAlertButton = driver.findElement(By.xpath("//button[text()='Alert']"));
            generateAlertButton.click();
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert Text: " + alert.getText());
            alert.accept(); // Accept the alert

            // --- 9. Mouse Hover ---
            WebElement mouseHoverElement = driver.findElement(By.id("toolTip1"));
            actions.moveToElement(mouseHoverElement).build().perform();
            // Optional: Add a wait to see the tooltip
            Thread.sleep(2000); 

            // --- 10. Double Click Actions ---
            WebElement doubleClickButton = driver.findElement(By.xpath("//button[text()='Double Click Me']"));
            actions.doubleClick(doubleClickButton).build().perform();
            // An alert is generated upon double click, handle it
            Alert doubleClickAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Double Click Alert Text: " + doubleClickAlert.getText());
            doubleClickAlert.accept();

            // --- 11. Drag and Drop Actions ---
            WebElement sourceElement = driver.findElement(By.id("draggable"));
            WebElement targetElement = driver.findElement(By.id("droppable"));
            actions.dragAndDrop(sourceElement, targetElement).build().perform();
            
            // Verify that the action was successful (e.g., check text changes)
            String targetText = targetElement.getText();
            if (targetText.equals("Dropped!")) {
                System.out.println("Drag and drop successful.");
            } else {
                System.out.println("Drag and drop failed.");
            }

            System.out.println("All GUI elements interacted with successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Optional: Keep the browser open for a few seconds to verify actions visually
            Thread.sleep(5000);
            driver.quit();
        }
    }
}

