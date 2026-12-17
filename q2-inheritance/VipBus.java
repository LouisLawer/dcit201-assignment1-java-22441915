// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {

    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
