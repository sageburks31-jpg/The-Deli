package com.pluralsight.ui;

import com.pluralsight.model.*;
import java.util.Scanner;

public class UserInterface {

    static Scanner scanner = new Scanner(System.in);

    public static void runMainMenu(){
        int input;

        do {
            System.out.print("""
                    
                    Welcome to the Deli
                    
                    how may I help you today?
                     1. To See menu
                     2. To make an order
                     3. To make a custom order
                    |
                     0. To end program
                    """);
            input = promptToIntRange("please enter your response here ->: ", new int[]{-1, 4});

            switch (input) {
                case 1 -> displayFoodMenu();
                case 2 -> runNewOrder();
                case 3 -> runCustomOrder();
            }

        } while (input != 0);
    }

    private static void displayFoodMenu() {}

    private static void runNewOrder() {}

    private static void runCustomOrder() {
        String input = "";
        String[] correctInputs;
        boolean simpleInput;
        String[] actionList = {"size", "bread", "filling"};

        for (int i = 0; i < actionList.length; i++) {
            SandWich sandWich = new SandWich();
            Bread bread;
            bread = new Bread();

            if (input.equals("0")) {break;}

            switch(actionList[i]) {

                case "size" -> {
                    correctInputs = new String[]{"s", "r", "l", "0"};
                    input = inputToCorrectInput("""
                            
                            what size do you want your sandwich?
                            
                            S small 4
                            R Regular 8
                            L large 12
                            0 return to main menu
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "s" -> sandWich.setSize(4);
                        case "r" -> sandWich.setSize(8);
                        case "l" -> sandWich.setSize(12);
                    }
                }

                case "bread" -> {
                    correctInputs = new String[]{"we", "wt", "wt", "re", "wp", "0"};
                    input = inputToCorrectInput("""
                            
                            what kind of bread do you want for sandwich?
                            
                            WE. for white bread
                            WT. wheat bread
                            RE. rye bread
                            WP. wrap bread
                            RR. to go back to the previous
                            0. return to main menu
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "we" -> bread.setInclusionsName("white");
                        case "wt" -> bread.setInclusionsName("wheat");
                        case "re" -> bread.setInclusionsName("rye");
                        case "wp" -> bread.setInclusionsName("wrap");
                        case "rr" -> i -= 1;
                    }

                    correctInputs = new String[]{"y", "n", "0"};
                    input = inputToCorrectInput("""
                            
                            would you like your bread to be toasted?
                            
                            Y. yes
                            N. no
                            0 return to main menu
                            
                            answer here ->:""" + " ", correctInputs);
                    if (input.equals("y")) {
                        sandWich.getBread().setToasted(true);
                    }
                }

                case "filling" -> {
                    for (int j = 0; j < 2; j++) {
                        correctInputs = new String[]{"m", "c", "s", "0"};
                        input = inputToCorrectInput("""
                                what would you like in your sandwich?
                                M. Meat
                                C. Cheese
                                S. skip
                                r. to go to the previous line
                                0. return to main menu
                                
                                answer here ->:""" + " ", correctInputs);

                        int count = 1;
                        switch (input) {
                            case "m" -> {
                                input = String.valueOf(promptToIntRange("""
                                        what kind of meat would you like?
                                        1 - steak
                                        2 - ham
                                        3 - salami
                                        4 - roast beef
                                        5 - chicken
                                        6 - bacon
                                        7 - to go back to the previous line
                                        0 return to main menu
                                        
                                        answer here ->:""" + " ", new int[]{-1, 8}));

                                count = getCount(count);
                                Meat meat;
                                if (input.equals("7") || input.equals("0")) {if (input.equals("7")) i -= 1;}
                                else {
                                    meat = new Meat(switch (Integer.parseInt(input)) {
                                        case 1 -> "steak";
                                        case 2 -> "ham";
                                        case 3 -> "salami";
                                        case 4 -> "roast beef";
                                        case 5 -> "chicken";
                                        case 6 -> "bacon";
                                        default -> "";
                                    }, count);
                                    sandWich.addToFillings(meat);
                                }
                            }
                            case "c" -> {
                                input = String.valueOf(promptToIntRange("""
                                        1 - American
                                        2 - provolone
                                        3 - cheddar
                                        4 - Swiss
                                        5 - to go back to the previous line
                                        0 - return to the main menu
                                        
                                        answer here ->:""" + " ", new int[]{-1, 6}));

                                count = getCount(count);
                                if (input.equals("5") || input.equals("0")) {if (input.equals("5")) i -= 1;}
                                else {
                                    Cheese cheese = new Cheese(switch (Integer.parseInt(input)) {
                                        case 1 -> "American";
                                        case 2 -> "provolone";
                                        case 3 -> "cheddar";
                                        case 4 -> "Swiss";
                                        default -> "";
                                    }, count);
                                    sandWich.addToFillings(cheese);
                                }
                            }
                        }
                        if (j == 1) {
                            correctInputs = new String[]{"y"};
                            simpleInput = inputToCorrectBoolean("""
                                    would you like something else with that?
                                    Y - yes
                                    N - no
                                    0 return to main menu
                                    
                                    answer here ->:""" + " ", correctInputs);
                            if (simpleInput) {
                                j -= 1;
                            }
                        }
                    }
                }
            }
        }
    }

    private static int getCount(int count) {
        String[] correctInputs = new String[] {"y"};
        boolean simpleInput = inputToCorrectBoolean("""
                would you like extra slices?
                Y - yes
                N - no
                0 return to main menu
                
                answer here ->:"""+" ",correctInputs);

        if (simpleInput) {
            count += promptToInt("""
                    how much extra meat would you like?
                    
                    answer amount(number) here ->:"""+" ");
        }
        return count;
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
    private static boolean inputToCorrectBoolean(String prompt, String[] correctAnswers) {
        boolean isCorrect = false;
        String input;

        System.out.print(prompt);
        input = scanner.nextLine().toLowerCase().trim();

        for (String correctAnswer : correctAnswers) {
            if (input.equals(correctAnswer)) {
                isCorrect = true;
                break;
            }
        }

        return isCorrect;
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
    private static int promptToIntRange(String prompt,int[] range) {
        int output;
        do {
            System.out.print(prompt);
            String input = scanner.nextLine().toLowerCase().trim();
            try {
                output = Integer.parseInt(input);
                if (output > range[0] && output < range[range.length-1]) break;
                else System.out.println("invalid command");
            }
            catch (NumberFormatException e) {System.out.println("invalid command");}
        } while (true);
        return output;
    }

}
