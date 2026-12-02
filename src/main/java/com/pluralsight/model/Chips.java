package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips extends MenuItem{
    String type;
    BigDecimal price = new BigDecimal("1.50");
    int count = 1;
    String size;

    public Chips(String type, BigDecimal price, int count) {
        this.type = type;
        this.price = price;
        this.count = count;
    }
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
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }




    String toRow() {
        return String.format("type: %s | price: %s | count: %d",
                type,
                price,
                count);
    }
}
