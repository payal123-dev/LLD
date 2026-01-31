package Entity;

import enums.VehicleStatus;
import enums.VehicleType;

public class Vehicle {
    private final int vehicleNo;
    private final int vehicleId;
    private final VehicleType vehicleType;
    private double dailyCost;
    private VehicleStatus vehicleStatus;

    public Vehicle(int vehicleNo, int vehicleId, VehicleType vehicleType) {
        this.vehicleNo = vehicleNo;
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.vehicleStatus = VehicleStatus.AVAILABLE;
    }

    public int getVehicleNo() {
        return vehicleNo;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }
    public void setVehicleStatus(VehicleStatus vehicleStatus) {
        this.vehicleStatus = vehicleStatus;
    }

    public double getDailyCost() {
        return dailyCost;
    }

    public void setDailyCost(double dailyCost) {
        this.dailyCost = dailyCost;
    }
}
