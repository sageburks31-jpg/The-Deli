package com.pluralsight.ui;

import java.util.Scanner;

public class UserInterface {

    static Scanner scanner = new Scanner(System.in);

    public static void runMainMenu(){
        int input;

        do {
            System.out.println("""
                    
                    Welcome to the Deli
                    
                    how may I help you today?
                     1. To See menu
                     2. To make an order
                     3. To make an order
                    |
                     0. To end program
                    """);
            input = promptToInt("please enter your response here ->: ");

        } while (input != 0);
    }

    private static int promptToInt(String prompt) {
        int output;
        do {
            System.out.print(prompt);
            String input = scanner.nextLine().toLowerCase().trim();
            try {
                output = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("invalid command");
            }
        } while (true);
        return output;
    }

}
