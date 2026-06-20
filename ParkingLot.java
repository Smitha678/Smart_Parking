import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileWriter;
import java.io.IOException;

public class ParkingLot {

    private ArrayList<ParkingSlot> slots;
    private HashMap<String, ParkingSlot> vehicleMap;

    private double totalRevenue = 0;

    public ParkingLot() {

        slots = new ArrayList<>();
        vehicleMap = new HashMap<>();

        // Bike Slots
        for (int i = 1; i <= 4; i++) {

            slots.add(
                    new ParkingSlot(i, "Bike"));
        }

        // Car Slots
        for (int i = 5; i <= 8; i++) {

            slots.add(
                    new ParkingSlot(i, "Car"));
        }

        // Truck Slots
        for (int i = 9; i <= 10; i++) {

            slots.add(
                    new ParkingSlot(i, "Truck"));
        }
    }

    // Park Vehicle
    public void parkVehicle(Vehicle vehicle) {

        for (ParkingSlot slot : slots) {

            if (slot.isAvailable() &&
                    slot.getSlotType().equals(
                            vehicle.getVehicleType())) {

                slot.parkVehicle(vehicle);

                vehicleMap.put(
                        vehicle.getVehicleNumber(),
                        slot);

                System.out.println(
                        "Vehicle Parked Successfully!");

                System.out.println(
                        "Allocated Slot: " +
                                slot.getSlotNumber());

                System.out.println(
                        "Slot Type: " +
                                slot.getSlotType());

                return;
            }
        }

        System.out.println(
                "No Available Slot for " +
                        vehicle.getVehicleType());
    }

    // Remove Vehicle
    public void removeVehicle(String vehicleNumber) {

        if (vehicleMap.containsKey(vehicleNumber)) {

            ParkingSlot slot = vehicleMap.get(vehicleNumber);

            Vehicle vehicle = slot.getVehicle();

            long exitTime = System.currentTimeMillis();

            long durationMillis = exitTime - vehicle.getEntryTime();

            double hours = Math.ceil(
                    durationMillis /
                            (1000.0 * 60 * 60));

            double amount = Payment.calculateFee(
                    vehicle.getVehicleType(),
                    hours);

            totalRevenue += amount;

            generateReceipt(
                    vehicle,
                    hours,
                    amount);

            saveHistory(
                    vehicle,
                    hours,
                    amount);

            slot.removeVehicle();

            vehicleMap.remove(vehicleNumber);

            System.out.println(
                    "Vehicle Removed Successfully!");
        }

        else {

            System.out.println(
                    "Vehicle Not Found.");
        }
    }

    // Available Slots
    public void displayAvailableSlots() {

        System.out.println(
                "\n===== AVAILABLE SLOTS =====");

        for (ParkingSlot slot : slots) {

            if (slot.isAvailable()) {

                System.out.println(
                        "Slot Number: " +
                                slot.getSlotNumber() +
                                " | Type: " +
                                slot.getSlotType());
            }
        }
    }

    // Occupied Slots
    public void displayOccupiedSlots() {

        System.out.println(
                "\n===== OCCUPIED SLOTS =====");

        for (ParkingSlot slot : slots) {

            if (!slot.isAvailable()) {

                System.out.println(
                        "Slot Number: " +
                                slot.getSlotNumber() +
                                " | Slot Type: " +
                                slot.getSlotType() +
                                " | Vehicle: " +
                                slot.getVehicle()
                                        .getVehicleNumber());
            }
        }
    }

    // Search Vehicle
    public void searchVehicle(
            String vehicleNumber) {

        if (vehicleMap.containsKey(
                vehicleNumber)) {

            ParkingSlot slot = vehicleMap.get(vehicleNumber);

            System.out.println(
                    "Vehicle Found!");

            System.out.println(
                    "Slot Number: " +
                            slot.getSlotNumber());

            System.out.println(
                    "Slot Type: " +
                            slot.getSlotType());
        }

        else {

            System.out.println(
                    "Vehicle Not Found.");
        }
    }

    // Revenue
    public void displayRevenue() {

        System.out.println(
                "Total Revenue: Rs." +
                        totalRevenue);
    }

    // Receipt
    public void generateReceipt(
            Vehicle vehicle,
            double hours,
            double amount) {

        System.out.println(
                "\n===== RECEIPT =====");

        System.out.println(
                "Vehicle Number: " +
                        vehicle.getVehicleNumber());

        System.out.println(
                "Vehicle Type: " +
                        vehicle.getVehicleType());

        System.out.println(
                "Parking Hours: " +
                        hours);

        System.out.println(
                "Total Amount: Rs." +
                        amount);

        System.out.println(
                "===================\n");
    }

    // Save History
    public void saveHistory(
            Vehicle vehicle,
            double hours,
            double amount) {

        try {

            FileWriter writer = new FileWriter(
                    "parking_history.txt",
                    true);

            writer.write(
                    "Vehicle Number: " +
                            vehicle.getVehicleNumber() +
                            " | Type: " +
                            vehicle.getVehicleType() +
                            " | Hours: " +
                            hours +
                            " | Amount: ₹" +
                            amount + "\n");

            writer.close();
        }

        catch (IOException e) {

            System.out.println(
                    "Error Saving History.");
        }
    }
}