

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4410-23", 10.0, true),
            new IntercityBus("AS-8821-24", 45, 25.0, "STC"),
            new VipBus("GT-9001-25", 38, 30.0, "VIP Jeoun", true)
        };

        double km = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(km));
        }
    }
}