// Name: Paul Arthur  ID: 22459421  Question 4
public class ECGPowerService extends ServiceProvider {
  private static final double RATE_PER_KWH = 1.85;
  private static final double SERVICE_CHARGE = 12.0;

  public ECGPowerService(String customerAccount, double kwhConsumed) {
    super("ECG Electricity", customerAccount, kwhConsumed);
  }

  @Override
  public double calculateBill() {
    return (getUnitsConsumed() * RATE_PER_KWH) + SERVICE_CHARGE;
  }

  @Override
  public String generateReceipt(double amountPaid) {
    double bill = calculateBill();
    return String.format("%s | Bill: GHS %.2f | Paid: GHS %.2f | Balance: GHS %.2f",
        formatHeader(), bill, amountPaid, bill - amountPaid);
  }
}