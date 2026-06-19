package amazontesting;

import java.time.LocalTime;

public class OrderFlowTest {

    public static void main(String[] args) {

        LocalTime now = LocalTime.now();

        if (now.getHour() < 18 || now.getHour() >= 19) {
            System.out.println("Run only between 6 PM and 7 PM");
            return;
        }

        System.out.println("Product Searched");
        System.out.println("Product Added To Cart");

        double paymentAmount = 1500.0;

        if (paymentAmount > 500) {
            System.out.println("Payment Successful");
            System.out.println("Order Confirmed");
            System.out.println("TEST PASSED");
        } else {
            System.out.println("Payment Amount Must Be Greater Than Rs 500");
        }
    }
}