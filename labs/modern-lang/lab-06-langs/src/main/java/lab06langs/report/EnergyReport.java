package lab06langs.report;

import lab06langs.kinetics.Body;
import lab06langs.kinetics.BodyType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EnergyReport {

    private EnergyReport() {
    }

    public static List<EnergySnapshot> build(Body[] bodies) {
        List<EnergySnapshot> snapshots = new ArrayList<>();
        for (Body body : bodies) {
            snapshots.add(EnergySnapshot.of(body));
        }
        return snapshots;
    }

    public static void printSorted(List<EnergySnapshot> snapshots) {
        Collections.sort(snapshots);
        for (EnergySnapshot snapshot : snapshots) {
            System.out.println(movement(snapshot.type()) + " | " + snapshot.name()
                    + " | E=" + String.format("%.3f", snapshot.energy()) + " Дж");
        }
    }

    public static String movement(BodyType type) {
        return switch (type) {
            case MATERIAL_POINT -> "Поступательное движение";
            case ROTATING_DISK -> "Вращательное движение";
        };
    }
}
