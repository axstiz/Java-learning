package ru.urfu.student.kinetics.service;

import ru.urfu.student.kinetics.exception.DuplicateBodyException;
import ru.urfu.student.kinetics.model.Body;
import ru.urfu.student.kinetics.model.MaterialPoint;
import ru.urfu.student.kinetics.model.RotatingDisk;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BodyRepository {

    private final Path file;
    private final List<Body> bodies;

    public BodyRepository(Path file) throws IOException {
        this.file = file;
        this.bodies = BodyCsvStorage.read(file);
        if (bodies.isEmpty()) {
            bodies.addAll(defaultBodies());
            save();
        }
    }

    public List<Body> getAll() {
        return List.copyOf(bodies);
    }

    public void add(Body body) throws IOException {
        for (Body existing : bodies) {
            if (existing.getName().equals(body.getName())) {
                throw new DuplicateBodyException("Тело с именем '" + body.getName() + "' уже есть в коллекции");
            }
        }
        bodies.add(body);
        try {
            save();
        } catch (IOException e) {
            bodies.remove(bodies.size() - 1);
            throw e;
        }
    }

    private void save() throws IOException {
        BodyCsvStorage.write(file, bodies);
    }

    private static List<Body> defaultBodies() {
        return List.of(
                new MaterialPoint("Точка 1", 2.0, 3.0),
                new MaterialPoint("Точка 2", 0.5, 10.0),
                new RotatingDisk("Диск 1", 4.0, 0.2, 5.0),
                new RotatingDisk("Диск 2", 2.0, 0.5, 8.0)
        );
    }
}
