package com.pluralsight.ui;

import com.pluralsight.data.*;
import com.pluralsight.model.*;
import java.math.BigDecimal;
import java.util.*;

public class UserInterface {

    static Scanner scanner = new Scanner(System.in);
    static boolean isOrderOpen = true;
    static Order order;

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
            if (input == 1) runOrderItemMenu();
        } while (input != 0);
    }
    private static void runOrderItemMenu() {
        order = new Order();
        do {
            System.out.print(order.toOrderRecite(false));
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
                case "4" -> {
                    if (!order.getMenuItems().isEmpty()) {runCheckOut();}
                    else {
                        System.out.print("empty order found cannot processed\n");
                        stallLine();
                    }
                }
                case "0" -> isOrderOpen = false;
            }
        } while (isOrderOpen);
        isOrderOpen = true;
    }
    private static void runCheckOut() {
        String[] actionTitleList = {"tip request", "confirm", "receipt", "new order"};
        String[] actionList = {
                """

                would you like to leave a tip?
                
                
                answer command
                here ->(Y/N):""" + " ",
                """
                
                would you like to confirm the order
                
                
                answer command
                here ->(Y/N):""",
                """
                
                would you like to see your receipt?
                
                
                answer command
                here ->(Y/N):""" + " ",
                """
                
                would you like to place a new order?
                
                
                answer command
                here ->(Y/N):""" + " ",
                """
                
                would you like to save your previous receipt
                answer command
                
                
                here ->(Y/N):"""+" "
        };

        String command;
        for (int i = 0; i < actionTitleList.length; i++) {
            command = inputToCorrectInput(actionList[i], new String[]{"y", "n"});

            switch (actionTitleList[i]) {
                case "confirm" -> {if (command.equals("n")) {i += 2;}}
                case "receipt" -> {
                    if (command.equals("y")) {System.out.println(order.toOrderRecite(true));}
                    stallLine();
                }
                case "tip request" -> {
                    if (command.equals("y")) {
                        Order.setTip(new BigDecimal(String.valueOf(promptToInt("enter tip amount here ->: "))));
                    }
                }
                case "new order" -> {if (command.equals("n")) {
                    isOrderOpen = false;}}
            }
            if (actionTitleList[i].equals("new order")) {
                break;
            }
        }

        command = inputToCorrectInput(actionList[4], new String[]{"y", "n"});
        if (command.equals("y")) {
            ReceiptWriter.addToReceipts(order.toOrderRecite(true));
            ReceiptWriter.exportReceipt(true);
        }

    }

    private static void stallLine() {
        System.out.print("press ENTER to continue");
        scanner.nextLine();
    }

    private static void runDrinkOrder() {
        String[] actionList = {"size", "flavor", "loop"};
        Drink drink = new Drink();

        for (int a = 0; a < actionList.length; a++) {
            if (a<0) a=0;
            switch (actionList[a]) {
                case "size" -> {
                    String output = inputToCorrectInput("""
                            
                            what size drink would you like?
                            
                            1). small
                            2). medium
                            3). large
                            0). cancel drink and return to main menu
                            
                            answer command here ->:"""+" ", new String[]{"1","2","3","0"});

                    switch (output) {
                    case "1" -> drink.setSize(1);
                    case "2" -> drink.setSize(2);
                    case "3" -> drink.setSize(3);
                    case "0" -> a = actionList.length;
                    }
                }
                case "flavor" -> {
                    String output = inputToCorrectInput("""
                            
                            what flavor of drink would you like?
                            
                            1). cola
                            2). tea
                            3). water
                            0). cancel and go back to previous line
                            
                            answer command here ->:"""+" ", new String[]{"1","2","3","0"});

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
                            
                            
                            answer command
                            here ->:"""+" ", new String[]{"1","2","n","y"});

                    order.addToMenuItems(drink);
                    if (output.equals("1") || output.equals("y")) {
                        a = -1;
                        drink = new Drink();
                    }
                }
            }
        }
    }
    private static void runChipOrder() {
        String[] actionList = {"size", "flavor", "loop"};
        Chips chips = new Chips();

        for (int a = 0; a < actionList.length; a++) {
            switch (actionList[a]) {
                case "size" -> {
                    String output = inputToCorrectInput("""
                            
                            what size bag of chips would you like?
                            
                            1). small
                            2). medium
                            3). large
                            0). cancel chips and return to main menu
                            
                            answer command here ->:"""+" ", new String[]{"1","2","3","0"});
                    switch (output) {
                        case "1" -> chips.setSize("small");
                        case "2" -> chips.setSize("medium");
                        case "3" -> chips.setSize("large");
                        case "0" -> a += actionList.length;
                    }
                }
                case "flavor" -> {
                    String output = inputToCorrectInput("""
                            
                            what flavor of chip would you like?
                            
                            1). lays
                            2). Cheetos
                            3). Doritos
                            0). cancel back to previous line
                            
                            answer command here ->:"""+" ", new String[]{"1","2","3","0"});
                    switch (output) {
                        case "1" -> chips.setType("Lays");
                        case "2" -> chips.setType("Cheetos");
                        case "3" -> chips.setType("Doritos");
                        case "0" -> a -= 2;
                    }
                }
                case "loop" -> {
                    String output = inputToCorrectInput("""
                            
                            would you like another bag of chips?
                            
                            1). yes
                            2). no
                            
                            
                            answer command
                            here ->:"""+" ", new String[]{"1","2","y","n"});
                    order.addToMenuItems(chips);
                    if (output.equals("1") || output.equals("y")) {chips = new Chips(); a = -1;}
                }
            }
        }
    }
    private static void runCustomSandwichOrder() {
        String input;
        String[] correctInputs;

        boolean simpleInput;
        String[] actionList = {"size", "bread", "filling", "sauces", "loop", "new sandwich"};

        Sandwich sandWich = new Sandwich();
        Bread bread;
        bread = new Bread();

        for (int i = 0; i < actionList.length; i++) {
            if (i < 0) i = 0;
            switch(actionList[i]) {
                case "sauces" -> {
                    correctInputs = new String[] {"y", "n", "1", "2", "0"};
                    input = inputToCorrectInput("""
                            
                            would you like any sauces with your sandwich?
                            
                            1). YES
                            2). NO
                            0). cancel and go back to the previous line
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "y", "1" -> {
                            input = String.valueOf(promptToIntRange("""
                            
                            would you like any sauces with your sandwich?
                            
                            1). mayo
                            2). mustard
                            3). ketchup
                            4). Italian
                            5). thousand island
                            6). vinaigrette
                            0). cancel and go back to the previous line
                            
                            answer here ->:""" + " ", new int[]{-1,7}));
                            Sauce sauce = new Sauce();
                            switch (input) {
                                case "1" -> sauce = new Sauce("mayo",1);
                                case "2" -> sauce = new Sauce("mustard",1);
                                case "3" -> sauce = new Sauce("ketchup",1);
                                case "4" -> sauce = new Sauce("Italian",1);
                                case "5" -> sauce = new Sauce("thousand island",1);
                                case "6" -> sauce = new Sauce("vinaigrette",1);
                                case "0" -> i -= 1;
                            }
                            if (!input.equals("0")) {
                                correctInputs = new String[] {"y", "n", "1", "2", "0"};
                                input = inputToCorrectInput("""
                            
                                would you like the sauce on the side?
                                
                                1). YES
                                2). NO
                                0). cancel and go back to the previous line
                                
                                answer here ->:""" + " ", correctInputs);
                            }
                            switch (input) {
                                case "y","1" -> sauce.setOnSide(true);
                                case "0" -> i -= 1;
                            }
                            if (!input.equals("0")) {
                                sandWich.addToFillings(sauce);
                            }
                        }
                        case "0" -> i -= 2;
                    }
                }
                case "size" -> {
                    correctInputs = new String[] {"s", "r", "l", "0"};
                    input = inputToCorrectInput("""
                            
                            what size do you want your sandwich?
                            
                            S). small 4
                            R). Regular 8
                            L). large 12
                            0). cancel and return to main menu
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "s" -> sandWich.setSize(4);
                        case "r" -> sandWich.setSize(8);
                        case "l" -> sandWich.setSize(12);
                        case "0" -> i = actionList.length;
                    }
                }
                case "bread" -> {
                    correctInputs = new String[]{"1", "2", "3", "4", "5", "0"};
                    input = inputToCorrectInput("""
                            
                            what kind of bread do you want for sandwich?
                            
                            1). for white bread
                            2). wheat bread
                            3). rye bread
                            4). wrap bread
                            0). cancel and go back to the previous line
                            
                            answer here ->:""" + " ", correctInputs);
                    switch (input) {
                        case "1" -> bread.setInclusionsName("white");
                        case "2" -> bread.setInclusionsName("wheat");
                        case "3" -> bread.setInclusionsName("rye");
                        case "4" -> bread.setInclusionsName("wrap");
                        case "0" -> i -= 2;
                    }

                    correctInputs = new String[]{"y", "n", "0"};
                    input = inputToCorrectInput("""
                            
                            would you like your bread to be toasted?
                            
                            Y). yes
                            N). no
                            0) cancel and go back to the previous line
                            
                            answer here ->:""" + " ", correctInputs);

                    if (input.equals("y")) {bread.setToasted(true);}
                    else if (input.equals("0")) {i -= 1;}
                    if (!input.equals("0")) {
                        bread.setSize(sandWich.getIntSize());
                        sandWich.setBread(bread);
                    }
                }
                case "filling" -> {
                    for (int j = 0; j < 2; j++) {
                        correctInputs = new String[]{"m", "c", "s", "0"};
                        input = inputToCorrectInput("""
                                
                                what would you like in your sandwich?
                                
                                M). Meat
                                C). Cheese
                                S). skip
                                r). to go to the previous line
                                0). return to main menu
                                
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
                                    meat.setSize(sandWich.getIntSize());
                                    sandWich.addToFillings(meat);
                                }
                            }
                            case "c" -> {
                                input = String.valueOf(promptToIntRange("""
                                        
                                        what kind of cheese do you want?
                                        
                                        1). American
                                        2). provolone
                                        3). cheddar
                                        4). Swiss
                                        5). to go back to the previous line
                                        0). return to the main menu
                                        
                                        answer here ->:""" + " ", new int[]{-1, 6}));

                                count = getCount(count);
                                if (input.equals("5") || input.equals("0")) {
                                    if (input.equals("5")) i -= 2;
                                    else i = actionList.length;
                                }
                                else {
                                    Cheese cheese = new Cheese(switch (Integer.parseInt(input)) {
                                        case 1 -> "American";
                                        case 2 -> "provolone";
                                        case 3 -> "cheddar";
                                        case 4 -> "Swiss";
                                        default -> "";
                                    }, count);
                                    cheese.setSize(sandWich.getIntSize());
                                    sandWich.addToFillings(cheese);
                                }
                            }
                            case "s" -> j = 2;
                            case "r" -> {
                                j = 2;
                                i -= 2;
                            }
                            case "0" -> i = actionList.length;
                        }
                    }
                }
                case "new sandwich" -> {
                    simpleInput = inputToCorrectBoolean("""
                
                Would you like to add another sandwich in this order?
                
                enter command here -> (Y/N):"""+" ",new String[]{"y"});
                    order.addToMenuItems(sandWich);
                    if (simpleInput) {
                        i = -1;
                        sandWich = new Sandwich();
                        bread = new Bread();
                    }
                }
                case "loop" -> {
                    simpleInput = inputToCorrectBoolean("""
                
                Would you like to add more to your sandwich?
                
                enter command here -> (Y/N):"""+" ",new String[]{"y"});
                    if (simpleInput) {
                        i = 1;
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
                if (input.equals(correctAnswer)) {isCorrect = true; break;}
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
            if (input.equals(correctAnswer)) {isCorrect = true; break;}
        }

        return isCorrect;
    }

    private static int promptToInt(String prompt) {
        int output;
        do {
            System.out.print(prompt);
            String input = scanner.nextLine().toLowerCase().trim();
            try {output = Integer.parseInt(input); break;}
            catch (NumberFormatException e) {System.out.println("invalid command");}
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
