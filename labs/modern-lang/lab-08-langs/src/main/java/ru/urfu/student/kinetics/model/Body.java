package ru.urfu.student.kinetics.model;

import java.util.Objects;

public abstract class Body implements Comparable<Body> {

    private final String name;
    private final double mass;

    public Body(String name, double mass) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название тела не может быть пустым");
        }
        if (mass <= 0) {
            throw new IllegalArgumentException("Масса должна быть положительной");
        }
        this.name = name;
        this.mass = mass;
    }

    public abstract double kineticEnergy();

    public abstract String getDescription();

    public abstract BodyType getType();

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    @Override
    public int compareTo(Body other) {
        int byEnergy = Double.compare(kineticEnergy(), other.kineticEnergy());
        if (byEnergy != 0) {
            return byEnergy;
        }
        int byName = name.compareTo(other.name);
        if (byName != 0) {
            return byName;
        }
        return getClass().getName().compareTo(other.getClass().getName());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', mass=" + mass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Body body = (Body) o;
        return Double.compare(mass, body.mass) == 0 && name.equals(body.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, mass);
    }
}
