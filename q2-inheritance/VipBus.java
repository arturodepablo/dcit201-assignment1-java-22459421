// Name: Paul Arthur | ID: 22459421 | Question 2
public class VipBus extends IntercityBus {
  private boolean hasWifi;

  public VipBus(String registrationNumber, String make, int capacity, double baseFare,
      String destination, boolean hasWifi) {
    super(registrationNumber, make, capacity, baseFare, destination);
    this.hasWifi = hasWifi;
  }

  @Override
  public double calculateFare(double distanceKm) {
    double vipSurcharge = hasWifi ? 15.0 : 5.0;
    return super.calculateFare(distanceKm) + vipSurcharge;
  }
}