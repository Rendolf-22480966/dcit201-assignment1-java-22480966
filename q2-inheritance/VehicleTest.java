// Name: Agyemang Rendolf | Student ID: 22480966 | Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 20, 100.00),
            new Trotro("GR-2000-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GR-3000-24", 50.00, true),
            new IntercityBus("GR-4000-24", 45, 150.00, "Coastal Express"),
            new VipBus("GR-5000-24", 30, 200.00, "VIP Transit", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n", vehicle.calculateFare(20));
        }
    }
}