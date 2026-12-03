package com.pluralsight.model;

import com.pluralsight.App;

import java.math.*;
import java.util.*;

public class Sandwich extends MenuItem{

    private int size = 4;
    private Bread bread = new Bread();
    private ArrayList<Filling> fillingsList = new ArrayList<>();

    public Sandwich(int size, ArrayList<Filling> fillingsList) {
        this.size = size;
        this.fillingsList = fillingsList;
    }
    public Sandwich() {}

    public BigDecimal getPrice() {
        BigDecimal fillingTotalPrice = fillingsList.stream().map(Filling::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        return fillingTotalPrice.add(bread.getPrice());
    }

    public ArrayList<Filling> getFillingsList() {
        return fillingsList;
    }
    public void setFillingsList(ArrayList<Filling> fillingsList) {
        this.fillingsList = fillingsList;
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

            fillingNames.append(getBread().inclusionsName);
            if (bread.isToasted()) fillingNames.append(App.offsetWhiteSpace(26,new String[]{""," toasted bread\n"}));
            else fillingNames.append(App.offsetWhiteSpace(26,new String[]{""," bread\n"}));

            for (Filling filling : fillingsList) {
                fillingNames.append(App.offsetWhiteSpace(26,new String[]{"",filling.getCount()+" "+filling.getName()+"\n"}));
            }
        }
        return App.offsetWhiteSpace(26, new String[]{"sandwich:","$" + getPrice() + "\n"}) + fillingNames;
    }
}
