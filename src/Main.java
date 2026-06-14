//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package ATMMachine;

import java.util.Scanner;

class ATM {

    float Balance;
    int PIN = 5674;

    public void checkpin() {
        System.out.println("Enter Your Pin:");
        Scanner sc = new Scanner(System.in);

        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        } else {
            System.out.println("Enter a valid pin");
        }
    }

    public void menu() {

        System.out.println("\nEnter your choice");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        } else if (opt == 2) {
            withdrawMoney();
        } else if (opt == 3) {
            depositMoney();
        } else if (opt == 4) {
            System.out.println("Thank You!");
            return;
        } else {
            System.out.println("Enter a valid choice");
            menu();
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + Balance);
        menu();
    }

    public void withdrawMoney() {

        System.out.println("Enter Amount to Withdraw:");
        Scanner sc = new Scanner(System.in);

        float amount = sc.nextFloat();

        if (amount > Balance) {
            System.out.println("Insufficient Balance");
        } else {
            Balance = Balance - amount;
            System.out.println("Money Withdraw Successful");
        }

        menu();
    }

    public void depositMoney() {

        System.out.println("Enter the Amount:");
        Scanner sc = new Scanner(System.in);

        float amount = sc.nextFloat();

        Balance = Balance + amount;

        System.out.println("Money Deposited Successfully");

        menu();
    }
}

public class Main {

    public static void main(String[] args) {

        ATM obj = new ATM();
        obj.checkpin();

    }
}