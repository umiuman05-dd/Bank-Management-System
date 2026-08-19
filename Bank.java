
class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public void accountCreate(int userId, String userName, long accountNumber, String accountType, double balance) {
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank name : " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User ID : " + userId);
        System.out.println("User Name : " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account number : " + accountNumber);
        System.out.println("Account type : " + accountType);
        System.out.println("Current Balance : " + balance);
    }

    String createAccountSummary() {
        String accountSummary = "Bank name : " + bankName + "\n"
                + "User name : " + userName + "\n"
                + "Account number : " + accountNumber + "\n"
                + "Account type : " + accountType + "\n"
                + "Balance : " + balance;
        return accountSummary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        if (balance >= minimumBalance) {
            return true;
        }
        return false;
    }

    boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    boolean withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    double checkBalance() {
        return balance;
    }
}
