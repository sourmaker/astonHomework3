package hometask.strategy;

public class AtTheShopOrder implements OrderTypeStrategy {
    @Override
    public String orderType() {
        return "At the shop";
    }
}
