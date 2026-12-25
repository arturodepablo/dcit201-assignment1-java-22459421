// Name: Paul Arthur  ID: 22459421  Question 3
public class MobileMoneyPayment extends Payment {
  private String network;
  private String phoneNumber;

  public MobileMoneyPayment(String referenceId, String network, String phoneNumber) {
    super(referenceId);
    this.network = network;
    this.phoneNumber = phoneNumber;
  }

  @Override
  public double processPayment(double amount, String currency) {
    super.processPayment(amount, currency);
    double fee = amount * 0.01;
    return amount + fee;
  }

  @Override
  public String getMethodName() {
    return "MoMo (" + network + " - " + phoneNumber + ")";
  }
}