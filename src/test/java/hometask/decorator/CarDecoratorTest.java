package hometask.decorator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class CarDecoratorTest {
    Car mockCar;
    Car subaruCar;

    @BeforeEach
    void setUp() {
        mockCar = Mockito.mock(Car.class);
    }

    @Test
    @DisplayName("Make super subaru and plus 1000 to cost")
    void engineDecorator_ShouldAddEngineToModelAndCost() {
        when(mockCar.getCarModel()).thenReturn("subaru");
        when(mockCar.getCost()).thenReturn(100.0);

        subaruCar = new EngineDecorator(mockCar);
        assertEquals(" Super subaru", subaruCar.getCarModel());
        assertEquals(1100.0, subaruCar.getCost(), 0.001);
    }

    @Test
    @DisplayName("Make subaru in true color")
    void colorDecorator_ShouldAddColorToModelAndCost() {
        when(mockCar.getCarModel()).thenReturn("True color for subaru -- ");
        when(mockCar.getCost()).thenReturn(100.0);

        subaruCar = new ColorDecorator(mockCar);
        assertEquals("True color for subaru -- " +
                " [Body color:blue & Disk color:gold]", subaruCar.getCarModel());
        assertEquals(800.0, subaruCar.getCost(), 0.001);
    }
}