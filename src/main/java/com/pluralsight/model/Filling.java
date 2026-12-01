package com.pluralsight.model;

import java.math.BigDecimal;

public class Filling {
    private String name;
    private int size = 4;
    private int count = 1;

    //base prices
    private BigDecimal smallPrice = new BigDecimal("0");
    private BigDecimal mediumPrice = new BigDecimal("0");
    private BigDecimal largePrice = new BigDecimal("0");

    //extra Prices
    private BigDecimal extraSmallPrice = new BigDecimal("0");
    private BigDecimal extraMediumPrice = new BigDecimal("0");
    private BigDecimal extraLargePrice = new BigDecimal("0");

    public Filling() {}
    public Filling(String name, int count) {
        this.name = name;
        this.count = count;
    }
    public Filling(String name, int size, int count) {
        this.name = name;
        this.size = size;
        this.count = count;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void addCount() {
        count += 1;
    }
    public void minusCount() {
        count -= 1;
    }
    public int getCount() {
        return count;
    }

    public void setSmallPrice(BigDecimal smallPrice) {
        this.smallPrice = smallPrice;
    }
    public void setMediumPrice(BigDecimal mediumPrice) {
        this.mediumPrice = mediumPrice;
    }
    public void setLargePrice(BigDecimal largePrice) {
        this.largePrice = largePrice;
    }

    public void setExtraSmallPrice(BigDecimal extraSmallPrice) {
        this.extraSmallPrice = extraSmallPrice;
    }
    public void setExtraMediumPrice(BigDecimal extraMediumPrice) {
        this.extraMediumPrice = extraMediumPrice;
    }
    public void setExtraLargePrice(BigDecimal extraLargePrice) {
        this.extraLargePrice = extraLargePrice;
    }

    public BigDecimal getPrice() {
        BigDecimal price = switch (size) {
            case 4 -> smallPrice;
            case 8 -> mediumPrice;
            case 12 -> largePrice;
            default -> throw new IllegalStateException("Unexpected value: " + size);
        };
        if (count>1) {
            for (int i = 0; i < count; i++) {
                price = price.add(getExtraPrice());
            }
        }
        return price;
    }
    public BigDecimal getExtraPrice() {
        return switch (size) {
            case 4 -> extraSmallPrice;
            case 8 -> extraMediumPrice;
            case 12 -> extraLargePrice;
            default -> throw new IllegalStateException("Unexpected value: " + size);
        };
    }



    public String toRow(){
        return String.format("name: %s | count: %d",
                name,
                count);
    }
}
