// Name: Klinsman Bill Ameyibor Ayim
// Student ID: 22442789
// Question 1

public class MoMoWallet {
  private String ownerName;
  private final String phoneNumber;
  private String pin;

  private double balance;
  private double withdrawnToday;

  private int transactionCount;
  public static final double DAILY_LIMIT = 5000.00;

  public MoMoWallet(String
    ownerName, String
    phoneNumber, String pin
  ){ 
  if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
    throw new IllegalArgumentException("Invalid phone number");
  }
  if (pin == null || !pin.matches("\\d{4}")) {
    throw new IllegalArgumentException("Invalid Pin");
  }
  this.ownerName = ownerName;
  this.phoneNumber = phoneNumber;
  this.pin = pin;
  this.balance = 0;
}
public boolean deposit(double amount) {
    if (amount <= 0) {
        return false;    
    }
    balance += amount;
    transactionCount++;
    return true;
}
public boolean withdraw(double amount, String pin) {
    if (pin == null || !this.pin.equals(pin)){
        return false;    
    }
    if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
        return false;    
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    return true;
  }
   public boolean transfer(MoMoWallet to, double amount, String pin) {
    if (to == null || to == this || this.phoneNumber.equals(to.phoneNumber)) {
        return false;
    }
    if (!this.withdraw(amount, pin)) {
      return false;
    }
    if (!to.deposit(amount)) {
      this.balance += amount;
      this.withdrawnToday -= amount;
      this.transactionCount--;
      return false;
    }
    return true;
  }
  public boolean changePin(String oldPin, String newPin) {
    if (oldPin == null || !this.pin.equals(oldPin)) {
      return false;
    }
    if (newPin == null || !newPin.matches("\\d{4}")) {
      return false;
    }
    this.pin = newPin;
    return true;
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
  public int getTransactionCount() {
    return transactionCount;
  }
  public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
  }
  @Override
  public String toString() {
    return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
  }
}

  





