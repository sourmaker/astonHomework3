package hometask.builder;

import lombok.Getter;

@Getter
public class Sausage {
    private final SausageType sausageType;
    private final String name;
    private final int pork;
    private final int beef;
    private final int water;
    private final HeatTreatment heatTreatment;
    private final HeatTreatmentType heatTreatmentType;

    public Sausage(SausageType sausageType, String name, int pork, int beef, int water, HeatTreatment heatTreatment, HeatTreatmentType heatTreatmentType) {
        this.sausageType = sausageType;
        this.name = name;
        this.pork = pork;
        this.beef = beef;
        this.water = water;
        this.heatTreatment = heatTreatment;
        this.heatTreatmentType = heatTreatmentType;
    }

}
