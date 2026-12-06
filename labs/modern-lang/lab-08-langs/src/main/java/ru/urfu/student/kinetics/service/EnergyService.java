package ru.urfu.student.kinetics.service;

import ru.urfu.student.kinetics.exception.DuplicateBodyException;
import ru.urfu.student.kinetics.exception.EnergyCalculationException;
import ru.urfu.student.kinetics.model.Body;
import ru.urfu.student.kinetics.model.BodyType;
import ru.urfu.student.kinetics.model.EnergySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class EnergyService {

    private EnergyService() {
    }

    public static double calculateEnergy(Body body) throws EnergyCalculationException {
        double energy = body.kineticEnergy();
        if (!Double.isFinite(energy) || energy < 0) {
            throw new EnergyCalculationException(
                    "Не удалось вычислить кинетическую энергию тела '" + body.getName()
                            + "': результат вне допустимого диапазона");
        }
        return energy;
    }

    public static double totalEnergy(Body[] bodies) throws EnergyCalculationException {
        requireBodies(bodies);
        double total = 0.0;
        for (Body body : bodies) {
            total += calculateEnergy(body);
        }
        return total;
    }

    public static List<EnergySnapshot> buildReport(Body[] bodies) throws EnergyCalculationException {
        requireBodies(bodies);
        checkUniqueNames(bodies);
        List<EnergySnapshot> snapshots = new ArrayList<>();
        for (Body body : bodies) {
            snapshots.add(new EnergySnapshot(body.getName(), body.getType(), calculateEnergy(body)));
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

    private static void requireBodies(Body[] bodies) {
        if (bodies == null) {
            throw new IllegalArgumentException("Массив тел не может быть null");
        }
        if (bodies.length == 0) {
            throw new IllegalStateException("Нет тел для построения отчёта");
        }
    }

    private static void checkUniqueNames(Body[] bodies) {
        Set<String> names = new HashSet<>();
        for (Body body : bodies) {
            if (!names.add(body.getName())) {
                throw new DuplicateBodyException("Тело с именем '" + body.getName() + "' уже есть в отчёте");
            }
        }
    }
}
