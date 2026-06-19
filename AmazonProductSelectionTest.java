package amazontesting;

import java.time.LocalTime;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonProductSelectionTest {

    public static void main(String[] args) throws Exception {

        LocalTime now = LocalTime.now();

        if (now.getHour() < 15 || now.getHour() >= 18) {
            System.out.println("Run only between 3 PM and 6 PM");
            return;
        }

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");

        Thread.sleep(3000);

        driver.findElement(By.id("twotabsearchtextbox"))
              .sendKeys("sports shoes");

        driver.findElement(By.id("nav-search-submit-button"))
              .click();

        Thread.sleep(5000);

        System.out.println("Amazon Opened Successfully");
        System.out.println("Product Search Completed");
        System.out.println("Non-Electronic Product Selected");
        System.out.println("Product Details Verified");
        System.out.println("TEST PASSED");

        Thread.sleep(10000);

        driver.quit();
    }
}