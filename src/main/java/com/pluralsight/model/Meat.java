package com.pluralsight.model;

import java.math.*;

public class Meat extends Filling {
    BigDecimal basePrice = new BigDecimal(1);

    public Meat() {
    }
    public Meat(String name, int count, BigDecimal price, BigDecimal calory) {
        super(name, count, price, calory);
    }

    @Override
    public String toRow() {
        return super.toRow();
    }
}
