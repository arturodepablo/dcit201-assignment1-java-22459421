// Name: Paul Arthur | ID: 22459421 | Question 2
public class Vehicle {
  private final String registrationNumber;
  private String make;
  private int capacity;
  private double baseFare;

  public Vehicle(String registrationNumber, String make, int capacity, double baseFare) {
    this.registrationNumber = registrationNumber;
    this.make = make;
    this.capacity = Math.max(1, capacity);
    this.baseFare = Math.max(0.0, baseFare);
  }

  public final String getRegistrationNumber() {
    return registrationNumber;
  }

  public String getMake() {
    return make;
  }

  public int getCapacity() {
    return capacity;
  }

  public double getBaseFare() {
    return baseFare;
  }

  public double calculateFare(double distanceKm) {
    return baseFare + (distanceKm * 0.5);
  }

  @Override
  public String toString() {
    return String.format("%s [%s | Cap: %d | Base: GHS %.2f]",
        getClass().getSimpleName(), registrationNumber, capacity, baseFare);
  }
}