class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;

    static String bankName = "Dubai Bank";

    BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    static void showBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

public class bank {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("1089", "Ashrarul", 5000);
        BankAccount acc2 = new BankAccount("1092", "Tajri", 8000);

        BankAccount.showBankName();
        System.out.println();

        acc1.displayAccount();
        acc2.displayAccount();
    }
}