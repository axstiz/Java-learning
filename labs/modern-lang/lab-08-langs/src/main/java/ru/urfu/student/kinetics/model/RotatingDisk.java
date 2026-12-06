package ru.urfu.student.kinetics.model;

import java.util.Objects;

public class RotatingDisk extends Body {

    private final double radius;
    private final double angularVelocity;

    public RotatingDisk(String name, double mass, double radius, double angularVelocity) {
        super(name, mass);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
        if (angularVelocity < 0) {
            throw new IllegalArgumentException("Угловая скорость не может быть отрицательной");
        }
        this.radius = radius;
        this.angularVelocity = angularVelocity;
    }

    @Override
    public double kineticEnergy() {
        return getMass() * Math.pow(radius * angularVelocity, 2) / 4.0;
    }

    @Override
    public String getDescription() {
        return getType().getTitle() + ", R=" + radius + " м, ω=" + angularVelocity
                + " рад/с, " + getType().getFormula();
    }

    @Override
    public BodyType getType() {
        return BodyType.ROTATING_DISK;
    }

    public double getRadius() {
        return radius;
    }

    public double getAngularVelocity() {
        return angularVelocity;
    }

    @Override
    public String toString() {
        return super.toString() + ", radius=" + radius + ", angularVelocity=" + angularVelocity + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        RotatingDisk that = (RotatingDisk) o;
        return Double.compare(radius, that.radius) == 0
                && Double.compare(angularVelocity, that.angularVelocity) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius, angularVelocity);
    }
}
