package com.pluralsight.model;

import java.math.*;
import java.util.*;

public class Sandwich extends MenuItem{

    private int size = 4;
    private String name;
    private Bread bread = new Bread();
    private ArrayList<Filling> fillingsList = new ArrayList<>();

    public Sandwich(String name, int size, ArrayList<Filling> fillingsList) {
        this.name = name;
        this.size = size;
        this.fillingsList = fillingsList;
    }
    public Sandwich() {}

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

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
            for (Filling filling : fillingsList) {
                fillingNames.append(filling.getCount()).append(" ").append(filling.getName()).append("\n");
            }
        }
        return "sandwich:         $" + getPrice() + "\n" + fillingNames;
    }

    public String toRow() {
        StringBuilder stringOfToRowList;
        stringOfToRowList = new StringBuilder();

        for (int i = 0; i <= getFillingsList().size(); i++) {
            stringOfToRowList.append(fillingsList.get(i).toRow());
            if (i<getFillingsList().size()) {stringOfToRowList.append("|");}
        }
        return String.format("name: %s | bread: %s | list of fillings %s",
                name,
                bread.toRow(),
                stringOfToRowList);
    }

}
