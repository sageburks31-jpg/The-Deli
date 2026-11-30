package com.pluralsight.model;

import java.math.BigDecimal;

public class Filling {
    String name;
    int count = 1;
    BigDecimal price = new BigDecimal("0");
    BigDecimal calory = new BigDecimal("0");

    public Filling() {}
    public Filling(String name, int count, BigDecimal price, BigDecimal calory) {
        this.name = name;
        this.count = count;
        this.price = price;
        this.calory = calory;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void addCount() {
        count += 1;
    }
    public void minusCount() {
        count -= 1;
    }
    public int getCount() {
        return count;
    }

    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getCalories() {
        return calory;
    }
    public void setCalories(BigDecimal calories) {
        this.calory = calories;
    }




    public String toRow(){
        return String.format("name: %s | count: %d | price: $%s | calories: %%%s",
                name,
                count,
                price,
                calory);
    }
}
