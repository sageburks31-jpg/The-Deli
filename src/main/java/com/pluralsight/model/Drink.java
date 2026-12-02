package com.pluralsight.model;

import java.math.*;

public class Drink extends MenuItem {
    int size = 0;
    String flavor;
    BigDecimal basePrice;

    public String getSize() {
        return size+"";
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

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String toRow(){
        return String.format("size: %s | flavor: %s | price: $%s",
                size,
                flavor,
                basePrice);
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size) {
            case 1 -> new BigDecimal("2");
            case 2 -> new BigDecimal("2.5");
            case 3 -> new BigDecimal("3");
            default -> new BigDecimal(2);
        };
    }
}

