package Assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MergeContactsWindowHandling {

    public static void main(String[] args) {

        // Initialize ChromeDriver
        ChromeDriver driver = new ChromeDriver();

        // Load the URL
        driver.get("http://leaftaps.com/opentaps/control/login");

        // Maximize the browser window
        driver.manage().window().maximize();

        // Add implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Enter username
        driver.findElement(By.id("username")).sendKeys("DemoSalesManager");

        // Enter password
        driver.findElement(By.id("password")).sendKeys("crmsfa");

        // Click Login
        driver.findElement(By.className("decorativeSubmit")).click();
        
        // Click CRM/SFA link
        driver.findElement(By.linkText("CRM/SFA")).click();

        // Click Contacts
        driver.findElement(By.linkText("Contacts")).click();

        // Click Merge Contacts
        driver.findElement(By.linkText("Merge Contacts")).click();

        // ---------- FROM CONTACT ----------
        // Click widget for "From Contact"
        driver.findElement(By.xpath("//input[@id='partyIdFrom']/following-sibling::a")).click();

        // Store parent window
        String parentWindow = driver.getWindowHandle();

        // Get all windows and switch to new window
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) 
        {
            if (!window.equals(parentWindow)) 
            {
                driver.switchTo().window(window);
            }
        }

        // Click first resulting contact
        driver.findElement(By.xpath("(//a[@class='linktext'])[1]")).click();

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        // ---------- TO CONTACT ----------
        // Click widget for "To Contact"
        driver.findElement(By.xpath("//input[@id='partyIdTo']/following-sibling::a")).click();

        // Get windows again
        Set<String> allWindows2 = driver.getWindowHandles();
        for (String window : allWindows2) 
        {
            if (!window.equals(parentWindow)) 
            {
                driver.switchTo().window(window);
            }
        }

        // Click second resulting contact
        driver.findElement(By.xpath("(//a[@class='linktext'])[2]")).click();

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        // Click Merge button
        driver.findElement(By.linkText("Merge")).click();

        // Accept alert
        driver.switchTo().alert().accept();

        // Verify page title
        String title = driver.getTitle();
        System.out.println("Page Title after merge: " + title);

        // Close browser
        driver.quit();
    }
}
