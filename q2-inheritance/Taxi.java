// Name: Paul Arthur | ID: 22459421 | Question 2
public class Taxi extends Vehicle {
  private double perKmRate;

  public Taxi(String registrationNumber, String make, int capacity, double baseFare, double perKmRate) {
    super(registrationNumber, make, capacity, baseFare);
    this.perKmRate = perKmRate;
  }

  @Override
  public double calculateFare(double distanceKm) {
    return getBaseFare() + (distanceKm * perKmRate);
  }
}