package ru.urfu.student.kinetics.model;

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
