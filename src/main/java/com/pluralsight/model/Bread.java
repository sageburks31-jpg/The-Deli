package com.pluralsight.model;

import java.math.*;

public class Bread {
    //String name;
    String inclusionsName;
    boolean toasted = false;
    int size;

    public Bread(String inclusionsName, int size) {
        this.inclusionsName = inclusionsName;
        this.size = size;
    }
    public Bread() {}

    public boolean isToasted() {
        return toasted;
    }
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public String getInclusionsName() {
        return inclusionsName;
    }
    public void setInclusionsName(String inclusionsName) {
        this.inclusionsName = inclusionsName;
    }

    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }

    public BigDecimal getPrice() {
        return new BigDecimal(switch (size) {
            case 4 -> "5.50";
            case 8 -> "7.00";
            case 12 -> "8.50";
            default -> String.valueOf(size);
        });
    }

    public String toRow() {
        return String.format(" inclusions: %s | size: $%d | is toasted: %b ",
                inclusionsName,
                size,
                toasted);
    }
}
