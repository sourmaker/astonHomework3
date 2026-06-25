package hometask.builder;

public interface Builder {
    void setSausageType(SausageType sausageType);

    void setHeatTreatmentType(HeatTreatmentType heatTreatmentType);

    void setSausageName(String name);

    void setPorkMeat(int porkMeat);

    void setBeefMeat(int beefMeat);

    void setWater(int litersOfWater);

    void setHeatTreatment(HeatTreatment heatTreatment);
}
