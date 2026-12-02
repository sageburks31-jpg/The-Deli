package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips extends MenuItem{
    String type;
    BigDecimal price = new BigDecimal("1.50");
    int count = 1;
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
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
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
