public class BankAccounts {

    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;

    // Constructor
    public BankAccounts() {
        balance = 0.0;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit of $" + amount + " successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdrawal method
    public void withdrawal(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal of $" + amount + " successful.");
        } else {
            System.out.println("Withdrawal denied.");
        }
    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    public double getBalance() {
        return balance;
    }

    // Account Summary
    public void accountSummary() {
        System.out.println("\n--- Account Summary ---");
        System.out.println("Account Holder: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.println("Balance: $" + balance);
    }

    // MAIN METHOD
    public static void main(String[] args) {
        BankAccounts account = new BankAccounts();

        account.setFirstName("James");
        account.setLastName("Dundee");
        account.setAccountID(123);

        account.deposit(500);
        account.withdrawal(100);

        account.accountSummary();
    }
}

