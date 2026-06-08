package iot.csv;

import iot.model.VehicleData;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class VehicleCsvLoader {

    public static List<VehicleData> loadFromFile(String filePath) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
            List<VehicleData> tmp = lines
                    .skip(1)
                    .map(VehicleCsvLoader::parseLine)
                    .toList();
            return new ArrayList<>(tmp);
        }
    }

    public static List<VehicleData> loadFromResource(String resourcePath) {
        InputStream is = VehicleCsvLoader.class.getResourceAsStream(resourcePath);
        if (is == null) throw new IllegalArgumentException("Resource not found: " + resourcePath);

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            List<VehicleData> tmp = br.lines()
                    .skip(1)
                    .map(VehicleCsvLoader::parseLine)
                    .toList();
            return new ArrayList<>(tmp);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static VehicleData parseLine(String line) {
        String[] p = line.split(",");
        String id = p[0].trim();
        LocalDateTime ts = LocalDateTime.parse(p[1].trim());
        double speed = Double.parseDouble(p[2].trim());
        double fuel = Double.parseDouble(p[3].trim());
        double temp = Double.parseDouble(p[4].trim());
        return new VehicleData(id, ts, speed, fuel, temp);
    }
}
