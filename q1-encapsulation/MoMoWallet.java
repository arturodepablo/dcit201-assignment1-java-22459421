// Name: Paul Arthur  ID: 22459421  Question 1
public class MoMoWallet {
  private final String walletId;
  private final String ownerName;
  private final String phoneNumber;
  private double balance;
  private String pin;
  private double dailyLimit;
  private double withdrawnToday;

  public MoMoWallet(String walletId, String ownerName, String phoneNumber, String pin, double dailyLimit) {
    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
      throw new IllegalArgumentException("Invalid Ghana phone number");
    }
    if (pin == null || !pin.matches("\\d{4}")) {
      throw new IllegalArgumentException("PIN must be 4 digits");
    }
    this.walletId = walletId;
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.dailyLimit = Math.max(0, dailyLimit);
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
  }

  public String getWalletId() {
    return walletId;
  }

  public String getOwnerName() {
    return ownerName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public double getBalance() {
    return balance;
  }

  public double getDailyLimit() {
    return dailyLimit;
  }

  public double getWithdrawnToday() {
    return withdrawnToday;
  }

  public boolean deposit(double amount) {
    if (amount <= 0) {
      return false;
    }
    balance += amount;
    return true;
  }

  public boolean withdraw(double amount, String enteredPin) {
    if (!verifyPin(enteredPin) || amount <= 0) {
      return false;
    }
    if (amount > balance || withdrawnToday + amount > dailyLimit) {
      return false;
    }
    balance -= amount;
    withdrawnToday += amount;
    return true;
  }

  public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
    if (recipient == null || recipient == this) {
      return false;
    }
    if (!withdraw(amount, enteredPin)) {
      return false;
    }
    recipient.deposit(amount);
    return true;
  }

  public boolean changePin(String oldPin, String newPin) {
    if (!verifyPin(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
      return false;
    }
    this.pin = newPin;
    return true;
  }

  public void resetDailyLimit() {
    this.withdrawnToday = 0.0;
  }

  private boolean verifyPin(String enteredPin) {
    return enteredPin != null && enteredPin.equals(this.pin);
  }

  @Override
  public String toString() {
    return String.format(
        "Wallet[%s | %s | %s | Balance: GHS %.2f | Used Today: GHS %.2f / %.2f]",
        walletId, ownerName, phoneNumber, balance, withdrawnToday, dailyLimit);
  }
}