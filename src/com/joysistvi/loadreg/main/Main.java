/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.loadreg.main;

/**
 *
 * @author Audit
 */

    
    // dial code
    /* Main Menu
        Balance
        Text Only
        Call Onlny
        Call N Text
        Go Surf
    */
import java.util.Scanner;
public class Main {

    
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        validateUssdCode();
        
        while(true){
            validateUssdCode();
            
        }
    }
    
    public static void validateUssdCode(){
        System.out.println("Dial *143# to access Sun Services");
        System.out.println("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();
        
        if (ussdCode.isEmpty() || !ussdCode.equals("*143#")){
            System.out.println("Invalid USSD Code. Exiting...");
            System.exit(0);
            
        }
        mainMenu();
        
    }
        

        public static void mainMenu() {

    System.out.println("      [1] Unli Text");
    System.out.println("      [2] Unli Call");
    System.out.println("      [3] Unli Call N Text");
    System.out.println("      [4] Check Balance");
    System.out.println("      [5] Exit");
    System.out.print("Enter Choice: ");

    int mainMenuChoice = scanner.nextInt();
    scanner.nextLine();

    switch(mainMenuChoice){

        case 1:
            unliTextPromo();
            break;

        case 2:
            unliCallPromo();
            break;

        case 3:
            unliCallNTextPromo();
            break;

        case 4:
            checkBalances();
            break;

        case 5:
            System.out.println("Thank you for using Sun Services.");
            System.exit(0);

        default:
            System.out.println("Invalid Choice!");
    }
}
        
    public static void unliTextPromo(){
            System.out.println("**Enjoy Unli Text **");
            System.out.println("   [1] 1 Day for P10");
            System.out.println("   [2] 3 Day for P30");
            System.out.println("   [3] 5 Day for P50");
            System.out.println("   [4] Back");     
            int unliTextPromoChoice = scanner.nextInt();
            
            switch(unliTextPromoChoice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
            
        }
        
        
    
    public static void unliCallPromo(){
    System.out.println("**Enjoy Unli Call Promo **");
    }

    public static void unliCallNTextPromo(){
    System.out.println("**Enjoy Unli Call N Text Promo **");
    }

    public static void subscriptionConfirmation(){

    }

    public static void checkBalances(){

    }

}
