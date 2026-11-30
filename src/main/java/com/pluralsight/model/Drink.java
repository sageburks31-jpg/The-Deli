package com.pluralsight.model;

import java.math.*;

public class Drink {
    int size;
    String flavor;
    BigDecimal basePrice;

    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }
    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }
    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String toRow(){
        return String.format("size: %s | flavor: %s | price: $%s",
                size,
                flavor,
                basePrice);
    }
}

