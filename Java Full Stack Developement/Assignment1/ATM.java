import java.util.*;
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 0;

        while (true) {
            System.out.print("1. Check Balance\r\n" + 
                            "2. Deposit Money\r\n" + 
                            "3. Withdraw Money\r\n" + 
                            "4. Exit\r\n" + 
                            "");

            System.out.print("Select from the above: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Account Balance: " + balance + "Rs.");
                    break;
                case 2:
                    System.out.print("Enter amount you want to deposite: ");
                    int deposit = sc.nextInt();
                    balance += deposit;
                    System.out.println("Amount is deposited successfully. Accoutnt Balance: " + balance + "Rs.");
                    break;
                case 3:
                    System.out.print("Enter amount you want to withdraw: ");
                    int withdraw = sc.nextInt();
                    if (withdraw > balance) {
                        System.out.println("You can withdraw only" + balance + "Rs.");
                    } else {
                        balance -= withdraw;
                        System.out.println("Amount is debited successfully. Remaning Balance: " + balance);
                    }
                    break;
                case 4: 
                    System.out.println("Thank you for using ATM.");
                    sc.close();
                    break;
                default: 
                    System.out.println("Select from the menun above.");
                    break;
                }  
        }
    }
}
