package hometask.builder;

public class MakeWork {
    public static void toMakeWorkSausage() {
        Worker worker = new Worker();

        SausageBuilder sausageBuilder = new SausageBuilder();
        worker.sausageSmoked(sausageBuilder);

        SausageCostBuilder costBuilder = new SausageCostBuilder();

        worker.sausageSmoked(costBuilder);
        Cost cost = costBuilder.getResult();
        System.out.println(cost.printCost());
    }
}
