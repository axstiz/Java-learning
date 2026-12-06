package ru.urfu.student.kinetics.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.student.kinetics.model.Body;
import ru.urfu.student.kinetics.model.BodyType;
import ru.urfu.student.kinetics.model.MaterialPoint;
import ru.urfu.student.kinetics.model.RotatingDisk;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

final class BodyCsvStorage {

    private static final String[] HEADERS =
            {"type", "name", "mass", "speed", "radius", "angularVelocity"};

    private BodyCsvStorage() {
    }

    static List<Body> read(Path path) throws IOException {
        if (Files.notExists(path) || Files.size(path) == 0) {
            return new ArrayList<>();
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(HEADERS)
                .setSkipHeaderRecord(true)
                .setIgnoreEmptyLines(true)
                .build();

        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);
             CSVParser parser = format.parse(reader)) {
            List<Body> bodies = new ArrayList<>();
            for (CSVRecord record : parser) {
                BodyType type = BodyType.valueOf(record.get("type"));
                String name = record.get("name");
                double mass = Double.parseDouble(record.get("mass"));
                switch (type) {
                    case MATERIAL_POINT -> bodies.add(new MaterialPoint(
                            name, mass, Double.parseDouble(record.get("speed"))));
                    case ROTATING_DISK -> bodies.add(new RotatingDisk(
                            name, mass,
                            Double.parseDouble(record.get("radius")),
                            Double.parseDouble(record.get("angularVelocity"))));
                }
            }
            return bodies;
        }
    }

    static void write(Path path, List<Body> bodies) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(HEADERS)
                .build();

        try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, format)) {
            for (Body body : bodies) {
                if (body instanceof MaterialPoint point) {
                    printer.printRecord(body.getType().name(), body.getName(), body.getMass(),
                            point.getSpeed(), "", "");
                } else if (body instanceof RotatingDisk disk) {
                    printer.printRecord(body.getType().name(), body.getName(), body.getMass(),
                            "", disk.getRadius(), disk.getAngularVelocity());
                }
            }
        }
    }
}
