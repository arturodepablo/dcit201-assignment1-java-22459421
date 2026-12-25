// Name: Paul Arthur | ID: 22459421 | Question 2
public class Trotro extends Vehicle {
  private String route;

  public Trotro(String registrationNumber, String make, int capacity, double baseFare, String route) {
    super(registrationNumber, make, capacity, baseFare);
    this.route = route;
  }

  public String getRoute() {
    return route;
  }

  @Override
  public double calculateFare(double distanceKm) {
    return getBaseFare() + (distanceKm * 0.8);
  }

  @Override
  public String toString() {
    return super.toString() + " | Route: " + route;
  }
}