// Name: Paul Arthur  ID: 22459421  Question 3
public class CashPayment extends Payment {
  public CashPayment(String referenceId) {
    super(referenceId);
  }

  @Override
  public double processPayment(double amount, String currency) {
    return super.processPayment(amount, currency);
  }

  @Override
  public String getMethodName() {
    return "Cash";
  }
}