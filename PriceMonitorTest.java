package amazontesting;

public class PriceMonitorTest {

    public static void main(String[] args) {

        double productPrice = 2500.0;
        double thresholdPrice = 3000.0;

        if(productPrice < thresholdPrice) {
            System.out.println("ALERT: Price dropped below threshold!");
            System.out.println("Current Price: ₹" + productPrice);
        } else {
            System.out.println("Price is above threshold.");
        }
    }
}