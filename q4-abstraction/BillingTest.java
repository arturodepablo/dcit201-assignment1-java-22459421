// Name: Paul Arthur  ID: 22459421  Question 4
public class BillingTest {
  public static void main(String[] args) {
    Payable[] bills = {
        new ECGPowerService("ECG-22459421", 120.0),
        new GhanaWaterService("GW-22459421", 18.5)
    };

    for (Payable item : bills) {
      double total = item.calculateBill();
      System.out.println(item.generateReceipt(total));
    }
  }
}