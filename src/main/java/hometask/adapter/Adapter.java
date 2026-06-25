package hometask.adapter;

import java.util.Scanner;

public class Adapter {
    public static void adapterStart() {
        ImperialSystem imperialSystem = new ImperialSystem();
        MetricAdapter metricAdapter = new MetricAdapter(imperialSystem);

        System.out.println("---Inch to meter converter---");
        System.out.print("Enter inch: ");
        Scanner scanner = new Scanner(System.in);
        System.out.printf("%.3f" + " meter", metricAdapter.getMeasuring(scanner.nextDouble()));
    }
}
