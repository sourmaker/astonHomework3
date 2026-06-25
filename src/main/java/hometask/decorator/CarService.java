package hometask.decorator;

public class CarService {
    public static void carServiceStart() {
        Car car = new SubaruCar();
        System.out.println(car.getCarBrand() + car.getCarModel() + " = " + car.getCost());

        car = new EngineDecorator(car);
        car = new ColorDecorator(car);
        System.out.println(car.getCarBrand() + car.getCarModel() + " = " + car.getCost());
    }
}
