// Name: Paul Arthur  ID: 22459421  Question 3
public class Payment {
  private String referenceId;

  public Payment(String referenceId) {
    this.referenceId = referenceId;
  }

  public String getReferenceId() {
    return referenceId;
  }

  // Compile-time overloading
  public double processPayment(double amount) {
    return processPayment(amount, "GHS");
  }

  // Runtime polymorphism target
  public double processPayment(double amount, String currency) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Amount must be positive");
    }
    return amount;
  }

  public String getMethodName() {
    return "Generic Payment";
  }
}