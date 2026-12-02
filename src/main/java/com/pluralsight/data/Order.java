package com.pluralsight.data;

import com.pluralsight.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    static ArrayList<MenuItem> menuItems = new ArrayList<>();
    static ArrayList<Drink> drinks = new ArrayList<>();
    static ArrayList<Chips> chips = new ArrayList<>();
    static ArrayList<Sandwich> sandWishes = new ArrayList<>();

    public void addToMenuItems(MenuItem menuItem) {
        menuItems.add(menuItem);
        String itemType = menuItem.getClass().getSimpleName();
        switch (itemType){
            case "Drink" -> {Drink drink = (Drink) menuItem; drinks.add(drink);}
            case "Sandwich" -> {Sandwich drink = (Sandwich) menuItem; sandWishes.add(drink);}
            case "Chips" -> {Chips drink = (Chips) menuItem; chips.add(drink);}
        }
    }

    public BigDecimal getTotalPrice() {
        BigDecimal totalPrice = new BigDecimal("0");
        for (MenuItem menuItem : menuItems) {
            totalPrice = totalPrice.add(menuItem.getPrice());
        }
        return totalPrice;
    }

    public String toOrderRecite() {
        StringBuilder s = new StringBuilder(" ----- Order Receipt -----\n\n");
        if (!sandWishes.isEmpty()) {
            s.append("Sandwiches\n");
            for (Sandwich sandWish : sandWishes) {
                s.append(sandWish.toResite()).append("\n");
            }
        }

        if (!drinks.isEmpty()) {
            s.append("Drinks\n");
            for (Drink drink : drinks) {
                s.append(drink.getSize()).append(" ").append(drink.getFlavor()).append(": $").append(drink.getPrice()).append("\n");
            }
        }

        if (!chips.isEmpty()) {
            s.append("\nChips\n");
            for (Chips chip : chips) {
                s.append(chip.getSize()).append(" ").append(chip.getType()).append(": $").append(chip.getPrice()).append("\n");
            }
        }
        s.append("\nTotal Price: ").append("$").append(getTotalPrice());
        return s.toString();
    }
}
