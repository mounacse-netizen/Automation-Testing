package Assignment;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class SnapdealActionsAssignment {

    public static void main(String[] args) throws Exception {

        //Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Launch Snapdeal
        driver.get("https://www.snapdeal.com/");

        Actions actions = new Actions(driver);

        // Mouse hover on Men's Fashion
        WebElement mensFashion = driver.findElement(By.xpath("//span[text()=\"Men's Fashion\"]"));
        actions.moveToElement(mensFashion).perform();

        //Click Sports Shoes
        driver.findElement(By.xpath("//span[text()='Sports Shoes']")).click();

        //Get count of sports shoes
        String count = driver.findElement(By.xpath("//span[@class='category-name category-count']")).getText();
        System.out.println("Sports Shoes Count: " + count);

        //Click Training Shoes
        driver.findElement(By.xpath("//div[text()='Training Shoes']")).click();

        //Sort by Low to High
        driver.findElement(By.xpath("//div[contains(text(),'Sort by')]")).click();
        driver.findElement(By.xpath("//li[@data-sorttype='plth']")).click();

        //Verify sorting
        List<WebElement> priceElements = driver.findElements(By.xpath("//span[@class='lfloat product-price']"));
        List<Integer> prices = new ArrayList<>();

        for (WebElement price : priceElements) 
        {
            prices.add(Integer.parseInt(price.getText().replaceAll("[^0-9]", "")));
        }

        if (prices.get(0) <= prices.get(prices.size() - 1)) 
        {
            System.out.println("Products sorted Low to High");
        }

        //Select price range (500-700)
        driver.findElement(By.xpath("//input[@name='fromVal']")).clear();
        driver.findElement(By.xpath("//input[@name='fromVal']")).sendKeys("500");

        driver.findElement(By.xpath("//input[@name='toVal']")).clear();
        driver.findElement(By.xpath("//input[@name='toVal']")).sendKeys("700");

        driver.findElement(By.xpath("//div[contains(text(),'GO')]")).click();

        //Filter by color (Black)
        driver.findElement(By.xpath("//label[@for='Color_s-Black']")).click();

        // Verify applied filters
        WebElement appliedFilters = driver.findElement(By.xpath("//div[@class='filters']"));
        System.out.println("Applied Filters: " + appliedFilters.getText());

        // Mouse hover on first shoe
        WebElement firstShoe = driver.findElement(By.xpath("(//picture)[1]"));
        actions.moveToElement(firstShoe).perform();

        // Click Quick View
        driver.findElement(By.xpath("//div[contains(text(),'Quick View')]")).click();

        //Print cost & discount
        String cost = driver.findElement(By.xpath("//span[@class='payBlkBig']")).getText();
        String discount = driver.findElement(By.xpath("//span[@class='percent-desc ']")).getText();

        System.out.println("Cost: Rs." + cost);
        System.out.println("Discount: " + discount);

        //Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        Files.copy(src, new File("snapdeal_shoe.png"));

        //Close current window
        driver.findElement(By.xpath("//div[@class='close close1 marR10']")).click();

        //Close main window
        //driver.quit();
    }
}
