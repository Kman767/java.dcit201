public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-4567-23", 10.00, true),
            new IntercityBus("AS-8910-22", 45, 30.00, "STC"),
            new VipBus("GT-1122-24", 35, 50.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        System.out.println("=== TRANSPORT FARES FOR A " + tripKm + " KM TRIP ===");

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", tripKm, v.calculateFare(tripKm));
        }
    }
}

