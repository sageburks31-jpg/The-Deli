package com.pluralsight.data;

import com.pluralsight.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    static ArrayList<MenuItem> menuItems = new ArrayList<>();
    static ArrayList<Drink> drinks = new ArrayList<>();
    static ArrayList<Chips> chips = new ArrayList<>();
    static ArrayList<Sandwich> sandWishes = new ArrayList<>();
    BigDecimal cheeseBasePrice = new BigDecimal(".75");

    public ArrayList<Drink> getDrinks() {
        return drinks;
    }
    public Drink getDrinksItem(int index) {
        return drinks.get(index);
    }

    public ArrayList<Chips> getChips() {
        return chips;
    }

    public ArrayList<Sandwich> getSandWishes() {
        return sandWishes;
    }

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
        StringBuilder s = new StringBuilder(" --- Order resite ---\n");
        for (Sandwich sandWish : sandWishes) {
            s.append(sandWish.toResite());
        }
        for (Drink drink : drinks) {
            s.append(drink.toRow()).append("\n");
        }
        for (Chips chip : chips) {
            s.append(chip.getType()).append("size: ").append(chip.getSize()).append(" price: ").append(chip.getPrice()).append("\n");
        }
        s.append(getTotalPrice());
        return s.toString();
    }
}
