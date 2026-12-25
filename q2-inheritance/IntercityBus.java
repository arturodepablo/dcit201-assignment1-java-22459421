// Name: Paul Arthur | ID: 22459421 | Question 2
public class IntercityBus extends Vehicle {
    private String destination;

    public IntercityBus(String registrationNumber, String make, int capacity, double baseFare, String destination) {
        super(registrationNumber, make, capacity, baseFare);
        this.destination = destination;
    }

    public String getDestination() {
        return destination;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return getBaseFare() + (distanceKm * 0.6);
    }
}