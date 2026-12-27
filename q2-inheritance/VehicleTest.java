// Name: Sogbe Christopher | ID: 22468561 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina-Circle"),
            new Taxi("GT-2222-23", 10.0, true),
            new IntercityBus("AS-3333-22", 45, 50.0, "STC"),
            new VipBus("GE-4444-24", 30, 50.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + v.calculateFare(20));
        }
    }
}