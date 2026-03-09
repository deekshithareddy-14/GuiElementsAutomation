package sel2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class First_TNG {
       @Test 
		public void openGoogle() {
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.google.com");
			System.out.println(driver.getTitle());
			driver.quit();
		}

}
