package amazontesting;

import java.time.LocalTime;

public class ProductFilterTest {

    public static void main(String[] args) {

        LocalTime now = LocalTime.now();

        if (now.getHour() < 15 || now.getHour() >= 18) {
            System.out.println("Run only between 3 PM and 6 PM");
            return;
        }

        String brand = "Canon";
        double price = 3500;
        double rating = 4.5;

        System.out.println("Product Searched");

        if (brand.startsWith("C") && price > 2000 && rating > 4) {
            System.out.println("Brand Filter Passed");
            System.out.println("Price Filter Passed");
            System.out.println("Rating Filter Passed");
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
    }
}