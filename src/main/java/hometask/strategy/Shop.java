package hometask.strategy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Shop {
    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));
    private static OrderTypeStrategy strategy;
    private static final Order order = new Order();

    public static void makeOrder() {
        if (strategy == null) {
            System.out.println("""
                    please, select delivery type:
                    1 - Delivery
                    2 - Takeaway
                    3 - At the shop""");
            try {
                String deliveryMethod = READER.readLine();
                switch (deliveryMethod) {
                    case "1" -> strategy = new DeliveryOrder();
                    case "2" -> strategy = new TakeAwayOrder();
                    case "3" -> strategy = new AtTheShopOrder();
                }
                order.processOrder(strategy);
                System.out.println(strategy.orderType());

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
