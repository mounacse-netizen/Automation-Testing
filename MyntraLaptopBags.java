package Assignment;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraLaptopBags {

    public static void main(String[] args) throws InterruptedException {

        //Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Open Myntra
        driver.get("https://www.myntra.com/");

        //Search for Laptop Bags
        driver.findElement(By.xpath("//input[@class='desktop-searchBar']"))
              .sendKeys("Laptop Bags\n");

        Thread.sleep(3000);

        //Click Men filter
        driver.findElement(By.xpath("//label[contains(text(),'Men')]")).click();

        Thread.sleep(3000);

        //Get total items count
        List<WebElement> products = driver.findElements(By.xpath("//li[@class='product-base']"));
        System.out.println("Total Laptop Bags Found: " + products.size());

        //Get list of Brands
        List<WebElement> brands = driver.findElements(By.xpath("//h3[@class='product-brand']"));
        System.out.println("\nList of Brands:");
        for (WebElement brand : brands) {
            System.out.println(brand.getText());
        }

        //Get list of Bag Names
        List<WebElement> bagNames = driver.findElements(By.xpath("//h4[@class='product-product']"));
        System.out.println("\nList of Laptop Bag Names:");
        for (WebElement bag : bagNames) {
            System.out.println(bag.getText());
        }

        //Close browser
        driver.quit();
    }
}
