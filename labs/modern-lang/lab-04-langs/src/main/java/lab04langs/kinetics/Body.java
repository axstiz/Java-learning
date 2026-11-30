package lab04langs.kinetics;

import java.util.Objects;

public abstract class Body {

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

    public double getMass() {
        return mass;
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
