package com.pluralsight.model;

import java.math.BigDecimal;

public class Condiment extends Filling {
    int amount = 0;

    public Condiment(int amount) {
        this.amount = amount;
    }
    public Condiment(String name, int count, BigDecimal price, BigDecimal calory, int amount) {
        super(name, count, price, calory);
        this.amount = amount;
    }

    public Condiment() {
    }
    public Condiment(String name, int count, BigDecimal price, BigDecimal calory) {
        super(name, count, price, calory);
    }

    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toRow() {
        return String.format("name: %s | amount: %%%d | price: $%s | calories: %%%s",
                name,
                amount,
                price,
                calory);
    }
}
