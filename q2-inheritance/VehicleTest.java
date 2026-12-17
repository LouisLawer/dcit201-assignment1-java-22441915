// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 2: Inheritance (Transport Fares)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-0001-24", 10, 5.00),
            new Trotro("GR-1234-24", 15, 2.00, "Circle - Madina"),
            new Taxi("GW-5678-23", 10.00, true),
            new Taxi("GW-5679-23", 10.00, false),
            new IntercityBus("AS-4321-22", 60, 20.00, "OA Travel"),
            new VipBus("AS-8765-25", 40, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        System.out.println("Fares for a " + km + " km trip");
        System.out.println("--------------------------------");
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("   Fare: GHS %.2f%n", v.calculateFare(km));
        }
    }
}
