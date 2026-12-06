package lab06langs.report;

import lab06langs.kinetics.Body;
import lab06langs.kinetics.BodyType;

public record EnergySnapshot(String name, BodyType type, double energy) implements Comparable<EnergySnapshot> {

    public EnergySnapshot {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название тела не может быть пустым");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип тела не может быть пустым");
        }
        if (energy < 0) {
            throw new IllegalArgumentException("Энергия не может быть отрицательной");
        }
    }

    public static EnergySnapshot of(Body body) {
        if (body == null) {
            throw new IllegalArgumentException("Тело не может быть пустым");
        }
        return new EnergySnapshot(body.getName(), body.getType(), body.kineticEnergy());
    }

    @Override
    public int compareTo(EnergySnapshot other) {
        int byEnergy = Double.compare(energy, other.energy);
        if (byEnergy != 0) {
            return byEnergy;
        }
        int byName = name.compareTo(other.name);
        if (byName != 0) {
            return byName;
        }
        return type.compareTo(other.type);
    }
}
