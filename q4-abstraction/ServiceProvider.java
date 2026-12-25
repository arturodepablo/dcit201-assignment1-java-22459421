// Name: Paul Arthur | ID: 22459421 | Question 4
public abstract class ServiceProvider implements Payable {
  private String providerName;
  private String customerAccount;
  private double unitsConsumed;

  public ServiceProvider(String providerName, String customerAccount, double unitsConsumed) {
    this.providerName = providerName;
    this.customerAccount = customerAccount;
    this.unitsConsumed = Math.max(0.0, unitsConsumed);
  }

  public String getProviderName() {
    return providerName;
  }

  public String getCustomerAccount() {
    return customerAccount;
  }

  public double getUnitsConsumed() {
    return unitsConsumed;
  }

  protected String formatHeader() {
    return providerName + " | Account: " + customerAccount + " | Units: " + unitsConsumed;
  }
}