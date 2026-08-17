import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Bank b = new Bank();
        
        
        b.bankName = "SBI Bank"; 
        
        
        b.accountCreate(101, "Rahul", 1234567890L, "Savings", 5000.0);
        
    
        b.displayBankDetails();
        
        
        b.displayUserDetails();
        
        
        b.displayAccountDetails();
        
        
        String summary = b.createAccountSummary();
        System.out.println(summary);
        
        
        System.out.print("Enter minimum balance to check: ");
        double minBal = sc.nextDouble();
        
        boolean status = b.hasMinimumBalance(minBal);
        
        if(status){
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }
        
        
        sc.close();
    }
}