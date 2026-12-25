// Name: Paul Arthur  ID: 22459421  Question 3
public class PaymentTest {
  public static void main(String[] args) {
    Payment[] payments = {
        new MobileMoneyPayment("TX-101", "MTN", "0240000000"),
        new CardPayment("TX-102", "4821"),
        new CashPayment("TX-103")
    };

    double amount = 250.0;
    for (Payment p : payments) {
      double totalDefault = p.processPayment(amount);
      double totalExplicit = p.processPayment(amount, "GHS");
      System.out.printf("%s [%s] -> Default: %.2f | Explicit: %.2f%n",
          p.getMethodName(), p.getReferenceId(), totalDefault, totalExplicit);
    }
  }
}