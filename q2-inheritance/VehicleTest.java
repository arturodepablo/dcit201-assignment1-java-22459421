// Name: Paul Arthur | ID: 22459421 | Question 2
public class VehicleTest {
  public static void main(String[] args) {
    Vehicle[] fleet = {
        new Trotro("GR-1024-22", "Toyota HiAce", 15, 5.0, "Circle - Madina"),
        new Taxi("GW-4410-21", "Hyundai Elantra", 4, 15.0, 4.5),
        new IntercityBus("GT-8821-23", "Yutong", 45, 40.0, "Kumasi"),
        new VipBus("GE-9001-24", "Mercedes Coach", 36, 65.0, "Takoradi", true)
    };

    double sampleDistance = 20.0;
    for (Vehicle v : fleet) {
      System.out.printf("%s | Reg: %s | Fare (%.0f km): GHS %.2f%n",
          v, v.getRegistrationNumber(), sampleDistance, v.calculateFare(sampleDistance));
    }
  }
}