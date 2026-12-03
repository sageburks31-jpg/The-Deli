package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips extends MenuItem{
    String type;
    BigDecimal price = new BigDecimal("1.50");
    String size;

    public Chips() {}

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }

}
