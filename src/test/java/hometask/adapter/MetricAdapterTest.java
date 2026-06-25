package hometask.adapter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MetricAdapterTest {

    private MetricAdapter metricAdapter;

    @BeforeEach
    public void setUp() {
        ImperialSystem imperialSystem = new ImperialSystem();
        metricAdapter = new MetricAdapter(imperialSystem);
    }

    @Test
    @DisplayName("100 inch = 2.53 meter")
    void when100InchThenResult2comma54() {
        double expected = 2.54;
        double result = metricAdapter.getMeasuring(100);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("-100 = 0 meter")
    void whenNegativeInchNumberThenResultZero() {
        int expected = 0;
        double result = metricAdapter.getMeasuring(-100);
        assertEquals(expected, result);
    }

}