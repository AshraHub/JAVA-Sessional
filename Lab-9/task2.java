class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;

    public void setAccountHolderName(String name) {
        accountHolderName = name;
    }

    public void setAccountNumber(String number) {
        accountNumber = number;
    }

    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Error: Balance cannot be negative.");
        }
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

public class task2 {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();

        account1.setAccountHolderName("Ashrarul");
        account1.setAccountNumber("E253029");
        account1.setBalance(2500.75);

        System.out.println("Account Holder Name: " + account1.getAccountHolderName());
        System.out.println("Account Number      : " + account1.getAccountNumber());
        System.out.println("Account Balance     : $" + account1.getBalance());
    }
}