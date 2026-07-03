public class BankAccount {
  private double balance;

  public BankAccount(double balance) {
    this.balance = balance;
  }

  // This method declares that it throws the custom exception
  public void withdraw(double amount) throws InsufficientFundsException {
    if (balance < amount) {
      throw new InsufficientFundsException("Insufficient balance! " +
          "Available: " + balance + ", Requested: " + amount);
    }
    balance -= amount;
    System.out.println("Withdrawal successful. New balance: " + balance);
  }

  public double getBalance() {
    return balance;
  }

  public static void main(String[] args) {
    BankAccount account = new BankAccount(1000);

    try {
      account.withdraw(500);
      account.withdraw(600);
    } catch (InsufficientFundsException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }
}