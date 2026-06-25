package hometask.builder;

public class SausageBuilder implements Builder {
    private SausageType sausageType;
    private HeatTreatment heatTreatment;
    private HeatTreatmentType heatTreatmentType;
    private String name;
    private int porkMeat;
    private int beefMeat;
    private int litresOfWater;

    @Override
    public void setHeatTreatmentType(HeatTreatmentType heatTreatmentType) {
        this.heatTreatmentType = heatTreatmentType;
    }

    @Override
    public void setHeatTreatment(HeatTreatment heatTreatment) {
        this.heatTreatment = heatTreatment;
    }

    @Override
    public void setSausageType(SausageType sausageType) {
        this.sausageType = sausageType;
    }

    @Override
    public void setSausageName(String name) {
        this.name = name;
    }

    @Override
    public void setPorkMeat(int porkMeat) {
        this.porkMeat = porkMeat;
    }

    @Override
    public void setBeefMeat(int beefMeat) {
        this.beefMeat = beefMeat;
    }

    @Override
    public void setWater(int litersOfWater) {
        this.litresOfWater = litersOfWater;
    }


    public Sausage getResult() {
        return new Sausage(sausageType, name, porkMeat, beefMeat, litresOfWater, heatTreatment, heatTreatmentType);
    }


}
