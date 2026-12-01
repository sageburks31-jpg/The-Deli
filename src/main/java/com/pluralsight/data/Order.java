package com.pluralsight.data;

import com.pluralsight.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    static ArrayList<Drink> drinks = new ArrayList<>();
    static ArrayList<Chips> chips = new ArrayList<>();
    static ArrayList<SandWich> sandWiches = new ArrayList<>();
    BigDecimal totalPrice;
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

    public ArrayList<SandWich> getSandWiches() {
        return sandWiches;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
}
