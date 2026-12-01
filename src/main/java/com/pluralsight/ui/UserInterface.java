package com.pluralsight.ui;

import com.pluralsight.model.*;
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
                     3. To make a custom order
                    |
                     0. To end program
                    """);
            input = promptToInt("please enter your response here ->: ");

        } while (input != 0);
    }

    private static void displayFoodMenu() {}

    private static void runNewOrder() {}

    private static void runCustomOrder() {
        String input;
        String[] correctInputs = {"s", "r", "l", "0"};
        do {
            SandWich sandWich = new SandWich();
            input = inputToCorrectInput("""
                what size do you want your sandwich?
                S small 4
                R Regular 8
                L large 12
                0 return to main menu
                
                answer here ->:"""+" ", correctInputs);
            switch (input){
                case "s" -> sandWich.setSize(4);
                case "r" -> sandWich.setSize(8);
                case  "l" -> sandWich.setSize(12);
                default -> throw new IllegalStateException("Unexpected value: " + input);
            }


        } while (!input.equals("0"));
    }

    private static String inputToCorrectInput(String prompt, String[] correctAnswers) {
        boolean isCorrect = false;
        String input = "";

        while (!isCorrect) {
            System.out.print(prompt);
            input = scanner.nextLine().toLowerCase().trim();

            for (String correctAnswer : correctAnswers) {
                if (input.equals(correctAnswer)) {
                    isCorrect = true;
                    break;
                }
            }
            if (!isCorrect) {System.out.println("invalid command");}
        }
        return input;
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
