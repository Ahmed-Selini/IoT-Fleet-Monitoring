package iot.service;

import iot.model.VehicleData;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class VehicleService {

    public List<VehicleData> filterFast(List<VehicleData> list, double speedThreshold) {
        return list.stream()
                .filter(v -> v.getSpeed() > speedThreshold)
                .toList();
    }

    public double averageSpeed(List<VehicleData> list) {
        return list.stream()
                .mapToDouble(VehicleData::getSpeed)
                .average()
                .orElse(0);
    }

    public Map<String, Double> averageSpeedByVehicle(List<VehicleData> list) {
        return list.stream()
                .collect(Collectors.groupingBy(VehicleData::getVehicleId,
                        Collectors.averagingDouble(VehicleData::getSpeed)));
    }

    public Map<String, List<VehicleData>> groupByVehicle(List<VehicleData> list) {
        return list.stream()
                .collect(Collectors.groupingBy(VehicleData::getVehicleId));
    }

    public Map<String, Map<LocalDate, List<VehicleData>>> groupByVehicleAndDay(List<VehicleData> list) {
        return list.stream()
                .collect(Collectors.groupingBy(
                        VehicleData::getVehicleId,
                        Collectors.groupingBy(v -> v.getTimestamp().toLocalDate())
                ));
    }

    public Optional<VehicleData> lowestFuelReading(List<VehicleData> list) {
        return list.stream().min(Comparator.comparingDouble(VehicleData::getFuelLevel));
    }

    public Map<String, VehicleData> latestReadingPerVehicle(List<VehicleData> list) {
        return list.stream()
                .collect(Collectors.groupingBy(VehicleData::getVehicleId,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(VehicleData::getTimestamp)),
                                Optional::get
                        )));
    }

    public List<String> vehiclesWithLowFuel(List<VehicleData> list, double threshold) {
        Map<String, VehicleData> latest = latestReadingPerVehicle(list);
        return latest.entrySet().stream()
                .filter(e -> e.getValue().getFuelLevel() < threshold)
                .map(Map.Entry::getKey)
                .toList();
    }
}
