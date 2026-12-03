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

    public String getSize() {
        return size+"";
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

    public String toResite(){
        StringBuilder fillingNames = new  StringBuilder("\n");
        if (!fillingsList.isEmpty()) {
            fillingNames.append(App.offsetWhiteSpace(25,new String[]{"\n" + size + " size", bread.getPrice() + "\n"}));

            if (bread.isToasted()) fillingNames.append(App.offsetWhiteSpace(25,new String[]{"",getBread().inclusionsName+" toasted bread\n"}));
            else fillingNames.append(App.offsetWhiteSpace(25,new String[]{"",getBread().inclusionsName+" bread\n"}));

            for (Filling filling : fillingsList) {
                fillingNames.append(App.offsetWhiteSpace(24,new String[]{" "+filling.getCount()+" "+filling.getName(),filling.getPrice()+"\n"}));
            }
        }
        return App.offsetWhiteSpace(25, new String[]{" sandwich:","$" + getPrice()}) + fillingNames;
    }
}
