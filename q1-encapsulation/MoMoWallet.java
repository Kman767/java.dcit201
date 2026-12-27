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
}

  





