/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.loadreg.main;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Starting load balance
    static double loadBalance = 100.00;

    // Active promo
    static String activePromo = "None";
    static int activeDays = 0;

    public static void main(String[] args) {

        validateUssdCode();

        while (true) {
            mainMenu();
        }

    }

    // Validate *143#
    public static void validateUssdCode() {

        System.out.println("=================================");
        System.out.println("       SUN LOAD SERVICES");
        System.out.println("=================================");
        System.out.print("Dial USSD Code (*143#): ");

        String ussd = scanner.nextLine();

        if (!ussd.equals("*143#")) {
            System.out.println("Invalid USSD Code.");
            System.exit(0);
        }

        System.out.println("Connected Successfully!\n");

    }

    // Main Menu
    public static void mainMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("[1] Unli Text");
        System.out.println("[2] Unli Call");
        System.out.println("[3] Unli Call & Text");
        System.out.println("[4] Check Balance");
        System.out.println("[5] Exit");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                unliTextPromo();
                break;

            case 2:
                unliCallPromo();
                break;

            case 3:
                unliCallTextPromo();
                break;

            case 4:
                checkBalance();
                break;

            case 5:
                System.out.println("Thank you for using Sun Services.");
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");

        }

    }

    // ==========================
    // UNLI TEXT
    // ==========================
    public static void unliTextPromo() {

        System.out.println("\n--- UNLI TEXT ---");
        System.out.println("[1] 1 Day  - P10");
        System.out.println("[2] 3 Days - P30");
        System.out.println("[3] 5 Days - P50");
        System.out.println("[4] Back");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                subscriptionConfirmation("Unli Text", 1, 10);
                break;

            case 2:
                subscriptionConfirmation("Unli Text", 3, 30);
                break;

            case 3:
                subscriptionConfirmation("Unli Text", 5, 50);
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid Choice!");
        }

    }

    // ==========================
    // UNLI CALL
    // ==========================
    public static void unliCallPromo() {

        System.out.println("\n--- UNLI CALL ---");
        System.out.println("[1] 1 Day  - P20");
        System.out.println("[2] 3 Days - P60");
        System.out.println("[3] 5 Days - P100");
        System.out.println("[4] Back");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                subscriptionConfirmation("Unli Call", 1, 20);
                break;

            case 2:
                subscriptionConfirmation("Unli Call", 3, 60);
                break;

            case 3:
                subscriptionConfirmation("Unli Call", 5, 100);
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid Choice!");
        }

    }

    // ==========================
    // UNLI CALL & TEXT
    // ==========================
    public static void unliCallTextPromo() {

        System.out.println("\n--- UNLI CALL & TEXT ---");
        System.out.println("[1] 1 Day  - P30");
        System.out.println("[2] 3 Days - P80");
        System.out.println("[3] 5 Days - P120");
        System.out.println("[4] Back");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                subscriptionConfirmation("Unli Call & Text", 1, 30);
                break;

            case 2:
                subscriptionConfirmation("Unli Call & Text", 3, 80);
                break;

            case 3:
                subscriptionConfirmation("Unli Call & Text", 5, 120);
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid Choice!");
        }

    }

    // ==========================
    // CONFIRM SUBSCRIPTION
    // ==========================
    public static void subscriptionConfirmation(String promo, int days, double price) {

        System.out.println("\n==============================");
        System.out.println("Promo     : " + promo);
        System.out.println("Validity  : " + days + " Day(s)");
        System.out.println("Price     : P" + price);
        System.out.println("==============================");

        System.out.println("[1] Subscribe");
        System.out.println("[2] Back");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:

                if (loadBalance >= price) {

                    loadBalance -= price;

                    activePromo = promo;
                    activeDays = days;

                    System.out.println("\nRegistration Successful!");
                    System.out.println("Remaining Balance: P" + loadBalance);

                } else {

                    System.out.println("\nRegistration Failed!");
                    System.out.println("Insufficient Balance!");

                }

                break;

            case 2:
                return;

            default:
                System.out.println("Invalid Choice!");

        }

    }

    // ==========================
    // CHECK BALANCE
    // ==========================
    public static void checkBalance() {

        System.out.println("\n========== BALANCE ==========");
        System.out.printf("Load Balance : P%.2f%n", loadBalance);

        if (activePromo.equals("None")) {

            System.out.println("Active Promo : None");

        } else {

            System.out.println("Active Promo : " + activePromo);
            System.out.println("Validity     : " + activeDays + " Day(s)");

        }

        System.out.println("=============================");

    }

}