package com.pluralsight.model;

import java.math.*;

public class Bread {
    String name;
    String inclusionsName;
    boolean toasted = false;
    BigDecimal price;

    public Bread(String name, String inclusionsName, BigDecimal price) {
        this.name = name;
        this.inclusionsName = inclusionsName;
        this.price = price;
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



    public String toRow() {
        return String.format("name: %s | inclusions: %s | price: $%s | is toasted: %b ",
                name,
                inclusionsName,
                price,
                toasted);
    }
}
