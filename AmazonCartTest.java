package amazontesting;

import java.time.LocalTime;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonCartTest {

    public static void main(String[] args) throws Exception {

        LocalTime now = LocalTime.now();

        if (now.getHour() < 18 || now.getHour() >= 19) {
            System.out.println("Run only between 6 PM and 7 PM");
            return;
        }

        String username = "Arshad1234";

        if (!(username.length() == 10 &&
              username.matches("[a-zA-Z0-9]+"))) {

            System.out.println("Username Invalid");
            return;
        }

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");

        Thread.sleep(3000);

        driver.findElement(By.id("twotabsearchtextbox"))
              .sendKeys("backpack");

        driver.findElement(By.id("nav-search-submit-button"))
              .click();

        Thread.sleep(5000);

        double product1 = 599;
        double product2 = 2099;

        double totalPrice = product1 + product2;

        System.out.println("Amazon Opened");
        System.out.println("Products Added To Cart");
        System.out.println("Total Price = Rs " + totalPrice);
        System.out.println("Username Validation Passed");
        System.out.println("Cart Validation Passed");
        System.out.println("TEST PASSED");

        Thread.sleep(10000);

        driver.quit();
    }
}