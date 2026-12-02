package com.pluralsight.model;

import java.math.*;

public class Meat extends Filling {

    //public Meat() {setPrices();}
    public Meat(String name, int count) {
        super(name, count);
        setPrices();
    }
    private void setPrices() {
        //base
        setSmallPrice(BigDecimal.valueOf(1));
        setMediumPrice(BigDecimal.valueOf(2));
        setLargePrice(BigDecimal.valueOf(3));

        //extra
        setExtraSmallPrice(BigDecimal.valueOf(.5));
        setExtraMediumPrice(BigDecimal.valueOf(1));
        setExtraLargePrice(BigDecimal.valueOf(1.5));
    }

    @Override
    public String toRow() {
        return super.toRow();
    }
}
