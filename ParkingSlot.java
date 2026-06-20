public class ParkingSlot {

    private int slotNumber;
    private boolean available;
    private Vehicle vehicle;
    private String slotType;

    public ParkingSlot(int slotNumber, String slotType) {

        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.available = true;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotType() {
        return slotType;
    }

    public void parkVehicle(Vehicle vehicle) {

        this.vehicle = vehicle;
        this.available = false;
    }

    public void removeVehicle() {

        this.vehicle = null;
        this.available = true;
    }
}