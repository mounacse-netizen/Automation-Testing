package Assignment;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FinanceYahoo {

    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Load Yahoo Finance
        driver.get("https://finance.yahoo.com/");

        // Mouse hover on More
        Actions actions = new Actions(driver);
        WebElement more = driver.findElement(By.xpath("//span[text()='More']"));
        actions.moveToElement(more).perform();

        // Click Crypto
        driver.findElement(By.xpath("//a[text()='Crypto']")).click();

        // Locate the table
        WebElement table = driver.findElement(By.xpath("//table"));

        // Locate all rows
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        System.out.println("Cryptocurrency Names:");

        // Iterate rows
        for (int i = 1; i < rows.size(); i++) {   // skip header row

            List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));

            if (columns.size() > 0) {
                // First column contains Crypto Name
                System.out.println(columns.get(0).getText());
            }
        }

        // Step 8: Close browser
        driver.quit();
    }
}
