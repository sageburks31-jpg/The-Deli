package com.pluralsight.model;

import java.math.BigDecimal;

public abstract class MenuItem {
    //base prices
    private BigDecimal smallPrice = new BigDecimal("0");
    private BigDecimal mediumPrice = new BigDecimal("0");
    private BigDecimal largePrice = new BigDecimal("0");

    public abstract BigDecimal getPrice();
    public abstract String getSize();

    public BigDecimal getSmallPrice() {
        return smallPrice;
    }
    public void setSmallPrice(BigDecimal smallPrice) {
        this.smallPrice = smallPrice;
    }

    public BigDecimal getMediumPrice() {
        return mediumPrice;
    }
    public void setMediumPrice(BigDecimal mediumPrice) {
        this.mediumPrice = mediumPrice;
    }

    public BigDecimal getLargePrice() {
        return largePrice;
    }
    public void setLargePrice(BigDecimal largePrice) {
        this.largePrice = largePrice;
    }

    public String toRowPrices() {
        return String.valueOf(getLargePrice().add(getMediumPrice()).add(getSmallPrice()));
    }
}
