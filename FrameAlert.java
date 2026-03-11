package Assignment;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameAlert {

    public static void main(String[] args) {

        // Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Load URL
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");

        // Maximize browser
        driver.manage().window().maximize();

        // Add implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Switch to frame
        driver.switchTo().frame("iframeResult");

        // Click Try It button
        driver.findElement(By.xpath("//button[text()='Try it']")).click();

        // Handle alert
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("TestLeaf");
        alert.accept();   // use alert.dismiss() for Cancel

        // Verify displayed text
        WebElement text = driver.findElement(By.id("demo"));
        String result = text.getText();

        if (result.contains("TestLeaf")) 
        {
            System.out.println("Test Passed: Text displayed correctly");
        } 
        else 
        {
            System.out.println("Test Failed: Text not displayed correctly");
        }

        // Close browser
        //driver.quit();
    }
}
