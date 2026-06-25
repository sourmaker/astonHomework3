package hometask.decorator;

public class ColorDecorator extends CarDecorator {
    public ColorDecorator(Car car) {
        super(car);
    }

    @Override
    public String getCarBrand() {
        return super.getCarBrand();
    }

    @Override
    public String getCarModel() {
        return super.getCarModel() + " [Body color:blue & Disk color:gold]";
    }

    @Override
    public double getCost() {
        return super.getCost() + 700.0;
    }
}
