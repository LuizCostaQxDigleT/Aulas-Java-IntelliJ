package application;

import entities.Bank;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Bank bank;

        System.out.print("Enter account number: ");
        int account = sc.nextInt();
        System.out.print("Enter account holder: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Is there an initial deposit (y/n)? ");
        char response = sc.next().charAt(0);
        if (response == 'y') {
            System.out.print("Enter initial deposit value: $");
            double initialDeposit = sc.nextDouble();
            bank = new Bank(holder, account, initialDeposit);
        } else {
            bank = new Bank(holder, account);
        }

        System.out.println();
        System.out.println("Account data: ");
        System.out.println(bank);

        System.out.println();
        System.out.print("Enter a deposit value: $ ");
        double depositeValue = sc.nextDouble();
        bank.deposit(depositeValue);
        System.out.print("Updated account data: ");
        System.out.println(bank);

        System.out.println();
        System.out.print("Enter Withdraw value: $ ");
        double withdrawValue = sc.nextDouble();
        bank.withdraw(withdrawValue);
        System.out.println("Updated account data:");
        System.out.println(bank);

        sc.close();
    }
}
