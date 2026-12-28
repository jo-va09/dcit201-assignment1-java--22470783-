public class VehicleTest {

    public static void main(String[] args) {

        // Create an array of Vehicle objects
        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.00,
                       "Madina - Accra"),

            new Taxi("GT-5678-24", 10.00, true),

            new IntercityBus("AS-2345-25", 50, 20.00,
                             "STC"),

            new VipBus("BA-9876-25", 30, 40.00,
                       "VIP Jeoun", true)
        };

        // Display details and fare for each vehicle
        for (Vehicle v : vehicles) {

            System.out.println(v.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                v.calculateFare(20)
            );

            System.out.println("--------------------------------");
        }
    }
}
