package lab05langs.kinetics;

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
        return getMass() * radius * radius * angularVelocity * angularVelocity / 4.0;
    }

    @Override
    public String getDescription() {
        return "Вращающийся диск, R=" + radius + " м, ω=" + angularVelocity
                + " рад/с, I=m*R^2/2, E=I*ω^2/2";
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
