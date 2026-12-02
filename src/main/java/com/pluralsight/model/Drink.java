package com.pluralsight.model;

import java.math.*;

public class Drink extends MenuItem {
    int size = 0;
    String flavor;
    BigDecimal basePrice;

    public Drink() {setPrices();}

    public String getSize() {
        return switch (size){
            case 3 -> "large";
            case 2 -> "medium";
            default -> "small";
        };
    }
    public void setSize(int size) {
        this.size = size;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
    public String getFlavor() {
        return flavor;
    }

    private void setPrices() {
        //base
        setSmallPrice(BigDecimal.valueOf(1));
        setMediumPrice(BigDecimal.valueOf(2));
        setLargePrice(BigDecimal.valueOf(3));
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
            case 2 -> new BigDecimal("2.50");
            case 3 -> new BigDecimal("3.00");
            default -> new BigDecimal("2.00");
        };
    }
}

