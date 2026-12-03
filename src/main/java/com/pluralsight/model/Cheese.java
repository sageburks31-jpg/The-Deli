package com.pluralsight.model;

import java.math.BigDecimal;

public class Cheese extends Filling {

    public Cheese(String name, int count) {
        super(name, count);
        setPrices();
    }

    private void setPrices() {
        //base
        setSmallPrice(BigDecimal.valueOf(.75));
        setMediumPrice(BigDecimal.valueOf(1.5));
        setLargePrice(BigDecimal.valueOf(2.5));

        //extra
        setExtraSmallPrice(BigDecimal.valueOf(.3));
        setExtraMediumPrice(BigDecimal.valueOf(.6));
        setExtraLargePrice(BigDecimal.valueOf(.9));
    }

}
