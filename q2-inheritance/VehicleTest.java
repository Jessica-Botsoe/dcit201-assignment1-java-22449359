public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-8821-23", 10.0, true),
            new IntercityBus("GT-9001-25", 45, 25.0, "STC"),
            new VipBus("GR-5555-25", 30, 35.0, "VIP Jeoun", true)
        };

        double km = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails() + " | 20 km Fare: GHS " + String.format("%.2f", v.calculateFare(km)));
        }
    }
}
