package hometask.strategy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DeliveryOrder implements OrderTypeStrategy {
    private final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    @Override
    public String orderType() {
        System.out.println("You choice delivery");
        try {
            System.out.print(" Enter your street: ");
            String street = READER.readLine();
            System.out.print(" Enter your house number ");
            try {
                int houseNumber = Integer.parseInt(READER.readLine());
            } catch (NumberFormatException e) {
                System.out.println("This is incorrect number");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Thank you for order";
    }

}
