package iot.comparator;

import iot.model.VehicleData;
import java.util.Comparator;

public class VehicleIdComparator implements Comparator<VehicleData> {
    @Override
    public int compare(VehicleData v1, VehicleData v2) {
        return v1.getVehicleId().compareTo(v2.getVehicleId());
    }
}
