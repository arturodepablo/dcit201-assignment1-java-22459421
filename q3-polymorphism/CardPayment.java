// Name: Paul Arthur  ID: 22459421  Question 3
public class CardPayment extends Payment {
  private String last4Digits;

  public CardPayment(String referenceId, String last4Digits) {
    super(referenceId);
    this.last4Digits = last4Digits;
  }

  @Override
  public double processPayment(double amount, String currency) {
    super.processPayment(amount, currency);
    double fee = (amount * 0.025) + 1.0;
    return amount + fee;
  }

  @Override
  public String getMethodName() {
    return "Card (****" + last4Digits + ")";
  }
}