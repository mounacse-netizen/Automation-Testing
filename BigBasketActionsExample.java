package Assignment;
import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class BigBasketActionsExample {

    public static void main(String[] args) throws Exception {

        //Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Load BigBasket URL
        driver.get("https://www.bigbasket.com/");

        Actions actions = new Actions(driver);

        //Click Shop by Category
        WebElement shopByCategory = driver.findElement(By.xpath("//button[contains(text(),'Shop by Category')]"));
        shopByCategory.click();

        //Mouse over Foodgrains, Oil & Masala
        WebElement foodGrains = driver.findElement(By.xpath("//a[text()='Foodgrains, Oil & Masala']"));
        actions.moveToElement(foodGrains).perform();

        //Mouse over Rice & Rice Products
        WebElement riceProducts = driver.findElement(By.xpath("//a[text()='Rice & Rice Products']"));
        actions.moveToElement(riceProducts).perform();

        //Click Boiled & Steam Rice
        driver.findElement(By.xpath("//a[text()='Boiled & Steam Rice']")).click();

        //Filter by brand "bb Royal"
        driver.findElement(By.xpath("//span[text()='bb Royal']")).click();

        //Click Tamil Ponni Boiled Rice
        driver.findElement(By.xpath("//h3[contains(text(),'Tamil Ponni Boiled Rice')]")).click();

        //Switch to product window
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) 
        {
            driver.switchTo().window(win);
        }

        //Select 5 Kg pack
        driver.findElement(By.xpath("//span[contains(text(),'5 kg')]")).click();

        //Get price
        String price = driver.findElement(By.xpath("//span[@class='Price___StyledLabel-sc-1v8s9l2-1']")).getText();
        System.out.println("Price of 5 Kg Rice: " + price);

        //Click Add button
        driver.findElement(By.xpath("//button[text()='Add']")).click();

        //Verify success message
        WebElement successMsg = driver.findElement(By.xpath("//div[contains(text(),'added to your basket')]"));

        if (successMsg.isDisplayed()) 
        {
            System.out.println("Item successfully added to cart");
        }
        else 
        {
            System.out.println("Item not added to cart");
        }

        //Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        Files.copy(src, new File("bigbasket_rice.png"));

        //Close child window
        driver.close();

        //Close main window
        //driver.quit();
    }
}
