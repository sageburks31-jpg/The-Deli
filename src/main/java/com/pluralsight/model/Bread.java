package com.pluralsight.model;

import java.math.*;

public class Bread {
    String name;
    String inclusionsName;
    boolean toasted = false;
    BigDecimal price;
    BigDecimal calory;

    public Bread(String name, String inclusionsName, BigDecimal price, BigDecimal calory) {
        this.name = name;
        this.inclusionsName = inclusionsName;
        this.price = price;
        this.calory = calory;
    }
    public Bread() {}

    public boolean isToasted() {
        return toasted;
    }
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getInclusionsName() {
        return inclusionsName;
    }
    public void setInclusionsName(String inclusionsName) {
        this.inclusionsName = inclusionsName;
    }

    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getCalory() {
        return calory;
    }
    public void setCalory(BigDecimal calory) {
        this.calory = calory;
    }




    public String toRow() {
        return String.format("name: %s | inclusions: %s | price: $%s | is toasted: %b | calories: %%%s",
                name,
                inclusionsName,
                price,
                toasted,
                calory);
    }
}
