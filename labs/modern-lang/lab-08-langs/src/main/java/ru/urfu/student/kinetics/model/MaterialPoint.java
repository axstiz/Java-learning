package ru.urfu.student.kinetics.model;

import java.util.Objects;

public class MaterialPoint extends Body {

    private final double speed;

    public MaterialPoint(String name, double mass, double speed) {
        super(name, mass);
        if (speed < 0) {
            throw new IllegalArgumentException("Скорость не может быть отрицательной");
        }
        this.speed = speed;
    }

    @Override
    public double kineticEnergy() {
        return getMass() * speed * speed / 2.0;
    }

    @Override
    public String getDescription() {
        return getType().getTitle() + ", v=" + speed + " м/с, " + getType().getFormula();
    }

    @Override
    public BodyType getType() {
        return BodyType.MATERIAL_POINT;
    }

    public double getSpeed() {
        return speed;
    }

    @Override
    public String toString() {
        return super.toString() + ", speed=" + speed + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        MaterialPoint that = (MaterialPoint) o;
        return Double.compare(speed, that.speed) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), speed);
    }
}
