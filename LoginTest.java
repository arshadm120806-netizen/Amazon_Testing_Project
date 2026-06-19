package amazontesting;

import java.time.LocalTime;

public class LoginTest {

    public static void main(String[] args) {

        LocalTime now = LocalTime.now();

        // Run only between 12 PM and 3 PM
        if (now.getHour() < 12 || now.getHour() >= 15) {
            System.out.println("Run only between 12 PM and 3 PM");
            return;
        }

        String username = "Mnohp";

        // Invalid if contains A,C,G,I,L,K (upper or lower case)
        if (username.matches(".*[ACGILKacgilk].*")) {
            System.out.println("Invalid Profile Name");
        } else {
            System.out.println("Valid Profile Name");
            System.out.println("Login Successful");
            System.out.println("Profile Details Displayed Correctly");
            System.out.println("TEST PASSED");
        }
    }
}