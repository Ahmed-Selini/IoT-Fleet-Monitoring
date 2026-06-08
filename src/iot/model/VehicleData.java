package iot.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class VehicleData {
    private final String vehicleId;
    private final LocalDateTime timestamp;
    private final double speed;
    private final double fuelLevel;
    private final double temperature;

    public VehicleData(String vehicleId, LocalDateTime timestamp, double speed, double fuelLevel, double temperature) {
        this.vehicleId = vehicleId;
        this.timestamp = timestamp;
        this.speed = speed;
        this.fuelLevel = fuelLevel;
        this.temperature = temperature;
    }

    public String getVehicleId() { return vehicleId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public double getSpeed() { return speed; }
    public double getFuelLevel() { return fuelLevel; }
    public double getTemperature() { return temperature; }

    @Override
    public String toString() {
        return "VehicleData{" +
                "vehicleId='" + vehicleId + '\'' +
                ", timestamp=" + timestamp +
                ", speed=" + speed +
                " km/h, fuel=" + fuelLevel +
                "%, temp=" + temperature + "°C}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        VehicleData that = (VehicleData) o;
        return Objects.equals(vehicleId, that.vehicleId) &&
                Objects.equals(timestamp, that.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleId, timestamp);
    }
}
