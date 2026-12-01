package com.pluralsight.ui;

import com.pluralsight.data.Order;
import com.pluralsight.model.*;
import java.util.Scanner;

public class UserInterface {

    static Scanner scanner = new Scanner(System.in);
    static boolean aBoolean = false;
    static Order order = new Order();

    public static void runMainMenu(){
        int input;

        do {
            System.out.print("""
                    
                    Welcome to the Deli
                    
                    how may I help you today?
                    
                     1). To make an order
                     0). To end program
                    """);
            input = promptToIntRange("please enter your response here ->: ", new int[]{-1, 4});

            if (input == 1) {
                runOrderItemMenu();
            }

        } while (input != 0);
    }

    private static void displayFoodMenu() {}

    private static void runOrderItemMenu() {
        do {
            aBoolean = false;
            String input = inputToCorrectInput("""
                            
                            what would you like to order?
                            
                            1) sandwich
                            2) drink
                            3) chips
                            4) checkout
                            0) return to main menu
                            
                            answer here ->:""" + " ", new String[]{"1", "2", "3", "4", "0"});
            switch (input) {
                case "1" -> runCustomSandwichOrder();
                case "2" -> runDrinkOrder();
                case "3" -> runChipOrder();
                case "4" -> runCheckOut();
            }
        } while (aBoolean);

    }

    private static void runCheckOut() {}

    private static void runDrinkOrder() {
        String input = "";
        String[] correctInputs;
        boolean simpleInput;
        String[] actionList = {"size", "flavor", "loop"};
        Drink drink = new Drink();
        for (int a = 0; a < actionList.length; a++) {
            String action = actionList[a];
            switch (action) {
                case "size" -> {
                    String output = inputToCorrectInput("""
                            what size drink would you like?
                            1). small
                            2). medium
                            3). large
                            0). cancel
                            """, new String[]{"1","2","3","0"});

                    switch (output) {
                    case "1" -> drink.setSize(1);
                    case "2" -> drink.setSize(2);
                    case "3" -> drink.setSize(3);
                    }
                }
                case "flavor" -> {
                    String output = inputToCorrectInput("""
                            what flavor of drink would you like?
                            1). cola
                            2). tea
                            3). water
                            0). cancel
                            """, new String[]{"1","2","3","0"});

                    switch (output) {
                        case "1" -> drink.setFlavor("cola");
                        case "2" -> drink.setFlavor("tea");
                        case "3" -> drink.setFlavor("water");
                        case "0" -> a -= 2;
                    }
                }
                case "loop" -> {
                    String output = inputToCorrectInput("""
                            would you like another drink?
                            1). yes
                            2). no
                            """, new String[]{"1","2"});

                    switch (output) {
                        case "1" -> {
                            a = 0;
                            order.addToMenuItems(drink);
                            drink = new Drink();
                        }
                        case "2" -> {}
                    }

                }
            }
        }
    }
    private static void runChipOrder() {
        String input = "";
        String[] correctInputs;
        boolean simpleInput;
        String[] actionList = {"size", "flavor", "loop"};
        Drink drink = new Drink();
        for (int a = 0; a < actionList.length; a++) {
            String action = actionList[a];
            switch (action) {
                case "size" -> {
                    String output = inputToCorrectInput("""
                            what size bag of chips would you like?
                            1). small
                            2). medium
                            3). large
                            0). cancel
                            """, new String[]{"1","2","3","0"});

                    switch (output) {
                        case "1" -> {}
                        case "2" -> {}
                        case "3" -> {}
                    }
                }
                case "flavor" -> {
                    String output = inputToCorrectInput("""
                            what flavor of chip would you like?
                            1). lays
                            2). Cheetos
                            3). Doritos
                            0). cancel
                            """, new String[]{"1","2","3","0"});

                    switch (output) {
                        case "1" -> {}
                        case "2" -> {}
                        case "3" -> {}
                    }
                }
                case "loop" -> {
                    String output = inputToCorrectInput("""
                            would you like another bag of chips?
                            1). yes
                            2). no
                            """, new String[]{"1","2"});

                    switch (output) {
                        case "1" -> {}
                        case "2" -> {}
                    }

                }
            }
        }
    }
    private static void runCustomSandwichOrder() {
        String input = "";
        String[] correctInputs;
        boolean simpleInput;
        String[] actionList = {"size", "bread", "filling"};

        for (int i = 0; i < actionList.length; i++) {
            Sandwich sandWich = new Sandwich();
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
                    correctInputs = new String[]{"1", "2", "3", "4", "5", "0"};
                    input = inputToCorrectInput("""
                            
                            what kind of bread do you want for sandwich?
                            
                            1. for white bread
                            2. wheat bread
                            3. rye bread
                            4. wrap bread
                            5. to go back to the previous
                            0. return to main menu
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "1" -> bread.setInclusionsName("white");
                        case "2" -> bread.setInclusionsName("wheat");
                        case "3" -> bread.setInclusionsName("rye");
                        case "4" -> bread.setInclusionsName("wrap");
                        case "5" -> i -= 2;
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
                                if (input.equals("7") || input.equals("0")) {if (input.equals("7")) i -= 2;}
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
                                        
                                        what kind of cheese do you want?
                                        
                                        1 - American
                                        2 - provolone
                                        3 - cheddar
                                        4 - Swiss
                                        5 - to go back to the previous line
                                        0 - return to the main menu
                                        
                                        answer here ->:""" + " ", new int[]{-1, 6}));

                                count = getCount(count);
                                if (input.equals("5") || input.equals("0")) {if (input.equals("5")) i -= 2;}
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
                    }
                }
            }
        }

        simpleInput = inputToCorrectBoolean("""
                
                Would you like anything else with that order?
                
                enter command here -> (Y/N):"""+" ",new String[]{"y"});
        if (simpleInput) {

            aBoolean = true;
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
                    how many extra slices would you like?
                    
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
