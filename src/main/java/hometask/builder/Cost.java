package hometask.builder;

public class Cost {
    private final SausageType sausageType;
    private final String name;
    private final int pork;
    private final int beef;
    private final int water;
    private final HeatTreatment heatTreatment;
    private final HeatTreatmentType heatTreatmentType;

    public Cost(SausageType sausageType, String name, int pork, int beef, int water
            , HeatTreatment heatTreatment, HeatTreatmentType heatTreatmentType) {
        this.sausageType = sausageType;
        this.name = name;
        this.pork = pork;
        this.beef = beef;
        this.water = water;
        this.heatTreatment = heatTreatment;
        this.heatTreatmentType = heatTreatmentType;

    }

    public String printCost() {
        return "Type of sausage - " + sausageType + "\n" +
                "Name of sausage - " + name + "\n" +
                "Count of pork - " + pork + "\n" +
                "Count of beef - " + beef + "\n" +
                "Count of water - " + water + "\n" +
                "Heat treatment - " + heatTreatment + "\n" +
                "Heat treatment type - " + heatTreatmentType + "\n";
    }
}
