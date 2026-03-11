package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationTestNG {

    @Test
    @Parameters({"url", "username", "password", "companyName", "description"})
    public void createLegalEntity(String url, String username, String password,String companyName, String description) {

        // Launch browser
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Load URL
        driver.get(url);

        // Login
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("Login")).click();

        // App Launcher (toggle menu)
        driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();

        // View All
        driver.findElement(By.xpath("//button[text()='View All']")).click();

        // Click Legal Entities
        driver.findElement(By.xpath("//p[text()='Legal Entities']")).click();

        // Dropdown → New Legal Entity
        driver.findElement(By.xpath("//div[@title='New']")).click();

        // Enter Company Name
        driver.findElement(By.xpath("//input[@name='CompanyName__c']")).sendKeys(companyName);

        // Enter Description
        driver.findElement(By.xpath("//textarea[@name='Description__c']")).sendKeys(description);

        // Select Status = Active
        driver.findElement(By.xpath("//button[@aria-label='Status']")).click();
        driver.findElement(By.xpath("//span[text()='Active']")).click();

        // Save
        driver.findElement(By.xpath("//button[@name='SaveEdit']")).click();

        // Verify Alert Message for Name field
        String alertText = driver.findElement(By.xpath("//div[contains(text(),'Complete this field')]")).getText();

        System.out.println("Alert Message Displayed: " + alertText);

        // Close browser
        driver.quit();
    }
}
