public class Payment {

    public static double calculateFee(
            String vehicleType,
            double hours) {

        double rate = 0;

        switch (vehicleType) {

            case "Bike":
                rate = 20;
                break;

            case "Car":
                rate = 50;
                break;

            case "Truck":
                rate = 100;
                break;
        }

        return rate * hours;
    }
}