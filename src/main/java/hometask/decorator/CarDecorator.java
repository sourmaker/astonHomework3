package hometask.decorator;


public class CarDecorator implements Car {
    protected Car car;

    public CarDecorator(Car car) {
        this.car = car;
    }

    @Override
    public String getCarBrand() {
        return car.getCarBrand();
    }

    @Override
    public String getCarModel() {
        return car.getCarModel();
    }

    @Override
    public double getCost() {
        return car.getCost();
    }
}
