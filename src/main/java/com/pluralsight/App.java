package com.pluralsight;


import com.pluralsight.data.Order;
import com.pluralsight.model.Drink;
import com.pluralsight.ui.*;

public class App {
    static Order order = new Order();
    public static void main(String[] args) {

        Drink drink = new Drink();
        order.addToMenuItems(drink);
        UserInterface.runMainMenu();
        System.out.print("""
                
                thank you for using our service
                """);
    }
}