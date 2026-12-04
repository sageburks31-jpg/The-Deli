package com.pluralsight.model;

import com.pluralsight.App;
import java.math.*;
import java.util.*;

public class Sandwich extends MenuItem{

    private int size = 4;
    private Bread bread = new Bread();
    private final ArrayList<Filling> fillingsList = new ArrayList<>();

    public Sandwich() {}

    public BigDecimal getPrice() {
        BigDecimal fillingTotalPrice = fillingsList.stream().map(Filling::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        return fillingTotalPrice.add(bread.getPrice());
    }

    public void addToFillings(Filling filling) {
        boolean fillingIsDoubled = false;
        for (int i = 0; i <= fillingsList.size()-1; i++) {
            Filling filling1 = fillingsList.get(i);
            if (filling1.getName().equals(filling.getName())) {
                filling.addCount();
                fillingIsDoubled=true;
                break;
            }
        }
        if (!fillingIsDoubled) {
            fillingsList.add(filling);
        }
    }

    public int getIntSize() {
        return size;
    }
    public String getSize() {
        return switch (String.valueOf(size)){
            case "4" -> "small";
            case "8" -> "medium";
            case "12" -> "large";
            default -> throw new IllegalStateException("Unexpected value: " + bread.getPrice());
        };
    }
    public void setSize(int size) {
        this.size = size;
    }

    public Bread getBread() {
        return bread;
    }
    public void setBread(Bread bread) {
        this.bread = bread;
    }

    public String toResite(boolean havePrice){
        StringBuilder fillingNames = new  StringBuilder("\n");
        if (!fillingsList.isEmpty()) {
            boolean hasSide = false;

            if (bread.isToasted()) fillingNames.append(App.offsetWhiteSpace(25, new String[]{"", getBread().inclusionsName + " toasted bread\n"}));
            else fillingNames.append(App.offsetWhiteSpace(25, new String[]{"", getBread().inclusionsName + " bread\n"}));

            fillingNames.append(App.offsetWhiteSpace(24,new String[]{" " + getSize() + " size", bread.getPrice() + "\n"}));

            for (Filling filling : fillingsList) {
                if (filling.getClass().getSimpleName().equals("Sauce")) {
                    Sauce sauce = (Sauce) filling;
                    if (sauce.isOnSide()) {
                        hasSide = true;
                        break;
                    }
                }
            }
            for (Filling filling : fillingsList) {
                if (!filling.getClass().getSimpleName().equals("Sauce")) {
                    if (havePrice) fillingNames.append(App.offsetWhiteSpace(24, new String[]{" " + filling.getCount() + " " + filling.getName(), filling.getPrice() + "\n"}));
                    else fillingNames.append(App.offsetWhiteSpace(24, new String[]{" " + filling.getCount() + " " + filling.getName(), "\n"}));
                } else {
                    Sauce sauce = (Sauce) filling;
                    if (!sauce.isOnSide()) {
                        fillingNames.append(App.offsetWhiteSpace(24, new String[]{"  ", filling.getName() + "\n"}));
                    }
                }
            }
            if (hasSide) {
                fillingNames.append(" Sauces on the side\n");
                for (Filling filling : fillingsList) {
                    if (filling.getClass().getSimpleName().equals("Sauce")) {
                        Sauce sauce = (Sauce) filling;
                        if (sauce.isOnSide()) {
                            fillingNames.append(App.offsetWhiteSpace(24, new String[]{"  ", filling.getName() + "\n"}));
                        }
                    }
                }
            }
        }
        if (havePrice) {
            return App.offsetWhiteSpace(24, new String[]{" sandwich:", "$" + getPrice()}) + fillingNames;
        } else  {
            return "" + fillingNames;
        }
    }
}
