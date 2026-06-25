package hometask.builder;

public class Worker {

    public void sausageBoiled(Builder builder) {
        builder.setSausageType(SausageType.BOILED_SAUSAGE);
        builder.setSausageName("students");
        builder.setPorkMeat(100);
        builder.setBeefMeat(30);
        builder.setWater(10);
        builder.setHeatTreatmentType(HeatTreatmentType.BOILED);
        builder.setHeatTreatment(new HeatTreatment(120, 0));
    }

    public void sausageSmoked(Builder builder) {
        builder.setSausageType(SausageType.SMOKED_SAUSAGE);
        builder.setSausageName("very good smoked sausage");
        builder.setPorkMeat(120);
        builder.setBeefMeat(40);
        builder.setWater(20);
        builder.setHeatTreatmentType(HeatTreatmentType.SMOKED);
        builder.setHeatTreatment(new HeatTreatment(100, 60));
    }
}
