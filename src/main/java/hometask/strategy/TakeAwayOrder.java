package hometask.strategy;


public class TakeAwayOrder implements OrderTypeStrategy {

    @Override
    public String orderType() {
        return "Take away order";
    }
}
