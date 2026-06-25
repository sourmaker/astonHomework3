package hometask.builder;

public class HeatTreatment {
    public int boilTime;
    public int smokedTime;

    public HeatTreatment(int boilTime, int smokedTime) {
        this.boilTime = boilTime;
        this.smokedTime = smokedTime;
    }

    @Override
    public String toString() {
        return "HeatTreatment{" +
                " boilTime=" + boilTime +
                ", smokedTime=" + smokedTime +
                '}';
    }
}
