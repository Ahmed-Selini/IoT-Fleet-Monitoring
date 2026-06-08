package iot.comparator;

import iot.model.VehicleData;
import java.util.Comparator;

public class VehicleFuelComparator implements Comparator<VehicleData> {
    @Override
    public int compare(VehicleData v1, VehicleData v2) {
        return Double.compare(v1.getFuelLevel(), v2.getFuelLevel());
    }
}
