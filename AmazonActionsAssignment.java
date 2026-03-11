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
import org.openqa.selenium.io.FileHandler;

public class AmazonActionsAssignment {

    public static void main(String[] args) throws Exception {

        // Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Load URL
        driver.get("https://www.amazon.in/");

        // Maximize window
        driver.manage().window().maximize();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Create Actions object
        Actions actions = new Actions(driver);

        // Search for "oneplus 9 pro"
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        actions.moveToElement(searchBox).click().sendKeys("oneplus 9 pro").perform();

        WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
        actions.moveToElement(searchButton).click().perform();

        // Get price of first product
        WebElement price = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
        System.out.println("Price of first product: ₹" + price.getText());

        // Get customer ratings count
        //WebElement ratings = driver.findElement(By.xpath("(//span[@class='a-size-base s-underline-text'])[1]"));
        //System.out.println("Customer ratings: " + ratings.getText());

        // Click first product image link
        WebElement firstProduct = driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));
        actions.moveToElement(firstProduct).click().perform();

        // Switch to new window
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            driver.switchTo().window(win);
        }

        // Take screenshot of product page
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("./screenshots/OnePlus9Pro.png");
        FileHandler.copy(src, dest);

        // Click Add to Cart
        WebElement addToCart = driver.findElement(By.id("add-to-cart-button"));
        actions.moveToElement(addToCart).click().perform();

        // Get cart subtotal
        WebElement subtotal = driver.findElement(By.id("attach-accessory-cart-subtotal"));
        System.out.println("Cart Subtotal: " + subtotal.getText());

        // Close browser
        driver.quit();
    }
}
