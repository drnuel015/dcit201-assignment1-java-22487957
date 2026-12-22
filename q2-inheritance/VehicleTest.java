// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 2: Inheritance (VehicleTest)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Legon - Circle"),
            new Taxi("GW-4410-25", 5.0, true),
            new IntercityBus("GT-8821-24", 45, 20.0, "STC"),
            new VipBus("VR-9001-25", 30, 35.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20.0));
        }
    }
}