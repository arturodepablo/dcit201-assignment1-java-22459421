// Name: Paul Arthur  ID: 22459421  Question 4
public class GhanaWaterService extends ServiceProvider {
  private static final double RATE_PER_CUBIC_METER = 4.20;
  private static final double SEWER_LEVY = 5.0;

  public GhanaWaterService(String customerAccount, double cubicMeters) {
    super("Ghana Water", customerAccount, cubicMeters);
  }

  @Override
  public double calculateBill() {
    return (getUnitsConsumed() * RATE_PER_CUBIC_METER) + SEWER_LEVY;
  }

  @Override
  public String generateReceipt(double amountPaid) {
    double bill = calculateBill();
    return String.format("%s | Bill: GHS %.2f | Paid: GHS %.2f | Balance: GHS %.2f",
        formatHeader(), bill, amountPaid, bill - amountPaid);
  }
}