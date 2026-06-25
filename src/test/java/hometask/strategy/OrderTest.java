package hometask.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    OrderTypeStrategy strategy;

    @Test
    void whenTakeAwayStrategyThenTakeAway() {
        strategy = new TakeAwayOrder();
        String expected = strategy.orderType();
        assertEquals("Take away order", expected);
    }

}