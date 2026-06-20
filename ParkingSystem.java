import java.util.Scanner;

public class ParkingSystem {

    private ParkingLot parkingLot;

    public ParkingSystem() {

        parkingLot = new ParkingLot();
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println(
                    "\n===== SMART PARKING SYSTEM =====");

            System.out.println(
                    "1. Park Vehicle");

            System.out.println(
                    "2. Remove Vehicle");

            System.out.println(
                    "3. View Available Slots");

            System.out.println(
                    "4. Search Vehicle");

            System.out.println(
                    "5. Display Occupied Slots");

            System.out.println(
                    "6. Display Revenue");

            System.out.println(
                    "7. Exit");

            System.out.print(
                    "Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println(
                            "\n1. Bike");

                    System.out.println(
                            "2. Car");

                    System.out.println(
                            "3. Truck");

                    System.out.print(
                            "Select Vehicle Type: ");

                    int type = sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Vehicle Number: ");

                    String number = sc.nextLine();

                    Vehicle vehicle = null;

                    if (type == 1) {

                        vehicle = new Bike(number);
                    }

                    else if (type == 2) {

                        vehicle = new Car(number);
                    }

                    else if (type == 3) {

                        vehicle = new Truck(number);
                    }

                    else {

                        System.out.println(
                                "Invalid Vehicle Type!");

                        break;
                    }

                    parkingLot.parkVehicle(
                            vehicle);

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print(
                            "Enter Vehicle Number: ");

                    String removeNumber = sc.nextLine();

                    parkingLot.removeVehicle(
                            removeNumber);

                    break;

                case 3:

                    parkingLot
                            .displayAvailableSlots();

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print(
                            "Enter Vehicle Number: ");

                    String searchNumber = sc.nextLine();

                    parkingLot.searchVehicle(
                            searchNumber);

                    break;

                case 5:

                    parkingLot
                            .displayOccupiedSlots();

                    break;

                case 6:

                    parkingLot
                            .displayRevenue();

                    break;

                case 7:

                    System.out.println(
                            "Thank You!");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}