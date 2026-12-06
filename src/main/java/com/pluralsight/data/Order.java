package com.pluralsight.data;

import com.pluralsight.App;
import com.pluralsight.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Objects;

public class Order {
    private final ArrayList<MenuItem> menuItems = new ArrayList<>();
    private final ArrayList<Drink> drinks = new ArrayList<>();
    private final ArrayList<Chips> chips = new ArrayList<>();
    private final ArrayList<Sandwich> sandWishes = new ArrayList<>();
    private static BigDecimal tip = BigDecimal.ZERO;

    public Order() {
        tip = BigDecimal.ZERO;
    }


    public ArrayList<MenuItem> getMenuItems() {return menuItems;}
    public static void setTip(BigDecimal tip) {
        Order.tip = tip;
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
        return totalPrice.add(tip);
    }

    public String toOrderRecite(boolean haveReceiptEnds) {
        StringBuilder s = new StringBuilder();
        if (haveReceiptEnds) {
            s.append("*----- Order Receipt -----*\n");
        }
        if (!sandWishes.isEmpty()) {
            s.append("\n Sandwiches\n");
            for (Sandwich sandWish : sandWishes) {
                s.append(sandWish.toResite(haveReceiptEnds)).append("\n");
            }
        }
        if (!drinks.isEmpty()) {
            s.append(" Drinks\n");
            for (Drink drink : drinks) {
                if (haveReceiptEnds) {
                    s.append(App.offsetWhiteSpace(25, new String[]{" " + drink.getSize() + " " + drink.getFlavor() + ":", "$" + drink.getPrice()}));
                }else {
                    s.append(App.offsetWhiteSpace(25, new String[]{" " + drink.getSize() + " " + drink.getFlavor(), " "}));
                }
                s.append("\n");
            }
        }
        if (!chips.isEmpty()) {
            s.append("\n Chips\n");
            for (Chips chip : chips) {
                if (haveReceiptEnds) {
                    s.append(App.offsetWhiteSpace(25, new String[]{" " + chip.getSize() + " " + chip.getType() + ":", "$" + chip.getPrice()}));
                } else {
                    s.append(App.offsetWhiteSpace(25, new String[]{" " + chip.getSize(), chip.getType()}));
                }
                s.append("\n");
            }
        }
        if (!Objects.equals(tip, BigDecimal.ZERO)) {
            s.append("\n Tips\n").append(App.offsetWhiteSpace(25, new String[]{" tip", "$" + tip + "\n"}));
        }

        if (haveReceiptEnds) {
            s.append(App.offsetWhiteSpace(25,new String[]{" Total Price:","$"+getTotalPrice()+"\n"}));
            s.append("\n*-------------------------*");
        }
        return s.toString();
    }
}
