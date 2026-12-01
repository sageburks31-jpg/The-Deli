package com.pluralsight.model;

import java.math.*;
import java.util.*;

public class SandWich {

    int size = 4;
    String name;
    BigDecimal basePrice = null;
    boolean warm = false;
    Bread bread = new Bread();
    ArrayList<Filling> fillingsList = new ArrayList<>();

    public SandWich(String name, int size, ArrayList<Filling> fillingsList) {
        this.name = name;
        this.size = size;
        this.fillingsList = fillingsList;
    }
    public SandWich() {}

    public boolean isWarm() {return warm;}
    public void setWarm(boolean warm) {this.warm = warm;}

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return basePrice;
    }
    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public ArrayList<Filling> getFillingsList() {
        return fillingsList;
    }
    public void setFillingsList(ArrayList<Filling> fillingsList) {
        this.fillingsList = fillingsList;
    }
    public void addToFillings(Filling filling) {
        for (int i = 0; i <= fillingsList.size()-1; i++) {
            Filling filling1 = fillingsList.get(i);
            if (filling1.getName().equals(filling.getName())) {
                filling.addCount();
                break;
            }
        }
    }
    public void removeFromFillingsByName(String name) {
        for (int i = 0; i <= fillingsList.size()-1; i++) {
            Filling filling = fillingsList.get(i);
            if (filling.getName().equals(name)) {
                if (filling.getCount()>1) {fillingsList.get(i).minusCount();}
                else {fillingsList.remove(i);}
                break;
            }
        }
    }

    public int getSize() {
        return size;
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


    public String toRow() {
        StringBuilder stringOfToRowList;
        stringOfToRowList = new StringBuilder();

        for (int i = 0; i <= getFillingsList().size(); i++) {
            stringOfToRowList.append(fillingsList.get(i).toRow());
            if (i<getFillingsList().size()) {stringOfToRowList.append("|");}
        }
        return String.format("name: %s | basePrice: %s | bread: %s | is warm: %b | list of fillings %s",
                name,
                basePrice,
                bread.toRow(),
                warm,
                stringOfToRowList);
    }

}
