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
        String input;
        String[] correctInputs = {"s", "r", "l", "0"};
        boolean simpleInput;
        do {
            SandWich sandWich = new SandWich();
            input = inputToCorrectInput("""
                what size do you want your sandwich?
                S small 4
                R Regular 8
                L large 12
                0 return to main menu
                
                answer here ->:"""+" ", correctInputs);
            switch (input) {
                case "s" -> sandWich.setSize(4);
                case "r" -> sandWich.setSize(8);
                case "l" -> sandWich.setSize(12);
            }

            correctInputs = new String[] {"we","wt","wt","re","wp","0"};
            input = inputToCorrectInput("""
                what kind of bread do you want for sandwich?
                WE. for white bread
                WT. wheat bread
                RE. rye bread
                WP. wrap bread
                0 return to main menu
                
                answer here ->:"""+" ", correctInputs);
            Bread bread;
            bread = new Bread();
            bread.setInclusionsName(switch (input) {
                case "we" -> "white";
                case "wt" -> "wheat";
                case "re" -> "rye";
                case "wp" -> "wrap";
                default -> input;
            });

            correctInputs = new String[] {"y","n","0"};
            input = inputToCorrectInput("""
                would you like your bread to be toasted?
                Y. yes
                N. no
                0 return to main menu
                
                answer here ->:"""+" ", correctInputs);
            if (input.equals("y")) {
                sandWich.getBread().setToasted(true);
            }

            for (int i = 0; i < 2; i++) {
                correctInputs = new String[] {"m","c","s","0"};
                input = inputToCorrectInput("""
                what would you like in your sandwich?
                M. Meat
                C. Cheese
                S. skip
                0 return to main menu
                
                answer here ->:"""+" ", correctInputs);

                int count = 1;
                switch (input) {
                    case "m" -> {
                        input = String.valueOf(promptToInt("""
                                what kind of meat would you like?
                                1 - steak
                                2 - ham
                                3 - salami
                                4 - roast beef
                                5 - chicken
                                6 - bacon
                                0 return to main menu
                                
                                answer here ->:"""+" "));

                        count = getCount(count);
                        Meat meat = new Meat(switch (Integer.parseInt(input)) {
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
                    case "c" -> {
                        input = String.valueOf(promptToInt("""
                                1 - American
                                2 - provolone
                                3 - cheddar
                                4 - Swiss
                                
                                answer here ->:"""+" "));

                        count = getCount(count);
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

                correctInputs = new String[] {"y"};
                simpleInput = inputToCorrectBoolean("""
                                would you like something else with that?
                                Y - yes
                                N - no
                                0 return to main menu
                                
                                answer here ->:"""+" ",correctInputs);
                if (simpleInput) {i -=1;}
            }


        } while (!input.equals("0"));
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

}
