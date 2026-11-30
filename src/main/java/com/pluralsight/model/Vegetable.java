package com.pluralsight.model;

import java.math.BigDecimal;

public class Vegetable extends Filling {

    public Vegetable() {}
    public Vegetable(String name, int count, BigDecimal price, BigDecimal calory) {
        super(name, count, price, calory);
    }




    @Override
    public String toRow() {
        return super.toRow();
    }
}
