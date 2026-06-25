package hometask.decorator;

public class SubaruCar implements Car {
    @Override
    public String getCarBrand() {
        return "Subaru";
    }

    @Override
    public String getCarModel() {
        return "wrx sti";
    }

    @Override
    public double getCost() {
        return 200.0;
    }
}
