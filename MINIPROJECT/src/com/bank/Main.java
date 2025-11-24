package com.bank;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        BankOperation bank = new BankOperation();

        int choice;

        do {
            System.out.println("\nwelcom to the MiniBank!!");
            System.out.println("0. Exit");
            System.out.println("1. Create Account");
            System.out.println("2. Show Account Details");
            System.out.println("3. Update Balance");
            System.out.println("4. Delete Account");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 0:
                    System.out.println("Exiting...");
                    break;

                case 1:
                    bank.createAccount();
                    break;

                case 2:
                    bank.showAccountDetails();
                    break;

                case 3:
                     bank.update();
                    break;

                case 4:
                    bank.deleteAccount();
                    break;

                default:
                    System.out.println("Invalid Option!");
            }

        } while (choice != 0);

    }
}
