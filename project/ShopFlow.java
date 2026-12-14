package project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class ShopFlow {

    WebDriver driver;

    @BeforeTest
    public void prepare() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Step 1: open the products page and print the title and the URL.
    @Test(priority = 1)
    public void openShop() {
        // driver.get(...)
        // System.out.println("Title: " + ...);
        // System.out.println("URL:   " + ...);
    }

    // Step 2: type "top" in the search box, click the search button,
    //         then print how many products came back.
    @Test(priority = 2)
    public void searchProduct() {
        // find the search box, sendKeys("top")
        // find the search button, click()
        // count the result cards and print the number
    }

    // Step 3: count the brands in the sidebar. WORKED EXAMPLE - read it,
    //         then write the other three the same way.
    @Test(priority = 3)
    public void countBrands() {
        WebElement box = driver.findElement(By.className("brands-name"));
        List<WebElement> items = box.findElements(By.tagName("li"));
        System.out.println("brands on the page: " + items.size());
        for (WebElement i : items) {
            System.out.println(i.getText());
        }
    }

    // Step 4: click the Polo brand and print how many products its page shows.
    @Test(priority = 4)
    public void openOneBrand() {
        // click the brand link
        // count the products on the brand page and print the number
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
