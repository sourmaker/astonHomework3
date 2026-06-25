package hometask.decorator;

public class EngineDecorator extends CarDecorator {

    public EngineDecorator(Car car) {
        super(car);
    }

    @Override
    public String getCarBrand() {
        return "Ultra " + car.getCarBrand();
    }

    @Override
    public String getCarModel() {
        return " Super " + super.getCarModel();
    }

    @Override
    public double getCost() {
        return car.getCost() + 1000.0;
    }
}
