/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle to Madina"),
            new Taxi("GR-5678-24", 8.0, true),
            new IntercityBus("GR-9876-24", 45, 15.0, "STC"),
            new VipBus("GR-1111-25", 30, 25.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                vehicle.calculateFare(20)
            );

            System.out.println("----------------------------");
        }
    }
}