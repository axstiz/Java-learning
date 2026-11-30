package lab04langs;

public class TemperatureSensor {

    private final String name;
    private final String location;
    private double currentTemperature;
    private final double minTemperature;
    private final double maxTemperature;

    public TemperatureSensor(String name, String location, double currentTemperature,
                             double minTemperature, double maxTemperature) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название датчика не может быть пустым");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Помещение не может быть пустым");
        }
        if (minTemperature > maxTemperature) {
            throw new IllegalArgumentException("Некорректный диапазон температур");
        }
        if (currentTemperature < minTemperature || currentTemperature > maxTemperature) {
            throw new IllegalArgumentException("Температура вне диапазона");
        }
        this.name = name;
        this.location = location;
        this.currentTemperature = currentTemperature;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }

    public void updateReading(double newTemperature) {
        if (newTemperature < minTemperature || newTemperature > maxTemperature) {
            throw new IllegalArgumentException("Температура вне диапазона");
        }
        currentTemperature = newTemperature;
    }

    public String getDescription() {
        return String.format("Датчик '%s' (%s): %.1f °C, диапазон [%.1f; %.1f] °C",
                name, location, currentTemperature, minTemperature, maxTemperature);
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }
}
