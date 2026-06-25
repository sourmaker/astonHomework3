package hometask.adapter;


public class MetricAdapter implements MetricSystem {
    private final ImperialSystem imperialSystem;

    public MetricAdapter(ImperialSystem imperialSystem) {
        this.imperialSystem = imperialSystem;
    }

    @Override
    public double getMeasuring(double inch) {
        double meter = imperialSystem.getMeasurement();
        double result = (inch * meter);
        if (result < 0) {
            return 0;
        } else
            return result;
    }
}
