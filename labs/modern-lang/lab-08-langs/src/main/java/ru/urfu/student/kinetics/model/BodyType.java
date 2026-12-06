package ru.urfu.student.kinetics.model;

public enum BodyType {

    MATERIAL_POINT("Материальная точка", "E = m*v^2/2"),
    ROTATING_DISK("Вращающийся диск", "E = I*ω^2/2");

    private final String title;
    private final String formula;

    BodyType(String title, String formula) {
        this.title = title;
        this.formula = formula;
    }

    public String getTitle() {
        return title;
    }

    public String getFormula() {
        return formula;
    }
}
