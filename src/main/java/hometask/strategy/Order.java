package hometask.strategy;

public class Order {
    public void processOrder(OrderTypeStrategy strategy) {
        strategy.orderType();
    }
}
